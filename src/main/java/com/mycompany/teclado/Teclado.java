/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.teclado;

/**
 *
 * @author Elia
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Teclado extends JFrame implements ActionListener {

    JTextField caja;

    public Teclado(){

        setTitle("Teclado");
        setSize(700,300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5,5));

        caja = new JTextField();
        caja.setFont(new Font("Arial",Font.BOLD,18));
        caja.setEditable(false);   
        caja.setHorizontalAlignment(JTextField.LEFT);
        add(caja,BorderLayout.NORTH);

        JPanel teclado = new JPanel(new GridLayout(4,1,5,5));

        teclado.add(crearFila("1234567890"));
        teclado.add(crearFila("QWERTYUIOP"));
        teclado.add(crearFila("ASDFGHJKL"));
        teclado.add(crearFila("ZXCVBNM"));

        add(teclado,BorderLayout.CENTER);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel crearFila(String letras){

        JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER,5,5));

        for(char c : letras.toCharArray()){

            JButton b = new JButton(""+c);

            b.setPreferredSize(new Dimension(50,40));
            b.setFont(new Font("Arial",Font.BOLD,14));

            b.addActionListener(this);

            p.add(b);
        }

        return p;
    }

    public void actionPerformed(ActionEvent e){

        String tecla = ((JButton)e.getSource()).getText();

        caja.setText(caja.getText() + tecla);
    }

    public static void main(String[] args){
        new Teclado();
    }
}