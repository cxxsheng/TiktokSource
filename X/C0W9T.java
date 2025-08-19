package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0W9T, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W9T {
    public static final C0W9T LIZIZ = new C0W9T(null);
    public final C0W9V LIZ;

    public final String toString() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            C0W9V c0w9v = this.LIZ;
            if (c0w9v != null) {
                jSONObject.putOpt("finger_print_config", c0w9v.LIZIZ);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …\n            }.toString()");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.sec.adlp.set1.AdLpSecWebSettingsHolder", "tstr", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public C0W9T(String str) {
        JSONObject jSONObject;
        C0W9V c0w9v;
        try {
            jSONObject = new JSONObject(str == null ? "" : str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.sec.adlp.set1.AdLpSecWebSettingsHolder", "<i", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("finger_print_config");
        if (jSONObjectOptJSONObject != null) {
            c0w9v = new C0W9V(jSONObjectOptJSONObject);
        } else {
            c0w9v = null;
        }
        this.LIZ = c0w9v;
    }
}
