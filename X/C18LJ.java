package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.18LJ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18LJ {
    public static final JSONObject LIZ(C18LK c18lk) {
        JSONObject jSONObject = new JSONObject();
        if (c18lk != null) {
            try {
                jSONObject.put("client_error_code", c18lk.LIZ);
                jSONObject.put("client_error_msg", c18lk.LIZIZ);
                return jSONObject;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.LuckyCatCalendarXBridgeKt", "convertCalendarRemindResult", "java/lang/Throwable", ProfileManager.VERSION);
                th.getMessage();
            }
        }
        return jSONObject;
    }
}
