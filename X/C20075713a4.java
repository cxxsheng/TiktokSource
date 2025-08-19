package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13a4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20075713a4 {
    public C20082313b8 LIZ;

    public final void LIZ() throws JSONException {
        C20082313b8 c20082313b8 = this.LIZ;
        if (c20082313b8 != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("group_id", (Object) null);
                jSONObject.put("play_url", (Object) null);
                jSONObject.put("play_sess", (Object) null);
                jSONObject.put("video_size", c20082313b8.LIZIZ);
                jSONObject.put("report_tag", 2);
                jSONObject.put("player_type", (Object) null);
                jSONObject.put("vduration", c20082313b8.LIZJ);
                jSONObject.put("pre_cache_size", c20082313b8.LIZ);
                jSONObject.put("internet_speed", (Object) null);
                for (String str : c20082313b8.LIZLLL.keySet()) {
                    jSONObject.put(str, c20082313b8.LIZLLL.get(str));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.ev.vid139", "getPlayTimeJSON", "org/json/JSONException", ProfileManager.VERSION);
            }
            IEvent iEventLIZJ = C20059413Tx.LIZJ();
            if (iEventLIZJ != null) {
                iEventLIZJ.onEvent("play_time", jSONObject);
            }
            C13ZA.LIZ();
        }
    }
}
