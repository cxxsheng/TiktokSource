package com.alibaba.a.a.c;

import org.json.JSONArray;

/* loaded from: classes30.dex */
public class d extends JSONArray implements b {
    @Override // com.alibaba.a.a.c.b
    public void a(Object... objArr) {
    }

    @Override // com.alibaba.a.a.c.b
    public void d() {
        for (int i = 0; i < length(); i++) {
            Object objOpt = opt(i);
            if (objOpt != null && (objOpt instanceof b)) {
                a.a().a((a) objOpt);
            }
        }
    }
}
