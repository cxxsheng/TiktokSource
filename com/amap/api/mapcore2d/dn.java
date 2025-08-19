package com.amap.api.mapcore2d;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public class dn extends ew {
    public byte[] a;
    public String b;

    @Override // com.amap.api.mapcore2d.ew
    public Map<String, String> g() {
        return null;
    }

    @Override // com.amap.api.mapcore2d.ew
    public byte[] a_() {
        return this.a;
    }

    private String b() {
        byte[] bArrA = db.a(dj.b);
        byte[] bArr = new byte[bArrA.length + 50];
        System.arraycopy(this.a, 0, bArr, 0, 50);
        System.arraycopy(bArrA, 0, bArr, 50, bArrA.length);
        return cx.a(bArr);
    }

    @Override // com.amap.api.mapcore2d.ew
    public Map<String, String> f() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/zip");
        map.put("Content-Length", String.valueOf(this.a.length));
        return map;
    }

    @Override // com.amap.api.mapcore2d.ew
    public String h() {
        return String.format(db.c(dj.c), ProfileManager.VERSION, this.b, ProfileManager.VERSION, "open", b());
    }

    public dn(byte[] bArr, String str) {
        this.b = ProfileManager.VERSION;
        this.a = (byte[]) bArr.clone();
        this.b = str;
    }
}
