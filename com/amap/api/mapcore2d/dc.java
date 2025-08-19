package com.amap.api.mapcore2d;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public class dc extends ew {
    public String b;
    public Map<String, String> a = new HashMap();
    public Map<String, String> f = new HashMap();

    @Override // com.amap.api.mapcore2d.ew
    public Map<String, String> f() {
        return this.a;
    }

    @Override // com.amap.api.mapcore2d.ew
    public Map<String, String> g() {
        return this.f;
    }

    @Override // com.amap.api.mapcore2d.ew
    public String h() {
        return this.b;
    }

    public void a(String str) {
        this.b = str;
    }

    public void a(Map<String, String> map) {
        this.a.clear();
        this.a.putAll(map);
    }

    public void b(Map<String, String> map) {
        this.f.clear();
        this.f.putAll(map);
    }
}
