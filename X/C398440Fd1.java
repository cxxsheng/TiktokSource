package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Fd1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398440Fd1 {
    public static void LIZ(String str, Map map) throws JSONException {
        JSONObject jSONObject;
        try {
            if (map != null) {
                jSONObject = new JSONObject(map);
            } else {
                jSONObject = new JSONObject();
            }
            jSONObject.put("event_type", str);
            C843850Wwm.LIZIZ("ep_note_notice", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.mob.h.epn1", "lepnot4not", "org/json/JSONException", ProfileManager.VERSION);
            C844080Wx9.LIZIZ("ClassroomMob", O.C("error in logEpNoteNotice ", e.getLocalizedMessage()));
        }
    }
}
