package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.084l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21000084l {
    public static JSONObject LIZ(int i, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status_code", i);
            jSONObject.put("message", str);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.ocr6", "gsimjsonret4", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }
}
