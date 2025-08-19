package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0cP1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1014680cP1 {
    public static final JSONObject LIZ(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.ut.JsonObjectExtKt", "safeJsonObject", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
