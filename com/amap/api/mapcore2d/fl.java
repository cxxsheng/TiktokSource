package com.amap.api.mapcore2d;

import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes41.dex */
public class fl extends fo {
    public StringBuilder a;
    public boolean b;

    public fl() {
        this.a = new StringBuilder();
        this.b = true;
    }

    public fl(fo foVar) {
        super(foVar);
        this.a = new StringBuilder();
        this.b = true;
    }

    @Override // com.amap.api.mapcore2d.fo
    public byte[] a(byte[] bArr) {
        byte[] bArrA = db.a(this.a.toString());
        c(bArrA);
        this.b = true;
        StringBuilder sb = this.a;
        sb.delete(0, sb.length());
        return bArrA;
    }

    @Override // com.amap.api.mapcore2d.fo
    public void b(byte[] bArr) {
        String strA = db.a(bArr);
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
