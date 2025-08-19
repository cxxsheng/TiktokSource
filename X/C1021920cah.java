package X;

import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon;
import com.ss.android.ugc.aweme.homepage.touch.ClientEnableTabType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021920cah {
    public final boolean LIZ;
    public final ClientEnableTabType LIZIZ;

    public final IHomeTabAbilityCommon LIZ() {
        if (this.LIZ) {
            return EzHomePage.getTopTabAbility();
        }
        return EzHomePage.getBottomTabAbility();
    }

    public C1021920cah(boolean z) {
        ClientEnableTabType clientEnableTabType;
        this.LIZ = z;
        if (z) {
            clientEnableTabType = ClientEnableTabType.TOP_BAR;
        } else {
            clientEnableTabType = ClientEnableTabType.BOTTOM_BAR;
        }
        this.LIZIZ = clientEnableTabType;
    }

    public static void LIZJ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility != null) {
            mPFHomeTabBubbleAbility.Bh1(tabId);
        }
    }

    public static void LIZIZ(C1021920cah c1021920cah, String tabId) {
        c1021920cah.getClass();
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        IHomeTabAbilityCommon iHomeTabAbilityCommonLIZ = c1021920cah.LIZ();
        if (iHomeTabAbilityCommonLIZ != null) {
            iHomeTabAbilityCommonLIZ.hideRedPointOrBadge(tabId, 0, true);
        }
    }

    public static void LIZLLL(String tabId, InterfaceC1352940lCb listener) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility != null) {
            mPFHomeTabBubbleAbility.A3(tabId, listener);
        }
    }
}
