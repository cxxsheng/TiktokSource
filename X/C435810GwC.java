package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0GwC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435810GwC {
    public static long LIZ(JSONObject jSONObject, String str) {
        try {
            return Long.valueOf(jSONObject.optString(str)).longValue();
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.TeaUtils", "optlon", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return 0L;
        }
    }
}
