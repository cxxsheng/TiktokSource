package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0f2D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115860f2D {
    public static final String LIZ(String str) {
        boolean z;
        if (str != null) {
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                try {
                    String strOptString = new JSONObject(str).optString("trace_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    return strOptString;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.dow68", "gtra1id", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return "";
    }
}
