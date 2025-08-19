package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.0pOJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513960pOJ {
    @JvmStatic
    public static void LIZ(String str, String str2, String str3, JSONObject jSONObject) {
        try {
            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
            if (iAppLogDepend != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("tag", "ad_web_sec");
                jSONObject2.putOpt("is_ad_event", ProfileManager.VERSION);
                jSONObject2.putOpt("log_extra", str2);
                jSONObject2.putOpt("value", Long.valueOf(Long.parseLong(str3)));
                jSONObject2.putOpt("category", "umeng");
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                jSONObject.putOpt("sdk_name", "security_ad");
                jSONObject.putOpt("sdk_version", "0.3.11");
                jSONObject2.putOpt("ad_extra_data", jSONObject);
                iAppLogDepend.onEventV3Json(str, jSONObject2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ad.sec.api.ut.AdLpSecEventSender$Companion", "senade", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
