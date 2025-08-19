package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.common.IESAppLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vw4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1765530vw4 {
    public static void onEvent(String str, JSONObject jSONObject, String str2, boolean z) {
        if (str2.equals("business") && !z) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("ApiName", str);
                jSONObject2.put("ApiParam", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                jSONObject2.put("ApiResult", jSONObject2.opt(MiPushCommandMessage.KEY_RESULT_CODE));
                IESAppLogger.sharedInstance().appLogOnEvent("vesdk_api", jSONObject2, "business", z);
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttve.mon.AppLogCompat", "oe", "org/json/JSONException", ProfileManager.VERSION);
                C1765120vvP.LIZIZ(C1765530vw4.class, "JSON error", e);
                return;
            }
        }
        IESAppLogger.sharedInstance().appLogOnEvent(str, jSONObject, str2, z);
    }
}
