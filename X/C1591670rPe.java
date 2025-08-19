package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0rPe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591670rPe {
    public final long LIZ;
    public boolean LIZIZ;
    public String LIZJ;
    public long LIZLLL;

    public final void LIZ() throws JSONException {
        if (this.LIZLLL <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZLLL;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("use_preload_v3", C1591610rPY.LIZJ());
        jSONObject.put("use_self_api", true);
        jSONObject.put("history_fetch_success", this.LIZIZ);
        String str = this.LIZJ;
        if (str != null) {
            jSONObject.put("history_fetch_failed_reason", str);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("use_time", jCurrentTimeMillis);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("room_id", this.LIZ);
        LiveTracingMonitor.LJIIIZ("ttlive_public_screen_first_fetch_status_all", LiveTracingMonitor.EventModule.LIVE_MESSAGE, jCurrentTimeMillis, jSONObject, jSONObject2, jSONObject3);
    }

    public C1591670rPe(long j) {
        this.LIZ = j;
    }
}
