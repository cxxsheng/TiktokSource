package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cP9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1014760cP9 {
    public final String LIZ;
    public final Map<String, Long> LIZIZ;
    public final Map<String, Long> LIZJ;
    public final Map<String, String> LIZLLL;

    public final void LIZ() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : ((HashMap) this.LIZLLL).entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (str != null) {
                    jSONObject.put(str, str2);
                }
            }
            for (Map.Entry entry2 : ((HashMap) this.LIZJ).entrySet()) {
                String str3 = (String) entry2.getKey();
                long jLongValue = ((Number) entry2.getValue()).longValue();
                if (jLongValue > 0) {
                    jSONObject.put(str3, String.valueOf(jLongValue));
                }
            }
            C1015280cPz.LIZLLL(this.LIZ, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.biz.com.mon.poi94", "r", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry entry3 : ((HashMap) this.LIZLLL).entrySet()) {
                String str4 = (String) entry3.getKey();
                String str5 = (String) entry3.getValue();
                if (str4 != null) {
                    jSONObject2.put(str4, str5);
                }
            }
            JSONObject jSONObject3 = new JSONObject();
            for (Map.Entry entry4 : ((HashMap) this.LIZJ).entrySet()) {
                String str6 = (String) entry4.getKey();
                long jLongValue2 = ((Number) entry4.getValue()).longValue();
                if (jLongValue2 > 0) {
                    jSONObject3.put(str6, String.valueOf(jLongValue2));
                }
            }
            HostServiceUtilsKt.LJIIIZ().LIZ(this.LIZ, jSONObject2, jSONObject3);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.biz.com.mon.poi94", "rtsla", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public C1014760cP9(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = new HashMap();
        this.LIZJ = new HashMap();
        this.LIZLLL = new HashMap();
        new LinkedHashMap();
    }

    public final void LIZIZ(String str, String str2) {
        ((HashMap) this.LIZLLL).put(str, str2);
    }
}
