package com.alibaba.a.a.d;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class g extends a<JSONObject> {
    public com.alibaba.a.a.a.f b;
    public Map<String, h> c;
    public int d;

    public g(com.alibaba.a.a.a.f fVar, int i) {
        super(i);
        this.d = -1;
        this.b = fVar;
        this.c = Collections.synchronizedMap(new HashMap());
    }

    public boolean a(int i, String str, String str2, Map<String, String> map) {
        h hVar;
        Map<String, h> map2 = this.c;
        return (map2 == null || (hVar = map2.get(str)) == null) ? i < this.a : hVar.a(i, str2, map);
    }

    public void b(int i) {
        this.a = i;
    }

    public void b(JSONObject jSONObject) {
        a((g) jSONObject);
        c(jSONObject);
        this.c.clear();
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("metrics");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                    String strOptString = jSONObject2.optString("module");
                    if (com.alibaba.a.a.f.b.a(strOptString)) {
                        h hVar = this.c.get(strOptString);
                        if (hVar == null) {
                            hVar = new h(strOptString, this.a);
                            this.c.put(strOptString, hVar);
                        }
                        hVar.b(jSONObject2);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public void c(JSONObject jSONObject) {
        com.alibaba.a.a.a.f fVar;
        com.alibaba.a.b.d.i.a("EventTypeSampling", "[updateEventTypeTriggerCount]", this, jSONObject);
        if (jSONObject == null) {
            return;
        }
        try {
            int iOptInt = jSONObject.optInt("cacheCount");
            if (iOptInt <= 0 || (fVar = this.b) == null) {
                return;
            }
            fVar.a(iOptInt);
        } catch (Throwable th) {
            com.alibaba.a.b.d.i.a("EventTypeSampling", "updateTriggerCount", th);
        }
    }
}
