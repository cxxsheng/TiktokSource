package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.DualStrategyConfig;

@ABKey("nearby_dual_thread_stategy_decode_cache_opt")
/* renamed from: X.0Uon, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C787940Uon {
    public static final C787940Uon LIZ = new C787940Uon();

    @Group(isDefault = true)
    public static final DualStrategyConfig LIZIZ = new DualStrategyConfig(0, null, null);

    public static DualStrategyConfig LIZ() {
        return (DualStrategyConfig) ABManager.getInstance().getValueSafely(true, "nearby_dual_thread_stategy_decode_cache_opt", 31744, DualStrategyConfig.class, LIZIZ);
    }

    public static Boolean LIZIZ() {
        DualStrategyConfig dualStrategyConfigLIZ;
        Integer optStrategy;
        Integer optStrategy2;
        DualStrategyConfig dualStrategyConfigLIZ2 = LIZ();
        boolean z = true;
        if ((dualStrategyConfigLIZ2 == null || (optStrategy2 = dualStrategyConfigLIZ2.getOptStrategy()) == null || optStrategy2.intValue() != 2) && ((dualStrategyConfigLIZ = LIZ()) == null || (optStrategy = dualStrategyConfigLIZ.getOptStrategy()) == null || optStrategy.intValue() != 3)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static Boolean LIZJ() {
        DualStrategyConfig dualStrategyConfigLIZ;
        Integer optStrategy;
        Integer optStrategy2;
        DualStrategyConfig dualStrategyConfigLIZ2 = LIZ();
        boolean z = true;
        if ((dualStrategyConfigLIZ2 == null || (optStrategy2 = dualStrategyConfigLIZ2.getOptStrategy()) == null || optStrategy2.intValue() != 1) && ((dualStrategyConfigLIZ = LIZ()) == null || (optStrategy = dualStrategyConfigLIZ.getOptStrategy()) == null || optStrategy.intValue() != 3)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
