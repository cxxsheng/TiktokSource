package com.amap.api.mapcore2d;

import java.net.Proxy;

/* loaded from: classes41.dex */
public class et {
    public eu a;
    public ew b;

    public interface a {
        void a(Throwable th);

        void a(byte[] bArr, long j);

        void b();

        void c();
    }

    public et(ew ewVar) {
        this(ewVar, 0L, -1L);
    }

    public void a(a aVar) {
        this.a.a(this.b.h(), this.b.n(), this.b.m(), this.b.f(), this.b.g(), this.b.a_(), aVar);
    }

    public et(ew ewVar, long j, long j2) {
        this(ewVar, j, j2, false);
    }

    public et(ew ewVar, long j, long j2, boolean z) {
        this.b = ewVar;
        Proxy proxy = ewVar.e;
        eu euVar = new eu(ewVar.c, ewVar.d, proxy == null ? null : proxy, z);
        this.a = euVar;
        euVar.b(j2);
        this.a.a(j);
    }
}
