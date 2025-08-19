package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Fcy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398410Fcy {
    public static void LIZ(String str, String str2, Map map) throws JSONException {
        JSONObject jSONObject;
        try {
            if (map != null) {
                jSONObject = new JSONObject(map);
            } else {
                jSONObject = new JSONObject();
            }
            jSONObject.put("action_name", str);
            jSONObject.put("event_type", str2);
            C843850Wwm.LIZIZ("ep_add_note_action", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.mob.h.epa", "lepanot4act", "org/json/JSONException", ProfileManager.VERSION);
            C844080Wx9.LIZIZ("ClassroomMob", O.C("error in logEpAddNoteAction ", e.getLocalizedMessage()));
        }
    }
}
