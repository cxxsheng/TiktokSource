package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19kC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21667319kC {
    public long LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public String LJFF;
    public JSONObject LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;

    public C21667319kC() {
    }

    public final String toString() {
        return LIZ();
    }

    public final String LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("start_time", this.LIZ);
            jSONObject.put("session_id", this.LIZIZ);
            jSONObject.put("is_front_continuous", this.LIZJ);
            jSONObject.put("front_session_id", this.LIZLLL);
            jSONObject.put("is_end_continuous", this.LJ);
            jSONObject.put("end_session_id", this.LJFF);
            jSONObject.put("latest_end_time", this.LJII);
            jSONObject.put("non_task_time", this.LJIIIIZZ);
            jSONObject.put("tea_event_index", this.LJIIIZ);
            JSONObject jSONObject2 = this.LJI;
            if (jSONObject2 != null) {
                jSONObject.put("flatParams", jSONObject2);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.app1.ta.TaskSession", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public C21667319kC(long j, long j2) {
        this.LIZ = j;
        List<String> list = C21665419jt.LJIIZILJ;
        this.LIZIZ = UUID.randomUUID().toString();
        this.LJIIIZ = j2;
    }
}
