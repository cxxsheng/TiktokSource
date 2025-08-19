package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: X.01ZY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01ZY {
    public static JSONObject LIZ(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.opt(next));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rou1.sdk.jso11", "copyJSONObject", "java/lang/Throwable", ProfileManager.VERSION);
                throw th;
            }
        }
        return jSONObject2;
    }
}
