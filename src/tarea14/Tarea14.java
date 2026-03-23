/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea14;
import java.util.Scanner;

/**
 *
 * @author LIXI
 */
public class Tarea14 {
   public static double promedio (double n1, double n2, double n3){
     double promedio = (n1 + n2 + n3) / 3 ;
     return promedio;
   }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        double n1;
        double n2;
        double n3;
        double promedio;
        
        System.out.println("Ingrese la nota 1: ");
        n1 = sc.nextDouble();
        
        System.out.println("Ingrese la nota 2: ");
        n2 = sc.nextDouble();
        
        System.out.println("Ingrese la nota 3: ");
        n3 = sc.nextDouble();
        
        promedio = promedio(n1, n2, n3);
        System.out.println("El promedio de las notas es: " + promedio);
    }
    
}
