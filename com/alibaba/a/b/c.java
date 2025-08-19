package com.alibaba.a.b;

import java.util.Map;

/* loaded from: classes41.dex */
public class c {
    public static final c a = new c();
    public boolean b;
    public boolean c;
    public String d;
    public Map<String, String> e;
    public boolean f;
    public boolean g;
    public String h;
    public String i;
    public String j;
    public boolean k;

    public static c a() {
        return a;
    }

    public synchronized void a(String str) {
        this.h = str;
    }

    public synchronized void a(Map<String, String> map) {
        this.e = map;
    }

    public synchronized void b() {
        this.g = true;
    }

    public synchronized boolean c() {
        return this.g;
    }

    public synchronized Map<String, String> d() {
        return this.e;
    }
}
