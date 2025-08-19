package com.amap.api.mapcore2d;

/* loaded from: classes41.dex */
public abstract class df {
    public df a;

    public abstract byte[] a(byte[] bArr);

    public df() {
    }

    public df(df dfVar) {
        this.a = dfVar;
    }

    private byte[] c(byte[] bArr) {
        df dfVar = this.a;
        if (dfVar != null) {
            return dfVar.b(bArr);
        }
        return bArr;
    }

    public byte[] b(byte[] bArr) {
        return a(c(bArr));
    }
}
