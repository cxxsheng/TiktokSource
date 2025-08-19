package com.alibaba.a.a.d;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class d extends h {
    public int c;
    public int d;

    public d(String str, int i, int i2) {
        super(str, 0);
        int i3 = this.a;
        this.c = i3;
        this.d = i3;
    }

    @Override // com.alibaba.a.a.d.a
    public void a(JSONObject jSONObject) {
        super.a((d) jSONObject);
        int i = this.a;
        this.c = i;
        this.d = i;
        try {
            Integer numValueOf = Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "successSampling"));
            if (numValueOf != null) {
                this.c = numValueOf.intValue();
            }
            Integer numValueOf2 = Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "failSampling"));
            if (numValueOf2 != null) {
                this.d = numValueOf2.intValue();
            }
            com.alibaba.a.b.d.i.a("AlarmModuleSampling", "[updateSelfSampling]", jSONObject, "successSampling:", numValueOf, "failSampling");
        } catch (Exception unused) {
        }
    }

    public boolean a(int i, String str, Boolean bool, Map<String, String> map) {
        i iVar;
        com.alibaba.a.b.d.i.a("AlarmModuleSampling", "samplingSeed:", Integer.valueOf(i), "isSuccess:", bool, "successSampling:", Integer.valueOf(this.c), "failSampling:", Integer.valueOf(this.d));
        Map<String, i> map2 = this.b;
        return (map2 == null || (iVar = map2.get(str)) == null || !(iVar instanceof e)) ? a(i, bool.booleanValue()) : ((e) iVar).a(i, bool, map);
    }

    @Override // com.alibaba.a.a.d.h
    public /* bridge */ /* synthetic */ boolean a(int i, String str, Map map) {
        return super.a(i, str, map);
    }

    public boolean a(int i, boolean z) {
        return z ? i < this.c : i < this.d;
    }

    @Override // com.alibaba.a.a.d.h
    public void b(JSONObject jSONObject) {
        a((d) jSONObject);
        try {
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "monitorPoints");
            if (jSONArray != null) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    String string = JSONObjectProtectorUtils.getString(jSONObject2, "monitorPoint");
                    if (com.alibaba.a.a.f.b.a(string)) {
                        i eVar = this.b.get(string);
                        if (eVar == null) {
                            eVar = new e(string, this.c, this.d);
                            this.b.put(string, eVar);
                        }
                        eVar.b(jSONObject2);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }
}
