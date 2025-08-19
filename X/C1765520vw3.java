package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.common.IESAppLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vw3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1765520vw3 {
    public static boolean LIZ;

    public static void onEvent(String str, JSONObject jSONObject, String str2) throws JSONException {
        onEvent(str, jSONObject, str2, true, false);
    }

    public static void LIZ(String str, String str2, boolean z, JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEventReport ");
        sb.append(str);
        sb.append(": ");
        sb.append(jSONObject);
        sb.append(" ,reportToBusiness : ");
        sb.append(z);
        C1765120vvP.LIZ("ApplogUtils", StringBuilderCache.release(sb));
        C1768290w0W.LIZ("ApplogUtils-onEventReport");
        C1765530vw4.onEvent(str, jSONObject, str2, z);
        C1768290w0W.LIZIZ();
    }

    public static void onEvent(String str, JSONObject jSONObject, String str2, boolean z, boolean z2) throws JSONException {
        if (IESAppLogger.sharedInstance().isSampled(str)) {
            new StringBuilder();
            C1765120vvP.LIZ("ApplogUtils", O.C(str, " is sampled"));
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("sdkVersion", "19.6.0.282");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.mon.ApplogUtils", "oe", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (LIZ || z2) {
            LIZ(str, str2, true, jSONObject);
        }
        if (z) {
            LIZ(str, str2, false, jSONObject);
        }
    }
}
