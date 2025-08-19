package X;

import com.ss.android.ugc.aweme.base.TerminalMonitor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02TN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02TN {
    @JvmStatic
    public static final void LIZ(int i, String errorMsg, boolean z) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        if (z) {
            TerminalMonitor.monitorStatusRate("monitor_video_auth_result", 0, null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", i);
        jSONObject.put("error_desc", errorMsg);
        TerminalMonitor.monitorStatusRate("monitor_video_auth_result", 1, jSONObject);
    }
}
