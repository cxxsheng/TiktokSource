package X;

import android.ss.com.vboost.CapabilityScheduler;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1HmF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2371841HmF {
    public static final C2371901HmL LIZ = new C2371871HmI<InterfaceC2371851HmG>() { // from class: X.1HmL
        @Override // X.C2371871HmI
        public final InterfaceC2371851HmG LIZIZ() {
            if (CapabilityScheduler.getInitialConfigProvider() != null && CapabilityScheduler.getInitialConfigProvider().getApplogListener() != null) {
                return C2371961HmR.LIZ.LJIIIIZZ;
            }
            return null;
        }
    };

    public static void LIZ(JSONObject jSONObject) {
        C2371901HmL c2371901HmL = LIZ;
        if (c2371901HmL.LIZ() != null) {
            try {
                jSONObject.put("sdkVersion", "2.2.22.mt-alpha.1-lchj-mt");
            } catch (JSONException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            try {
                jSONObject.put("second_appid", "4159");
                jSONObject.put("second_appname", "vboost_oversea");
            } catch (JSONException e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onInternalEventV3 ");
            sb.append("vboost_event_launch");
            sb.append(": ");
            sb.append(jSONObject);
            StringBuilderCache.release(sb);
            C2371831HmE.LIZ("ApplogUtils");
            c2371901HmL.LIZ().LIZ(jSONObject);
        }
    }
}
