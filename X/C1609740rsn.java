package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.DegradeConfig;
import com.bytedance.android.livesdk.config.LiveMatchMessageDegradeConfig;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.android.livesdkapi.performance.IPerformanceStrategyManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rsn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609740rsn {
    public static boolean LIZ(InterfaceC1609780rsr interfaceC1609780rsr) {
        DegradeConfig degradeConfig;
        IPerformanceStrategyManager iPerformanceStrategyManager;
        Integer numValueOf;
        Boolean boolValueOf = null;
        if (C1609240rrz.LIZ.getValue().LIZLLL()) {
            IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
            if (iInteractivityInjectService != null) {
                boolValueOf = Boolean.valueOf(iInteractivityInjectService.isShowWebAnim());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isShowWebAnim: ");
            sb.append(boolValueOf);
            ALogger.i("IAnimComboView", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                return true;
            }
        }
        LiveMatchMessageDegradeConfig value = C1609750rso.LIZ.getValue();
        if (value != null && (degradeConfig = value.getDegradeConfig()) != null) {
            float score = DeviceScoreHelper.getScore(false);
            if (score > 0.0f && score <= degradeConfig.getLowScoreDegradeScore()) {
                return interfaceC1609780rsr.LIZ();
            }
            if (degradeConfig.getDynamicDegradeEnable() && interfaceC1609780rsr.LIZ() && (iPerformanceStrategyManager = (IPerformanceStrategyManager) ServiceManager.getService(IPerformanceStrategyManager.class)) != null && (numValueOf = Integer.valueOf(iPerformanceStrategyManager.getCurrentPerformanceLevel())) != null) {
                if (numValueOf.intValue() == 1 || numValueOf.intValue() == 2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
