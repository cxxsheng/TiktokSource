package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.bizmodule.c2feed.NearbyDualAbManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;

@ABKey("nearby_c2_cover_update")
/* renamed from: X.0bPJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976420bPJ {
    public static boolean LIZ() {
        Integer numValueOf;
        NearbyDualAbManager nearbyDualAbManagerLIZ = NearbyDualAbManager.LJIIL.LIZ(NearbyPageType.TAB_NEARBY, true);
        if (nearbyDualAbManagerLIZ != null) {
            numValueOf = Integer.valueOf(((Number) nearbyDualAbManagerLIZ.LIZLLL.getValue()).intValue());
        } else {
            numValueOf = null;
        }
        if (C547560LSt.LIZIZ(0, numValueOf) > 0) {
            return true;
        }
        return ABManager.getInstance().getBooleanValue(true, "nearby_c2_cover_update", 31744, true);
    }
}
