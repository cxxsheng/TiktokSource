package com.alibaba.a.a.d;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class e extends i {
    public int c;
    public int d;

    public e(String str, int i, int i2) {
        super(str, 0);
        this.c = i;
        this.d = i2;
    }

    public boolean a(int i, Boolean bool, Map<String, String> map) {
        com.alibaba.a.b.d.i.a("AlarmMonitorPointSampling", "samplingSeed:", Integer.valueOf(i), "isSuccess:", bool, "successSampling:", Integer.valueOf(this.c), "failSampling:", Integer.valueOf(this.d));
        List<c> list = this.b;
        if (list != null && map != null) {
            Iterator<c> it = list.iterator();
            while (it.hasNext()) {
                Boolean boolA = it.next().a(i, map);
                if (boolA != null) {
                    return boolA.booleanValue();
                }
            }
        }
        return a(i, bool.booleanValue());
    }

    @Override // com.alibaba.a.a.d.i
    public /* bridge */ /* synthetic */ boolean a(int i, Map map) {
        return super.a(i, (Map<String, String>) map);
    }

    public boolean a(int i, boolean z) {
        return z ? i < this.c : i < this.d;
    }

    @Override // com.alibaba.a.a.d.i
    public void b(JSONObject jSONObject) {
        super.b(jSONObject);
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
            com.alibaba.a.b.d.i.a("AlarmMonitorPointSampling", "[updateSelfSampling]", jSONObject, "successSampling:", numValueOf, "failSampling", numValueOf2);
        } catch (Exception unused) {
        }
    }
}
