package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0i4w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1232870i4w {
    public static void LIZ(JSONObject jSONObject, String str, int i) throws JSONException {
        try {
            jSONObject.put(str, i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.mon.bas12", "a", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(JSONObject jSONObject, String str, String str2) throws JSONException {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.mon.bas12", "a", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
