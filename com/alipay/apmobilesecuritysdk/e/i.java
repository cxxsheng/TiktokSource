package com.alipay.apmobilesecuritysdk.e;

import O.O;
import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class i {
    public static String a = "";
    public static String b = "";
    public static String c = "";
    public static String d = "";
    public static String e = "";
    public static Map<String, String> f = new HashMap();

    public static synchronized String a(String str) {
        String strC = O.C("apdidTokenCache", str);
        if (f.containsKey(strC)) {
            String str2 = f.get(strC);
            if (com.alipay.sdk.m.z.a.b(str2)) {
                return str2;
            }
        }
        return "";
    }

    public static synchronized void a() {
    }

    public static synchronized void a(b bVar) {
        if (bVar != null) {
            a = bVar.a;
            b = bVar.b;
            c = bVar.c;
        }
    }

    public static synchronized void a(c cVar) {
        if (cVar != null) {
            a = cVar.a;
            b = cVar.b;
            d = cVar.d;
            e = cVar.e;
            c = cVar.c;
        }
    }

    public static synchronized void a(String str, String str2) {
        String strC = O.C("apdidTokenCache", str);
        if (f.containsKey(strC)) {
            f.remove(strC);
        }
        f.put(strC, str2);
    }

    public static synchronized boolean a(Context context, String str) {
        long jA;
        try {
            jA = h.a(context);
        } catch (Throwable unused) {
        }
        if (jA < 0) {
            jA = 86400000;
        }
        try {
            if (Math.abs(System.currentTimeMillis() - h.h(context, str)) < jA) {
                return true;
            }
        } finally {
            return false;
        }
        return false;
    }

    public static synchronized String b() {
        return a;
    }

    public static void b(String str) {
        a = str;
    }

    public static synchronized String c() {
        return b;
    }

    public static void c(String str) {
        b = str;
    }

    public static synchronized String d() {
        return d;
    }

    public static void d(String str) {
        c = str;
    }

    public static synchronized String e() {
        return e;
    }

    public static void e(String str) {
        d = str;
    }

    public static synchronized String f() {
        return c;
    }

    public static void f(String str) {
        e = str;
    }

    public static synchronized c g() {
        return new c(a, b, c, d, e);
    }

    public static void h() {
        f.clear();
        a = "";
        b = "";
        d = "";
        e = "";
        c = "";
    }
}
