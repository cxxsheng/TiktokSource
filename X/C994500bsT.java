package X;

import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleInitConfig;
import com.ss.android.ugc.aweme.container.common.fragment.NearbyC2StrategyManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bsT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994500bsT {
    @JvmStatic
    public static final boolean LIZ() {
        Boolean boolValueOf;
        C972830bJW<NearbyFeedStyleInitConfig> c972830bJW = NearbyFeedStyleInitConfig.LJIIIIZZ;
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        NearbyFeedStyleInitConfig nearbyFeedStyleInitConfigLIZ = c972830bJW.LIZ(nearbyPageType, true);
        if (nearbyFeedStyleInitConfigLIZ == null || !Intrinsics.areEqual(nearbyFeedStyleInitConfigLIZ.LIZIZ(), Boolean.TRUE)) {
            NearbyC2StrategyManager nearbyC2StrategyManagerLIZ = NearbyC2StrategyManager.LJII.LIZ(nearbyPageType, true);
            if (nearbyC2StrategyManagerLIZ != null) {
                boolValueOf = Boolean.valueOf(nearbyC2StrategyManagerLIZ.LIZLLL());
            } else {
                boolValueOf = null;
            }
            if (!C547560LSt.LIZLLL(boolValueOf, false) && !C01VC.LIZJ()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
