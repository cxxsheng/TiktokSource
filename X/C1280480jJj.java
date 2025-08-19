package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jJj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280480jJj {
    public static void LIZ(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.ut.JsonUtils", "safpuobj", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(JSONObject jSONObject, String str, String str2) {
        try {
            jSONObject.put(str, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.ut.JsonUtils", "safpustr2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
