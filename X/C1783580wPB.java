package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0wPB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783580wPB {
    public static JSONObject LIZ(Throwable th, JSONObject jSONObject) {
        if (th == null) {
            return jSONObject;
        }
        try {
            jSONObject.put("err", th.getMessage());
            jSONObject.put("err_type", th.getClass().getSimpleName());
            Throwable cause = th.getCause();
            if (cause != null) {
                while (true) {
                    Throwable cause2 = cause.getCause();
                    if (cause2 == null) {
                        jSONObject.put("err_inner", cause.getMessage());
                        jSONObject.put("err_type_inner", cause.getClass().getSimpleName());
                        return jSONObject;
                    }
                    cause = cause2;
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.ad.adtracker.uti.ExceptionUtil", "generateExceptionJson", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return jSONObject;
    }
}
