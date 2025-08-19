package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01bn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C409601bn {
    public static void LIZ(JSONObject jSONObject, int i) throws JSONException {
        try {
            jSONObject.put("code", i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.uti.jso11", "safpu", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(JSONObject jSONObject, String str, String str2) throws JSONException {
        try {
            jSONObject.put(str, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.uti.jso11", "safpu", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
