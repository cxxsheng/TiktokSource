package com.amap.api.col.s;

import com.amap.api.col.s.df;
import java.util.Map;

/* loaded from: classes41.dex */
public final class cy extends df {
    public byte[] a;
    public Map<String, String> b;

    @Override // com.amap.api.col.s.df
    public final Map<String, String> f() {
        return null;
    }

    @Override // com.amap.api.col.s.df
    public final String h() {
        return "https://adiu.amap.com/ws/device/adius";
    }

    @Override // com.amap.api.col.s.df
    public final Map<String, String> e() {
        return this.b;
    }

    @Override // com.amap.api.col.s.df
    public final byte[] g() {
        return this.a;
    }

    public cy(byte[] bArr, Map<String, String> map) {
        this.a = bArr;
        this.b = map;
        a(df.a.SINGLE);
        a(df.c.HTTPS);
    }
}
