package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.gamecp.host_api.cloudgame.IFeatureService;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zkj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912820Zkj implements IFeatureService {
    public final com.bytedance.android.live.feature.api.IFeatureService LIZ;

    public C912820Zkj() {
        com.bytedance.android.live.feature.api.IFeatureService iFeatureServiceLIZ;
        ILive iLiveLLLFF;
        InterfaceC902890ZNk featureOuterService;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (iLiveLLLFF = iLiveOuterServiceLLLLLLIL.LLLFF()) != null && (featureOuterService = iLiveLLLFF.getFeatureOuterService()) != null) {
            iFeatureServiceLIZ = ((C902900ZNl) featureOuterService).LIZ();
        } else {
            iFeatureServiceLIZ = null;
        }
        this.LIZ = iFeatureServiceLIZ;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IFeatureService
    public final void removeFeature(String featureName) {
        InterfaceC912590ZkM featureManager;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        com.bytedance.android.live.feature.api.IFeatureService iFeatureService = this.LIZ;
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.removeFeature(featureName);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IFeatureService
    public final Object oi(Object obj, String factorName) {
        Object value;
        Intrinsics.checkNotNullParameter(factorName, "factorName");
        LiveData liveDataPi = pi(obj, factorName, false);
        if (liveDataPi != null && (value = liveDataPi.getValue()) != null) {
            return value;
        }
        return obj;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IFeatureService
    public final LiveData pi(Object obj, String factorName, boolean z) {
        C908450Zdg c908450Zdg;
        Intrinsics.checkNotNullParameter(factorName, "factorName");
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        LiveData factor$default = null;
        if (iStrategyService != null) {
            factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, factorName, obj, false, false, 12, null);
        }
        if (z && (factor$default instanceof C908450Zdg) && (c908450Zdg = (C908450Zdg) factor$default) != null) {
            c908450Zdg.b = true;
        }
        return factor$default;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IFeatureService
    public final void qi(String featureName, Object obj, IFeatureService.FeatureType type) {
        InterfaceC912590ZkM featureManager;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(type, "type");
        com.bytedance.android.live.feature.api.IFeatureService iFeatureService = this.LIZ;
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            int value = type.getValue();
            FeatureType featureType = FeatureType.MONITOR;
            if (value != featureType.getValue()) {
                featureType = FeatureType.DYNAMIC_MONITOR;
                if (value != featureType.getValue()) {
                    featureType = FeatureType.DYNAMIC;
                    if (value != featureType.getValue()) {
                        featureType = FeatureType.STATIC;
                        featureType.getValue();
                    }
                }
            }
            featureManager.LJIILL(featureName, obj, featureType);
        }
    }
}
