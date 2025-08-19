package X;

import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.ss.android.ugc.aweme.container.common.fragment.NearbyC2StrategyManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bOV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975920bOV {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        NearbyExtensionUtils.LIZ.getClass();
        return NearbyExtensionUtils.LJIILJJIL(pageType);
    }

    public static boolean LIZIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        NearbyC2StrategyManager nearbyC2StrategyManagerLIZ = NearbyC2StrategyManager.LJII.LIZ(pageType, true);
        if (nearbyC2StrategyManagerLIZ != null) {
            return nearbyC2StrategyManagerLIZ.LIZ();
        }
        return false;
    }

    public static int LIZJ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        NearbyC2StrategyManager nearbyC2StrategyManagerLIZ = NearbyC2StrategyManager.LJII.LIZ(pageType, true);
        if (nearbyC2StrategyManagerLIZ != null) {
            return nearbyC2StrategyManagerLIZ.LIZJ();
        }
        return 0;
    }
}
