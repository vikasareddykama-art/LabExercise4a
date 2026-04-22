package demo;


//4a. Java Swing program with JFrame, JLabel, JTextField and JButton

import javax.swing.*;
import java.awt.event.*;

public class SimpleForm4a {

 public static void main(String[] args) {

     // Create Frame
     JFrame frame = new JFrame("Simple Swing Form");

     // Create Components
     JLabel label = new JLabel("Enter your name:");
     JTextField textField = new JTextField();
     JButton button = new JButton("Submit");
     JLabel result = new JLabel("");

     // Set Bounds (x, y, width, height)
     label.setBounds(50, 50, 150, 30);
     textField.setBounds(200, 50, 150, 30);
     button.setBounds(150, 100, 100, 30);
     result.setBounds(100, 150, 250, 30);

     // Add Action to Button
     button.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent e) {
             String name = textField.getText();
             result.setText("Hello " + name + "!");
         }
     });

     // Add components to frame
     frame.add(label);
     frame.add(textField);
     frame.add(button);
     frame.add(result);

     // Frame settings
     frame.setSize(400, 300);
     frame.setLayout(null);
     frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     frame.setVisible(true);
 }
}