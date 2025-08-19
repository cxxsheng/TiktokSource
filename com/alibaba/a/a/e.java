package com.alibaba.a.a;

import android.app.Application;
import com.alibaba.a.a.b;
import com.alibaba.a.a.d;
import java.util.Map;

/* loaded from: classes41.dex */
public class e extends d.a {
    public Application a;

    public e(Application application) {
        this.a = application;
    }

    private com.alibaba.a.a.a.f k(int i) {
        return com.alibaba.a.a.a.f.b(i);
    }

    @Override // com.alibaba.a.a.d
    public void a() {
        b.a(this.a);
    }

    @Override // com.alibaba.a.a.d
    public void a(int i) {
        b.b(i);
    }

    @Override // com.alibaba.a.a.d
    public void a(int i, int i2) {
        b.a(k(i), i2);
    }

    @Override // com.alibaba.a.a.d
    public void a(g gVar, String str) {
        h.a(gVar, str);
    }

    @Override // com.alibaba.a.a.d
    public void a(String str) {
        b.a(str);
    }

    @Override // com.alibaba.a.a.d
    public void a(String str, String str2, double d) {
        b.c.a(str, str2, d);
    }

    @Override // com.alibaba.a.a.d
    public void a(String str, String str2, double d, Map map) {
        b.C0011b.a(str, str2, d, map);
    }

    @Override // com.alibaba.a.a.d
    public void a(String str, String str2, com.alibaba.a.a.g.d dVar, double d, Map map) {
        b.d.a(str, str2, dVar, d, (Map<String, String>) map);
    }

    @Override // com.alibaba.a.a.d
    public void a(String str, String str2, com.alibaba.a.a.g.d dVar, com.alibaba.a.a.g.h hVar, Map map) {
        com.alibaba.a.b.d.i.a("Monitor", "[stat_commit3]");
        b.d.a(str, str2, dVar, hVar, (Map<String, String>) map);
    }

    @Override // com.alibaba.a.a.d
    public void a(String str, String str2, com.alibaba.a.a.g.f fVar) {
        b.a(str, str2, fVar);
    }

    @Override // com.alibaba.a.a.d
    public void a(String str, String str2, com.alibaba.a.a.g.f fVar, com.alibaba.a.a.g.c cVar) {
        b.a(str, str2, fVar, cVar);
    }

    @Override // com.alibaba.a.a.d
    public void a(String str, String str2, com.alibaba.a.a.g.f fVar, com.alibaba.a.a.g.c cVar, boolean z) {
        b.a(str, str2, fVar, cVar, z);
    }

    @Override // com.alibaba.a.a.d
    public void a(String str, String str2, com.alibaba.a.a.g.f fVar, boolean z) {
        b.a(str, str2, fVar, z);
    }

    @Override // com.alibaba.a.a.d
    public void a(String str, String str2, String str3) {
        b.d.a(str, str2, str3);
    }

    @Override // com.alibaba.a.a.d
    public void a(String str, String str2, String str3, double d, Map map) {
        b.C0011b.a(str, str2, str3, d, map);
    }

    @Override // com.alibaba.a.a.d
    public void a(String str, String str2, String str3, String str4, String str5, Map map) {
        b.a.a(str, str2, str3, str4, str5, map);
    }

    @Override // com.alibaba.a.a.d
    public void a(String str, String str2, String str3, String str4, Map map) {
        b.a.a(str, str2, str3, str4, map);
    }

    @Override // com.alibaba.a.a.d
    public void a(String str, String str2, String str3, Map map) {
        b.a.a(str, str2, str3, map);
    }

    @Override // com.alibaba.a.a.d
    public void a(String str, String str2, Map map) {
        b.a.a(str, str2, map);
    }

    @Override // com.alibaba.a.a.d
    public void a(Map map) {
        b.a((Map<String, String>) map);
    }

    @Override // com.alibaba.a.a.d
    public void a(boolean z) {
        b.a(z);
    }

    @Override // com.alibaba.a.a.d
    public void a(boolean z, String str, String str2, String str3) {
        b.a(z, str, str2, str3);
    }

    @Override // com.alibaba.a.a.d
    public boolean a(String str, String str2) {
        return b.C0011b.a(str, str2);
    }

    @Override // com.alibaba.a.a.d
    public void b() {
        b.b();
    }

    @Override // com.alibaba.a.a.d
    public void b(int i) {
        b.a(i);
    }

    @Override // com.alibaba.a.a.d
    public void b(g gVar, String str) {
        h.b(gVar, str);
    }

    @Override // com.alibaba.a.a.d
    public void b(String str, String str2, double d, Map map) {
        b.d.a(str, str2, d, map);
    }

    @Override // com.alibaba.a.a.d
    public void b(String str, String str2, String str3) {
        b.d.b(str, str2, str3);
    }

    @Override // com.alibaba.a.a.d
    public boolean b(String str, String str2) {
        return b.c.a(str, str2);
    }

    @Override // com.alibaba.a.a.d
    public void c() {
        b.c();
    }

    @Override // com.alibaba.a.a.d
    public void c(int i) {
        b.C0011b.a(i);
    }

    @Override // com.alibaba.a.a.d
    public boolean c(String str, String str2) {
        return b.a.a(str, str2);
    }

    @Override // com.alibaba.a.a.d
    public void d() {
        b.a();
    }

    @Override // com.alibaba.a.a.d
    public void d(int i) {
        b.C0011b.b(i);
    }

    @Override // com.alibaba.a.a.d
    public boolean d(String str, String str2) {
        return b.d.a(str, str2);
    }

    @Override // com.alibaba.a.a.d
    public void e(int i) {
        b.c.a(i);
    }

    @Override // com.alibaba.a.a.d
    public void f(int i) {
        b.c.b(i);
    }

    @Override // com.alibaba.a.a.d
    public void g(int i) {
        b.a.a(i);
    }

    @Override // com.alibaba.a.a.d
    public void h(int i) {
        b.a.b(i);
    }

    @Override // com.alibaba.a.a.d
    public void i(int i) {
        b.d.a(i);
    }

    @Override // com.alibaba.a.a.d
    public void j(int i) {
        b.d.b(i);
    }
}
