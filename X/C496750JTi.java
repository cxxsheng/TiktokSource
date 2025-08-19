package X;

import com.tt.miniapp.monitor.performance.PerfDataPacker;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JTi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C496750JTi {
    public float LIZ;
    public float LIZIZ = 101.0f;
    public float LIZJ;
    public int LIZLLL;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        PerfDataPacker.Companion companion = PerfDataPacker.Companion;
        jSONObject.put("avg_temperature", companion.keepTwoSignificantDigits(this.LIZJ / 10.0d));
        jSONObject.put("max_temperature", companion.keepTwoSignificantDigits(this.LIZ / 10.0d));
        jSONObject.put("temp_record_times", this.LIZLLL);
        return jSONObject;
    }
}
