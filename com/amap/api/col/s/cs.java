package com.amap.api.col.s;

/* loaded from: classes41.dex */
public abstract class cs {
    public cs a;

    public abstract byte[] a(byte[] bArr);

    public cs() {
    }

    public cs(cs csVar) {
        this.a = csVar;
    }

    public final byte[] b(byte[] bArr) {
        cs csVar = this.a;
        if (csVar != null) {
            bArr = csVar.b(bArr);
        }
        return a(bArr);
    }
}
