package com.example;

public abstract class Empleado {
    private String nombre;
    private String id;

    // Constructor para inicializar atributos comunes
    public Empleado(String nombre, String id) {
        this.nombre = nombre;
        this.id = id;
    }

    // Métodos concretos (todos los empleados los usan igual)
    public String getNombre() { return nombre; }
    public String getId() { return id; }

    // MÉTODO ABSTRACTO: Cada tipo de empleado calculará su salario de forma distinta
    public abstract double calcularSalario();

    // Método concreto que usa el método abstracto (Polimorfismo en acción)
    public void mostrarReciboPago() {
        System.out.println("--- RECIBO DE PAGO ---");
        System.out.println("Empleado: " + nombre + " (ID: " + id + ")");
        System.out.println("Sueldo a pagar: $" + calcularSalario());
        System.out.println("----------------------");
    }
}

