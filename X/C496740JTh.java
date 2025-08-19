package X;

import com.tt.miniapp.monitor.performance.PerfDataPacker;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JTh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C496740JTh {
    public double LIZ;
    public double LIZIZ = 101.0d;
    public double LIZJ;
    public int LIZLLL;
    public double LJ;
    public double LJFF;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        PerfDataPacker.Companion companion = PerfDataPacker.Companion;
        jSONObject.put("avg_fps", companion.keepTwoSignificantDigits(this.LIZJ));
        jSONObject.put("min_fps", companion.keepTwoSignificantDigits(this.LIZIZ));
        jSONObject.put("max_fps", companion.keepTwoSignificantDigits(this.LIZ));
        jSONObject.put("game_stutter", this.LJ);
        jSONObject.put("avg_game_jank", this.LJFF);
        jSONObject.put("fps_record_times", this.LIZLLL);
        return jSONObject;
    }
}
