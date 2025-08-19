package com.amap.api.mapcore2d;

/* loaded from: classes41.dex */
public abstract class fo {
    public fo c;
    public byte[] d;

    public abstract byte[] a(byte[] bArr);

    public void b(byte[] bArr) {
    }

    public fo() {
    }

    public byte[] a() {
        byte[] bArrA = a(this.d);
        fo foVar = this.c;
        if (foVar != null) {
            foVar.c(bArrA);
            return this.c.a();
        }
        return bArrA;
    }

    public void c(byte[] bArr) {
        this.d = bArr;
    }

    public fo(fo foVar) {
        this.c = foVar;
    }
}
