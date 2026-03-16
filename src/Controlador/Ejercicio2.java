/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 *

package Controlador;

/**
 *
 * @author samue
 */
import Modelo.FechaModelo;
import Vista.Vista;
import java.util.HashSet;

public class Ejercicio2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Vista vista = new Vista();
    FechaModelo modelo = new FechaModelo();
    
    
    int d1 = vista.pedirDato("dia de la primera fecha");
    int m1 = vista.pedirDato("mes de la primera fecha");
    int a1 = vista.pedirDato("año de la primera fecha");
    
    int d2 = vista.pedirDato("dia de la segunda fecha");
    int m2 = vista.pedirDato("mes de la segunda fecha");
    int a2 = vista.pedirDato("año de la segunda fecha");
    
    modelo.setDia1(d1);
    modelo.setMes1(m1);
    modelo.setAño1 (a1);
    
    modelo.setDia2(d2);
    modelo.setMes2(m2);
    modelo.setAño2(a2);
    
    int diferencia =modelo.calcularDiferenciaDias();
    
    vista.mostrarResultado(diferencia);
        
    }
    
}
