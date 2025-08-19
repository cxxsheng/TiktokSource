package X;

import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import org.json.JSONObject;

/* renamed from: X.0JTf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C496720JTf {
    public PerformanceEntity.CpuInfo LIZ;
    public float LIZIZ;
    public float LIZJ = 101.0f;
    public float LIZLLL;
    public int LJ;
    public long LJFF;

    public final synchronized JSONObject LIZ() {
        JSONObject jSONObject;
        Double dValueOf;
        jSONObject = new JSONObject();
        PerformanceEntity.CpuInfo cpuInfo = this.LIZ;
        if (cpuInfo != null) {
            dValueOf = Double.valueOf(cpuInfo.cpuRate);
        } else {
            dValueOf = null;
        }
        jSONObject.put("last_cpu", dValueOf);
        jSONObject.put("max_cpu", Float.valueOf(this.LIZIZ));
        jSONObject.put("min_cpu", Float.valueOf(this.LIZJ));
        jSONObject.put("avg_cpu", Float.valueOf(this.LIZLLL));
        jSONObject.put("max_cpu_ts", this.LJFF);
        jSONObject.put("cpu_record_times", this.LJ);
        return jSONObject;
    }
}
