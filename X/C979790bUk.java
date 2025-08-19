package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.bizmodule.c2feed.NearbyDualAbManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;

@ABKey("nearby_c2_search_gap")
/* renamed from: X.0bUk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979790bUk {
    public static final C2133108He LIZ;

    static {
        C2133108He c2133108He;
        NearbyDualAbManager nearbyDualAbManagerLIZ = NearbyDualAbManager.LJIIL.LIZ(NearbyPageType.TAB_NEARBY, true);
        if (nearbyDualAbManagerLIZ == null || (c2133108He = (C2133108He) nearbyDualAbManagerLIZ.LJIIJJI.getValue()) == null) {
            c2133108He = (C2133108He) ABManager.getInstance().getValueSafely(true, "nearby_c2_search_gap", 31744, C2133108He.class, null);
        }
        LIZ = c2133108He;
    }
}
