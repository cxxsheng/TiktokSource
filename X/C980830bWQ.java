package X;

import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bWQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980830bWQ {
    public static final boolean LIZ() {
        String strRQ;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strRQ = bottomTabAbility.rQ();
        } else {
            strRQ = null;
        }
        return Intrinsics.areEqual(strRQ, "homepage_groupon");
    }

    public static final boolean LIZIZ() {
        String strRQ;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strRQ = bottomTabAbility.rQ();
        } else {
            strRQ = null;
        }
        return Intrinsics.areEqual(strRQ, "homepage_nearby");
    }

    public static final boolean LIZJ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        int i = C980460bVp.LIZ[pageType.ordinal()];
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            return LIZIZ();
        }
        return LIZ();
    }
}
