package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0W9x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C822940W9x {
    public static final C822940W9x LJ = new C822940W9x(null);
    public final C0WA0 LIZ;
    public final C839780WqD LIZIZ;
    public final C0OCU LIZJ;
    public final C839770WqC LIZLLL;

    public final String toString() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            C0WA0 c0wa0 = this.LIZ;
            if (c0wa0 != null) {
                jSONObject.putOpt("resource_config", c0wa0.LJFF);
            }
            C839780WqD c839780WqD = this.LIZIZ;
            if (c839780WqD != null) {
                jSONObject.putOpt("porn_inspector", c839780WqD.LJFF);
            }
            C0OCU c0ocu = this.LIZJ;
            if (c0ocu != null) {
                jSONObject.putOpt("web_report", c0ocu.LIZJ);
            }
            C839770WqC c839770WqC = this.LIZLLL;
            if (c839770WqC != null) {
                jSONObject.putOpt("android_config", c839770WqC.LJII);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …\n            }.toString()");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.sec.adlp.set1.AdLpSecSettingsHolder", "tstr", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public C822940W9x(String str) {
        JSONObject jSONObject;
        C0WA0 c0wa0;
        C839780WqD c839780WqD;
        C0OCU c0ocu;
        try {
            jSONObject = new JSONObject(str == null ? "" : str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.sec.adlp.set1.AdLpSecSettingsHolder", "<i", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("resource_config");
        if (jSONObjectOptJSONObject != null) {
            c0wa0 = new C0WA0(jSONObjectOptJSONObject);
        } else {
            c0wa0 = null;
        }
        this.LIZ = c0wa0;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("porn_inspector");
        if (jSONObjectOptJSONObject2 != null) {
            c839780WqD = new C839780WqD(jSONObjectOptJSONObject2);
        } else {
            c839780WqD = null;
        }
        this.LIZIZ = c839780WqD;
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("web_report");
        if (jSONObjectOptJSONObject3 != null) {
            c0ocu = new C0OCU(jSONObjectOptJSONObject3);
        } else {
            c0ocu = null;
        }
        this.LIZJ = c0ocu;
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("android_config");
        this.LIZLLL = jSONObjectOptJSONObject4 != null ? new C839770WqC(jSONObjectOptJSONObject4) : null;
    }
}
