package X;

import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Zgr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910420Zgr implements InterfaceC911610Zim, InterfaceC912220Zjl {
    public static final C910420Zgr a = new C910420Zgr();
    public static boolean b;

    @Override // X.InterfaceC912220Zjl
    public final JSONObject onMessage(JSONObject jSONObject) {
        return onMessage("", jSONObject);
    }

    @Override // X.InterfaceC911610Zim
    public final void LIZ(InferResponse inferResponse) {
        boolean z = C911390ZiQ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("result is ");
        sb.append(inferResponse);
        C911390ZiQ.LIZ("LAI-DrawerPredictManager", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC912220Zjl
    public final JSONObject onMessage(String methodName, JSONObject jSONObject) throws JSONException {
        ConcurrentHashMap<String, Object> concurrentHashMapLJI;
        InterfaceC912590ZkM featureManager;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        try {
            if (Intrinsics.areEqual(methodName, "feature_manager")) {
                IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                    concurrentHashMapLJI = featureManager.LJI(true);
                } else {
                    concurrentHashMapLJI = null;
                }
                if (concurrentHashMapLJI != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    for (Map.Entry<String, Object> entry : concurrentHashMapLJI.entrySet()) {
                        jSONObject2.putOpt(entry.getKey(), entry.getValue());
                    }
                    return jSONObject2;
                }
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.dra27.dra45", "ome", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
