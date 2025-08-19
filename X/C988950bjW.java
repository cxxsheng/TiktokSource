package X;

import com.ss.android.ugc.aweme.bizmodule.diamond.monitor.DopDiamondTraceHelper;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bjW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988950bjW {
    public static final DopDiamondTraceHelper LIZ(AbstractC992620bpR config) {
        NearbyPageType nearbyPageType;
        Intrinsics.checkNotNullParameter(config, "config");
        String str = config.LIZ;
        int iHashCode = str.hashCode();
        if (iHashCode != 969715354) {
            if (iHashCode != 1655054676) {
                if (iHashCode == 1970947626 && str.equals("diamond_tab")) {
                    nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
                } else {
                    return null;
                }
            } else if (str.equals("diamond")) {
                nearbyPageType = NearbyPageType.TAB_NEARBY;
            } else {
                return null;
            }
        } else if (str.equals("diamond_page")) {
            nearbyPageType = NearbyPageType.PAGE_GROUP_BUY;
        } else {
            return null;
        }
        C972830bJW<DopDiamondTraceHelper> c972830bJW = DopDiamondTraceHelper.LJIIIIZZ;
        return C989080bjj.LIZ(nearbyPageType);
    }
}
