package X;

import com.ss.android.ugc.aweme.base.TerminalMonitor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VMx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800840VMx {
    @JvmStatic
    public static final void LIZ(int i, String path, String verifyWay, String errorMsg, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(verifyWay, "verifyWay");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        int i2 = !z ? 1 : 0;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("verify_scenes", path);
        jSONObject.put("verify_way", verifyWay);
        jSONObject.put("error_code", i);
        jSONObject.put("error_desc", errorMsg);
        TerminalMonitor.monitorStatusRate("monitor_account_2fa", i2, jSONObject);
    }
}
