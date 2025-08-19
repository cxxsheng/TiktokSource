package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0isX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263620isX {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final JSONObject LJ;
    public final JSONObject LJFF;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("log_type", "service_monitor");
            jSONObject.put("event_type", BgAudioManagerClient.API_CALLBACK_EXCEPTION);
            jSONObject.put("service", this.LIZJ);
            jSONObject.put("status", this.LIZLLL);
            jSONObject.put("category", this.LJ);
            jSONObject.put("metric", this.LJFF);
            jSONObject.put("sid", C1264990iuk.LIZIZ());
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("crash_time", this.LIZIZ);
            jSONObject.put("process_name", C442860HIb.LIZJ());
            jSONObject.put("crash_thread_name", this.LIZ);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.ev.EventReportData", "tjob", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public C1263620isX(String str, long j, String str2, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = str2;
        this.LIZLLL = i;
        this.LJ = jSONObject;
        this.LJFF = jSONObject2;
    }
}
