import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.lang.Math;
import java.awt.Color;
import javax.swing.border.EmptyBorder;
import java.awt.Font;








public class Main implements ActionListener {
    double num1 = 0;
    double num2 = 0;
    String operator = "";




    JButton jb1, jb2, jb3, jb4, jb5, jb6, jb7, jb8, jb9, jb0, jb_Decimal, jb_Equals, jb_add, jb_sub, jb_mul, jb_div, jb_Clear, jb_plusorminus, jb_percentage;
    JTextField textField;




    Double a = 0.0;




    public static void main(String[] args) {
        Main obj = new Main();
        obj.create();
    }




    public void create() {
        JFrame frame = new JFrame("Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       
        frame.getContentPane().setBackground(Color.black);




        // Create the text field
        textField = new JTextField();
        textField.setBackground(Color.BLACK);
        textField.setForeground(Color.WHITE);
        textField.setBounds(32, 20, 225, 40); // x, y, width, height
        textField.setEditable(false); // Make it read-only
        textField.setBorder(new EmptyBorder(0, 0, 0, 0));


        textField.setFont(new Font("Arial", Font.BOLD, 24));
        textField.setHorizontalAlignment(JTextField.RIGHT); //sets the alignment to the right


        frame.add(textField);




        Color darkOrange = new Color(204, 133, 0);
        Color darkGray = new Color(51, 51, 51);


        // Create buttons
        jb1 = new JButton("1");
        jb1.setBackground(Color.darkGray);
        jb1.setForeground(Color.white);
        jb1.setBounds(30, 140, 50, 50);
        jb1.setFont(new Font("Arial", Font.BOLD, 20));
        jb1.setFocusPainted(false); // removes the weird box around the text when pressed
        jb1.addActionListener(this);
       
        jb2 = new JButton("2");
        jb2.setBackground(Color.darkGray);
        jb2.setForeground(Color.white);
        jb2.setBounds(90, 140, 50, 50);
        jb2.setFont(new Font("Arial", Font.BOLD, 20));
        jb2.setFocusPainted(false);
        jb2.addActionListener(this);
       
        jb3 = new JButton("3");
        jb3.setBackground(Color.darkGray);
        jb3.setForeground(Color.white);
        jb3.setBounds(150, 140, 50, 50);
        jb3.setFont(new Font("Arial", Font.BOLD, 20));
        jb3.setFocusPainted(false);
        jb3.addActionListener(this);
       
        jb4 = new JButton("4");
        jb4.setBackground(Color.darkGray);
        jb4.setForeground(Color.white);
        jb4.setBounds(30, 200, 50, 50);
        jb4.setFont(new Font("Arial", Font.BOLD, 20));
        jb4.setFocusPainted(false);
        jb4.addActionListener(this);
       
        jb5 = new JButton("5");
        jb5.setBackground(Color.darkGray);
        jb5.setForeground(Color.white);
        jb5.setBounds(90, 200, 50, 50);
        jb5.setFont(new Font("Arial", Font.BOLD, 20));
        jb5.setFocusPainted(false);
        jb5.addActionListener(this);
       
        jb6 = new JButton("6");
        jb6.setBackground(Color.darkGray);
        jb6.setForeground(Color.white);
        jb6.setBounds(150, 200, 50, 50);
        jb6.setFont(new Font("Arial", Font.BOLD, 20));
        jb6.setFocusPainted(false);
        jb6.addActionListener(this);
       
        jb7 = new JButton("7");
        jb7.setBackground(Color.darkGray);
        jb7.setForeground(Color.white);
        jb7.setBounds(30, 260, 50, 50);
        jb7.setFont(new Font("Arial", Font.BOLD, 20));
        jb7.setFocusPainted(false);
        jb7.addActionListener(this);
       
        jb8 = new JButton("8");
        jb8.setBackground(Color.darkGray);
        jb8.setForeground(Color.white);
        jb8.setBounds(90, 260, 50, 50);
        jb8.setFont(new Font("Arial", Font.BOLD, 20));
        jb8.setFocusPainted(false);
        jb8.addActionListener(this);
       
        jb9 = new JButton("9");
        jb9.setBackground(Color.darkGray);
        jb9.setForeground(Color.white);
        jb9.setBounds(150, 260, 50, 50);
        jb9.setFont(new Font("Arial", Font.BOLD, 20));
        jb9.setFocusPainted(false);
        jb9.addActionListener(this);   //HERE
       
        jb0 = new JButton("0");
        jb0.setBackground(Color.darkGray);
        jb0.setForeground(Color.white);
        jb0.setBounds(30, 320, 110, 50);
        jb0.setFont(new Font("Arial", Font.BOLD, 20));
        jb0.setFocusPainted(false);
        jb0.addActionListener(this);
       
        jb_Decimal = new JButton(".");
        jb_Decimal.setBackground(Color.darkGray);
        jb_Decimal.setForeground(Color.white);
        jb_Decimal.setBounds(150, 320, 50, 50);
        jb_Decimal.setFont(new Font("Arial", Font.BOLD, 20));
        jb_Decimal.setFocusPainted(false);
        jb_Decimal.addActionListener(this);
       
        jb_Equals = new JButton("=");
        jb_Equals.setBackground(darkOrange);
        jb_Equals.setForeground(Color.white);
        jb_Equals.setBounds(210, 320, 50, 50);
        jb_Equals.setFont(new Font("Arial", Font.BOLD, 20));
        jb_Equals.setFocusPainted(false);
        jb_Equals.addActionListener(this);




        jb_add = new JButton("+");
        jb_add.setBackground(darkOrange);
        jb_add.setForeground(Color.white);
        jb_add.setBounds(210, 200, 50, 50);
        jb_add.setFont(new Font("Arial", Font.BOLD, 20));
        jb_add.setFocusPainted(false);
        jb_add.addActionListener(this);




        jb_sub = new JButton("-");
        jb_sub.setBackground(darkOrange);
        jb_sub.setForeground(Color.white);
        jb_sub.setBounds(210, 260, 50, 50);
        jb_sub.setFont(new Font("Arial", Font.BOLD, 20));
        jb_sub.setFocusPainted(false);
        jb_sub.addActionListener(this);




        jb_mul = new JButton("×");
        jb_mul.setBackground(darkOrange);
        jb_mul.setForeground(Color.white);
        jb_mul.setBounds(210, 140, 50, 50);
        jb_mul.setFont(new Font("Arial", Font.BOLD, 20));
        jb_mul.setFocusPainted(false);
        jb_mul.addActionListener(this);




        jb_div = new JButton("÷");
        jb_div.setBackground(darkOrange);
        jb_div.setForeground(Color.white);
        jb_div.setBounds(210, 80, 50, 50);
        jb_div.setFont(new Font("Arial", Font.BOLD, 20));
        jb_div.setFocusPainted(false);
        jb_div.addActionListener(this);




        jb_Clear = new JButton("C");
        jb_Clear.setBackground(Color.GRAY);
        jb_Clear.setForeground(Color.white);
        jb_Clear.setBounds(30, 80, 50, 50);
        jb_Clear.setFont(new Font("Arial", Font.BOLD, 20));
        jb_Clear.setFocusPainted(false);
        jb_Clear.addActionListener(this);




        jb_plusorminus = new JButton("±");
        jb_plusorminus.setBackground(Color.GRAY);
        jb_plusorminus.setForeground(Color.white);
        jb_plusorminus.setBounds(90, 80, 50, 50);
        jb_plusorminus.setFont(new Font("Arial", Font.BOLD, 20));
        jb_plusorminus.setFocusPainted(false);
        jb_plusorminus.addActionListener(this);




        jb_percentage = new JButton("%");
        jb_percentage.setBackground(Color.GRAY);
        jb_percentage.setForeground(Color.white);
        jb_percentage.setBounds(150, 80, 50, 50);
        jb_percentage.setFont(new Font("Arial", Font.BOLD, 17));
        jb_percentage.setFocusPainted(false);
        jb_percentage.addActionListener(this);




        // Add buttons to the frame
        frame.add(jb1);
        frame.add(jb2);
        frame.add(jb3);
        frame.add(jb4);
        frame.add(jb5);
        frame.add(jb6);
        frame.add(jb7);
        frame.add(jb8);
        frame.add(jb9);
        frame.add(jb0);
        frame.add(jb_Decimal);
        frame.add(jb_Equals);
        frame.add(jb_add);
        frame.add(jb_sub);
        frame.add(jb_div);
        frame.add(jb_mul);
        frame.add(jb_Clear);
        frame.add(jb_plusorminus);
        frame.add(jb_percentage);




        // Set the window size and make it visible
        frame.setSize(300, 430);
        frame.setLayout(null);
        frame.setVisible(true);
    }




    public void actionPerformed(ActionEvent e) {
        String command = ((JButton) e.getSource()).getText(); //creates a variable and stores the info given by the user (the button the user clicked)
        if ("0123456789.".contains(command)){
            textField.setText(textField.getText() + command);
        }
       
        else if (command.equals("±")){
           
            double checker;
            checker = Double.parseDouble(textField.getText());




            if (checker > 0){
                textField.setText("-" + checker);
            }
            else if (checker < 0){
                textField.setText("+" + Math.abs(checker));
            }
            else {
                textField.setText(textField.getText()); //there is only one possible case here, i.e, checker = 0
            }
           
        }
        else if (command.equals("%")) {
            double percentage = Double.parseDouble(textField.getText());
            percentage = percentage/100; // Convert to percentage
            textField.setText(String.valueOf(percentage));
        }




        else if (command.equals("+") || command.equals("-") || command.equals("×") || command.equals("÷")){
            num1 = Double.parseDouble (textField.getText()); //converts the info into double and saves it in the variable
            operator = command; //sets the operator, depending on the input
            textField.setText(""); //empties the text field
        }
        else if (command.equals("=")){
            num2 = Double.parseDouble (textField.getText()); //saves number two within this variable
            textField.setText(""); //empties the text field again, preparing to display the answer
            double result = 0;  //creating a variable called result




            switch (operator) {
                case "+":
                result = num1 + num2;
                break;




                case "-":
                result = num1 - num2;
                break;




                case "×":
                result = num1 * num2; //change this
                break;




                case "÷":
                if (num2 !=0){
                    result = num1 / num2;
                }
                else{
                    textField.setText("Error, can't divide by 0");
                    return;
                }
                break;
               
            }
            textField.setText(String.valueOf(result));
        }




        else if (command.equals("C")){
            textField.setText(""); //clears everything
            num1 = 0; //clears num1
            num2 = 0; //clears num2
            operator = ""; //clears operator
        }




    }
}
