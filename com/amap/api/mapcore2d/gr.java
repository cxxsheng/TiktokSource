package com.amap.api.mapcore2d;

import android.content.Context;
import java.util.Map;

/* loaded from: classes41.dex */
public final class gr extends es {
    public Map<String, String> f;
    public String g;
    public byte[] h;
    public byte[] i;
    public boolean j;
    public String k;
    public Map<String, String> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5200m;
    public String n;

    public gr(Context context, da daVar) {
        super(context, daVar);
        this.n = "";
        this.g = "";
    }

    public final void a(String str) {
        this.k = str;
    }

    public final void a(Map<String, String> map) {
        this.l = map;
    }

    public final void b(String str) {
        this.g = str;
    }

    public final void b(Map<String, String> map) {
        this.f = map;
    }

    public final void b(byte[] bArr) {
        this.h = bArr;
    }

    @Override // com.amap.api.mapcore2d.es
    public final byte[] b() {
        return this.h;
    }

    @Override // com.amap.api.mapcore2d.es
    public final byte[] c() {
        return this.i;
    }

    @Override // com.amap.api.mapcore2d.es
    public final boolean e() {
        return this.j;
    }

    @Override // com.amap.api.mapcore2d.ew
    public final Map<String, String> f() {
        return this.f;
    }

    @Override // com.amap.api.mapcore2d.es, com.amap.api.mapcore2d.ew
    public final Map<String, String> g() {
        return this.l;
    }

    @Override // com.amap.api.mapcore2d.ew
    public final String h() {
        return this.g;
    }

    @Override // com.amap.api.mapcore2d.es
    public final String j() {
        return this.k;
    }

    @Override // com.amap.api.mapcore2d.es
    public final boolean k() {
        return this.f5200m;
    }

    @Override // com.amap.api.mapcore2d.ew
    public final String m() {
        return this.n;
    }

    public final void q() {
        this.j = true;
    }

    public final void r() {
        this.f5200m = true;
    }
}
