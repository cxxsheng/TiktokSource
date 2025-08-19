package com.amap.api.col.s;

/* loaded from: classes41.dex */
public abstract class du {
    public du c;
    public byte[] d;

    public abstract byte[] a(byte[] bArr);

    public void b(byte[] bArr) {
    }

    public du() {
    }

    public final byte[] a() {
        byte[] bArrA = a(this.d);
        du duVar = this.c;
        if (duVar != null) {
            duVar.d = bArrA;
            return duVar.a();
        }
        return bArrA;
    }

    public du(du duVar) {
        this.c = duVar;
    }
}
