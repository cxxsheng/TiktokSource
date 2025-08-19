package com.amap.api.mapcore2d;

import java.util.HashMap;
import java.util.Map;

@du(a = "file")
/* loaded from: classes41.dex */
public class ee {

    @dv(a = "fname", b = 6)
    public String a;

    @dv(a = "md", b = 6)
    public String b;

    @dv(a = "sname", b = 6)
    public String c;

    @dv(a = "version", b = 6)
    public String d;

    @dv(a = "dversion", b = 6)
    public String e;

    @dv(a = "status", b = 6)
    public String f;

    public ee() {
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }

    public String e() {
        return this.e;
    }

    public String f() {
        return this.f;
    }

    public static class a {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f = "copy";

        public ee a() {
            return new ee(this);
        }

        public a a(String str) {
            this.f = str;
            return this;
        }

        public a(String str, String str2, String str3, String str4, String str5) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = str5;
        }
    }

    public void c(String str) {
        this.f = str;
    }

    public static String a(String str) {
        HashMap map = new HashMap();
        map.put("sname", str);
        return dt.a((Map<String, String>) map);
    }

    public static String b(String str) {
        HashMap map = new HashMap();
        map.put("fname", str);
        return dt.a((Map<String, String>) map);
    }

    public ee(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
    }

    public static String b(String str, String str2) {
        HashMap map = new HashMap();
        map.put("sname", str);
        map.put("status", str2);
        return dt.a((Map<String, String>) map);
    }

    public static String a(String str, String str2) {
        HashMap map = new HashMap();
        map.put("sname", str);
        map.put("dversion", str2);
        return dt.a((Map<String, String>) map);
    }

    public static String a(String str, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        map.put("fname", str);
        map.put("sname", str2);
        map.put("dversion", str4);
        map.put("version", str3);
        return dt.a((Map<String, String>) map);
    }
}
