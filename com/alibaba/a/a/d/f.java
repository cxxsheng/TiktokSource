package com.alibaba.a.a.d;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class f extends g {
    public String b;
    public int e;
    public int f;

    public f(com.alibaba.a.a.a.f fVar, int i) {
        super(fVar, i);
        this.b = "AlarmSampling";
        this.e = i;
        this.f = i;
    }

    @Override // com.alibaba.a.a.d.a
    public void a(JSONObject jSONObject) {
        super.a((f) jSONObject);
        int i = this.a;
        this.e = i;
        this.f = i;
        try {
            Integer numValueOf = Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "successSampling"));
            if (numValueOf != null) {
                this.e = numValueOf.intValue();
            }
            Integer numValueOf2 = Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "failSampling"));
            if (numValueOf2 != null) {
                this.f = numValueOf2.intValue();
            }
        } catch (Exception unused) {
        }
    }

    public boolean a(int i, String str, String str2, Boolean bool, Map<String, String> map) {
        h hVar;
        String str3 = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failSampling:");
        sb.append(this.f);
        com.alibaba.a.b.d.i.a(str3, "samplingSeed:", Integer.valueOf(i), "isSuccess:", bool, "successSampling:", Integer.valueOf(this.e), StringBuilderCache.release(sb));
        Map<String, h> map2 = this.c;
        return (map2 == null || (hVar = map2.get(str)) == null || !(hVar instanceof d)) ? bool.booleanValue() ? i < this.e : i < this.f : ((d) hVar).a(i, str2, bool, map);
    }

    @Override // com.alibaba.a.a.d.g
    public /* bridge */ /* synthetic */ boolean a(int i, String str, String str2, Map map) {
        return super.a(i, str, str2, map);
    }

    @Override // com.alibaba.a.a.d.g
    public void b(int i) {
        super.b(i);
        this.e = i;
        this.f = i;
    }

    @Override // com.alibaba.a.a.d.g
    public void b(JSONObject jSONObject) {
        a((f) jSONObject);
        c(jSONObject);
        this.c.clear();
        try {
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "metrics");
            if (jSONArray != null) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    String string = JSONObjectProtectorUtils.getString(jSONObject2, "module");
                    if (com.alibaba.a.a.f.b.a(string)) {
                        h dVar = this.c.get(string);
                        if (dVar == null) {
                            dVar = new d(string, this.e, this.f);
                            this.c.put(string, dVar);
                        }
                        dVar.b(jSONObject2);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }
}
