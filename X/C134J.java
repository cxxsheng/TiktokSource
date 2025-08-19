package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Map;

/* renamed from: X.134J, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C134J {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC1013140cMX LIZIZ() {
        InterfaceC1279060jHR interfaceC1279060jHRLIZ = AnonymousClass1373.LIZ();
        if (interfaceC1279060jHRLIZ != null) {
            return ((C987680bhT) interfaceC1279060jHRLIZ).LIZ;
        }
        return null;
    }

    public static C134N LIZ() {
        SmartOutputData smartOutputDataLJII;
        float fFloatValue;
        long jLongValue;
        Long l;
        Float f;
        SmartService service = SmartServiceManager.Companion.instance().getService("smart_app_exit_predict_v2");
        if (service != null && (smartOutputDataLJII = service.LJII()) != null) {
            C134N c134n = new C134N();
            String label = smartOutputDataLJII.getLabel();
            if (label == null) {
                label = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            c134n.LIZ = label;
            Map<String, Float> map = smartOutputDataLJII.LIZIZ;
            if (map != null && (f = map.get(ProfileManager.VERSION)) != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            c134n.LIZIZ = fFloatValue;
            Map<String, Object> map2 = smartOutputDataLJII.LIZLLL;
            Object obj = null;
            if (map2 != null) {
                obj = map2.get("timestamp");
            }
            if ((obj instanceof Long) && (l = (Long) obj) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            c134n.LIZJ = jLongValue;
            return c134n;
        }
        return new C134N();
    }
}
