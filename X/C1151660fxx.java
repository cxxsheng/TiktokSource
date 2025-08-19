package X;

import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fxx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1151660fxx {
    public static final boolean LIZ() {
        String str = Build.BRAND;
        Intrinsics.checkExpressionValueIsNotNull(str, "Build.BRAND");
        String lowerCase = str.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
        if (Intrinsics.areEqual(lowerCase, "xiaomi")) {
            LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
            if (luckyCatConfigManager.isPedometerSupportXiaomi()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static final void LIZIZ(C1151110fx4 c1151110fx4, int i, boolean z, boolean z2, boolean z3, String str) {
        String str2;
        if (c1151110fx4 == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("detail_status", str);
            jSONObject.put("is_support", z);
            jSONObject.put("is_init", z3);
            jSONObject.put("has_permission", z2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.js.xb.LuckyCatStepXBridgeKt", "sencal1", "org/json/JSONException", ProfileManager.VERSION);
            e.toString();
        }
        if (z) {
            str2 = "success";
        } else {
            str2 = "failed";
        }
        c1151110fx4.LIZ(i, jSONObject, str2);
    }
}
