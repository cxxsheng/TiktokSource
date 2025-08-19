package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13a3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20075613a3 {
    public C20082213b7 LIZ;

    public final void LIZ() throws JSONException {
        C20082213b7 c20082213b7 = this.LIZ;
        if (c20082213b7 != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("group_id", (Object) null);
                jSONObject.put("play_url", (Object) null);
                jSONObject.put("play_sess", (Object) null);
                jSONObject.put("video_size", c20082213b7.LIZIZ);
                jSONObject.put("report_tag", 2);
                jSONObject.put("player_type", (Object) null);
                jSONObject.put("vduration", c20082213b7.LIZJ);
                jSONObject.put("pre_cache_size", c20082213b7.LIZ);
                jSONObject.put("internet_speed", (Object) null);
                for (String str : c20082213b7.LIZLLL.keySet()) {
                    jSONObject.put(str, c20082213b7.LIZLLL.get(str));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.ev.vid111", "getVideoPlayFinishJSON", "org/json/JSONException", ProfileManager.VERSION);
            }
            IEvent iEventLIZJ = C20059413Tx.LIZJ();
            if (iEventLIZJ != null) {
                iEventLIZJ.onEvent("video_play_finish", jSONObject);
            }
            C13ZA.LIZ();
        }
    }
}
