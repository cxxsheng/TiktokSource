package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0WQH, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WQH {
    public static void LIZ(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("oaid");
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("id", null);
                if (!TextUtils.isEmpty(strOptString)) {
                    jSONObject.put("oaid", strOptString);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.app1.uti.SensitiveUtils", "transferHeader", "java/lang/Exception", ProfileManager.VERSION);
            C21668519kO.LJIJJ().LJIILL("transferHeader failed", e, new Object[0]);
        }
    }
}
