package com.amap.api.mapcore2d;

import java.util.Map;

/* loaded from: classes41.dex */
public class eq extends ew {
    public byte[] a;
    public Map<String, String> b;

    @Override // com.amap.api.mapcore2d.ew
    public Map<String, String> f() {
        return null;
    }

    @Override // com.amap.api.mapcore2d.ew
    public String h() {
        return "https://adiu.amap.com/ws/device/adius";
    }

    @Override // com.amap.api.mapcore2d.ew
    public byte[] a_() {
        return this.a;
    }

    @Override // com.amap.api.mapcore2d.ew
    public Map<String, String> g() {
        return this.b;
    }

    public eq(byte[] bArr, Map<String, String> map) {
        this.a = bArr;
        this.b = map;
    }
}
