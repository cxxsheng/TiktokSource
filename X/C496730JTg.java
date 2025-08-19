package X;

import org.json.JSONObject;

/* renamed from: X.0JTg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C496730JTg {
    public long LIZ;
    public long LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public long LJ = 1000001;
    public long LJFF;
    public float LJI;
    public float LJII;
    public int LJIIIIZZ;

    public final synchronized JSONObject LIZ() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("max_mem", this.LIZLLL);
        jSONObject.put("min_mem", this.LJ);
        jSONObject.put("avg_mem", this.LJFF);
        jSONObject.put("max_mem_rate", Float.valueOf(this.LJI));
        jSONObject.put("avg_mem_rate", Float.valueOf(this.LJII));
        jSONObject.put("trim_mem_times", this.LIZJ);
        jSONObject.put("trim_mem_first_ts", this.LIZ);
        jSONObject.put("trim_mem_last_ts", this.LIZIZ);
        jSONObject.put("mem_record_times", this.LJIIIIZZ);
        return jSONObject;
    }
}
