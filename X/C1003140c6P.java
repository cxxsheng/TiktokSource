package X;

import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data.NearbyTabPopupMenuItemType;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data.NearbyTabPopupMenuStyle;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c6P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003140c6P {
    public static C1003050c6G LIZ(NearbyFeedStyle feedStyle, NearbyTabPopupMenuStyle darkStyle) {
        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
        Intrinsics.checkNotNullParameter(darkStyle, "darkStyle");
        C1003050c6G c1003050c6G = new C1003050c6G(0);
        NearbyTabPopupMenuItemType nearbyTabPopupMenuItemType = NearbyTabPopupMenuItemType.FEED_STYLE_BTN;
        Intrinsics.checkNotNullParameter(nearbyTabPopupMenuItemType, "<set-?>");
        c1003050c6G.LIZ = nearbyTabPopupMenuItemType;
        c1003050c6G.LIZJ = feedStyle;
        c1003050c6G.LJ = darkStyle;
        return c1003050c6G;
    }

    public static C1003050c6G LIZIZ(String title, NearbyTabPopupMenuStyle darkStyle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(darkStyle, "darkStyle");
        C1003050c6G c1003050c6G = new C1003050c6G(0);
        NearbyTabPopupMenuItemType nearbyTabPopupMenuItemType = NearbyTabPopupMenuItemType.TITLE;
        Intrinsics.checkNotNullParameter(nearbyTabPopupMenuItemType, "<set-?>");
        c1003050c6G.LIZ = nearbyTabPopupMenuItemType;
        c1003050c6G.LIZIZ = title;
        c1003050c6G.LJ = darkStyle;
        return c1003050c6G;
    }
}
