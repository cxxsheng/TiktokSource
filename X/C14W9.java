package X;

import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14W9, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14W9 {
    public static final /* synthetic */ int LIZJ = 0;
    public final Map<String, ? extends BcmParams> LIZ;
    public final Map<String, ? extends BcmParams> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14W9)) {
            return false;
        }
        C14W9 c14w9 = (C14W9) obj;
        return Intrinsics.areEqual(this.LIZ, c14w9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14w9.LIZIZ);
    }

    public final int hashCode() {
        Map<String, ? extends BcmParams> map = this.LIZ;
        int iHashCode = (map != null ? map.hashCode() : 0) * 31;
        Map<String, ? extends BcmParams> map2 = this.LIZIZ;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                Map<String, ? extends BcmParams> map = this.LIZ;
                if (map != null) {
                    for (Map.Entry<String, ? extends BcmParams> entry : map.entrySet()) {
                        jSONObject2.put(entry.getKey(), entry.getValue().toJSONObject());
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bc.im.mo.ContentParams", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
            }
            jSONObject.put("page", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            try {
                Map<String, ? extends BcmParams> map2 = this.LIZIZ;
                if (map2 != null) {
                    for (Map.Entry<String, ? extends BcmParams> entry2 : map2.entrySet()) {
                        jSONObject3.put(entry2.getKey(), entry2.getValue().toJSONObject());
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.bc.im.mo.ContentParams", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
            }
            jSONObject.put("unit", jSONObject3);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.a.bc.im.mo.ContentParams", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().safeApply {… })\n\n        }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public C14W9(Map<String, ? extends BcmParams> map, Map<String, ? extends BcmParams> map2) {
        this.LIZ = map;
        this.LIZIZ = map2;
    }
}
