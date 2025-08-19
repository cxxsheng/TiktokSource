package X;

import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Ajg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C275170Ajg {
    public static final Boolean LIZ = C273400Agp.LIZ.getValue();

    @JvmStatic
    public static final void LIZ() {
        C277790Anu.LIZIZ().LIZIZ = new InterfaceC277780Ant() { // from class: X.0Aji
            @Override // X.InterfaceC277780Ant
            public final int getNetQuality() {
                Map<String, String> nQEParams;
                String str;
                InterfaceC912590ZkM featureManager;
                if (C275170Ajg.LIZ.booleanValue()) {
                    IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                    if (iFeatureService == null || (featureManager = iFeatureService.getFeatureManager()) == null) {
                        return -1;
                    }
                    return ((Number) featureManager.getFeature("net_quality", -1)).intValue();
                }
                IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IHostApp.class);
                if (iMiddlewareHostApp == null || (nQEParams = iMiddlewareHostApp.getNQEParams()) == null || (str = nQEParams.get("net_effective_connection_type")) == null) {
                    return -1;
                }
                return Integer.parseInt(str);
            }
        };
        C277790Anu.LIZIZ().LIZJ = new InterfaceC276940AmX() { // from class: X.0Ajf
            @Override // X.InterfaceC276940AmX
            public final int LIZ() {
                InterfaceC912590ZkM featureManager;
                if (C275170Ajg.LIZ.booleanValue()) {
                    IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                    if (iFeatureService == null || (featureManager = iFeatureService.getFeatureManager()) == null) {
                        return -1;
                    }
                    return ((Number) featureManager.getFeature("downstream_throughput_kbps", -1)).intValue();
                }
                return C909560ZfT.LIZ().optInt("downstream_throughput_kbps", -1);
            }
        };
    }
}
