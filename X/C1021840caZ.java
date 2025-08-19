package X;

import android.view.View;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0caZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021840caZ {
    public static final InterfaceC1021830caY LIZ = C2399271IpO.LIZIZ.LJII();

    public static int LIZ() {
        return LIZ.lj();
    }

    public static View LIZIZ() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            return topTabAbility.getContainerView();
        }
        return null;
    }

    public static boolean LJ() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && topTabAbility.getTabCount() - 1 == topTabAbility.getTabPosition("homepage_follow")) {
            return true;
        }
        return false;
    }

    public static boolean LJI() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || topTabAbility.getTabPosition("homepage_nearby") < 0) {
            return false;
        }
        return true;
    }

    public static boolean LJFF(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        return LIZ.th(componentId);
    }

    public static void LIZJ(NearbyPageType pageType, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, boolean z, int i) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        LIZ.mj(pageType, nearbyGeneralBubbleStruct, z, i);
    }
}
