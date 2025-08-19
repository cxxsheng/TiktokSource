package com.amap.api.col.s;

import com.amap.api.col.s.df;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public final class ck extends br {
    public byte[] a;
    public String b;

    @Override // com.amap.api.col.s.df
    public final boolean b_() {
        return false;
    }

    @Override // com.amap.api.col.s.df
    public final Map<String, String> e() {
        return null;
    }

    @Override // com.amap.api.col.s.df
    public final byte[] g() {
        return this.a;
    }

    @Override // com.amap.api.col.s.df
    public final Map<String, String> f() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/zip");
        map.put("Content-Length", String.valueOf(this.a.length));
        return map;
    }

    @Override // com.amap.api.col.s.df
    public final String h() {
        String strC = bw.c(cf.b);
        byte[] bArrA = bw.a(cf.a);
        byte[] bArr = new byte[bArrA.length + 50];
        System.arraycopy(this.a, 0, bArr, 0, 50);
        System.arraycopy(bArrA, 0, bArr, 50, bArrA.length);
        return String.format(strC, ProfileManager.VERSION, this.b, ProfileManager.VERSION, "open", bs.a(bArr));
    }

    public ck(byte[] bArr, String str) {
        this.b = ProfileManager.VERSION;
        this.a = (byte[]) bArr.clone();
        this.b = str;
        a(df.a.SINGLE);
        a(df.c.HTTP);
    }
}
