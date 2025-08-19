package com.alibaba.a.a.d;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class c extends a<JSONObject> {
    public Map<String, b> b;

    public c(int i) {
        super(i);
        this.b = new HashMap();
    }

    public Boolean a(int i, Map<String, String> map) {
        Map<String, b> map2;
        if (map == null || (map2 = this.b) == null) {
            return null;
        }
        for (String str : map2.keySet()) {
            if (!this.b.get(str).a(map.get(str))) {
                return null;
            }
        }
        return Boolean.valueOf(a(i));
    }

    public void b(JSONObject jSONObject) {
        a((c) jSONObject);
    }
}
