package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.ml.impl.power_strategy.SmartPowerStrategyConfig;

@ABKey("smart_power_strategy_service")
/* renamed from: X.131m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199855131m {
    public static final C199855131m LIZ = new C199855131m();
    public static SmartPowerStrategyConfig LIZIZ;
    public static boolean LIZJ;

    public static SmartPowerStrategyConfig LIZ() {
        SmartPowerStrategyConfig smartPowerStrategyConfig;
        if (!LIZJ) {
            SmartPowerStrategyConfig smartPowerStrategyConfig2 = (SmartPowerStrategyConfig) ABManager.getInstance().getValueSafely(true, "smart_power_strategy_service", 31744, SmartPowerStrategyConfig.class, null);
            LIZIZ = smartPowerStrategyConfig2;
            if (smartPowerStrategyConfig2 != null && smartPowerStrategyConfig2.getPowerDownGradeSceneList() != null && (smartPowerStrategyConfig = LIZIZ) != null) {
                smartPowerStrategyConfig.buildTotalFeatureList$client_ai_impl_release();
            }
            LIZJ = true;
        }
        return LIZIZ;
    }
}
