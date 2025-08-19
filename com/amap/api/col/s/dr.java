package com.amap.api.col.s;

import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes41.dex */
public final class dr extends du {
    public StringBuilder a;
    public boolean b;

    public dr() {
        this.a = new StringBuilder();
        this.b = true;
    }

    public dr(du duVar) {
        super(duVar);
        this.a = new StringBuilder();
        this.b = true;
    }

    @Override // com.amap.api.col.s.du
    public final byte[] a(byte[] bArr) {
        byte[] bArrA = bw.a(this.a.toString());
        this.d = bArrA;
        this.b = true;
        StringBuilder sb = this.a;
        sb.delete(0, sb.length());
        return bArrA;
    }

    @Override // com.amap.api.col.s.du
    public final void b(byte[] bArr) {
        String strA = bw.a(bArr);
        if (this.b) {
            this.b = false;
        } else {
            this.a.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        StringBuilder sb = this.a;
        sb.append("{\"log\":\"");
        sb.append(strA);
        sb.append("\"}");
    }
}
