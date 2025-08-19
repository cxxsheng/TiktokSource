package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0NA8, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NA8 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJFF() {
        if (C0OEE.LIZ() && C593570N9s.LIZ() && !C3187015i.LIZ()) {
            return true;
        }
        return false;
    }

    public static Integer LIZIZ() {
        if (C0OEE.LIZ()) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                return Integer.valueOf(bottomTabAbility.getBadgeStyle("homepage_mall"));
            }
            return null;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            return Integer.valueOf(topTabAbility.getBadgeStyle("homepage_mall"));
        }
        return null;
    }

    public static boolean LJ() {
        String strCurrentSelectTab;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        String strCurrentShowTab = null;
        if (topTabAbility != null) {
            strCurrentSelectTab = topTabAbility.currentSelectTab(false);
        } else {
            strCurrentSelectTab = null;
        }
        if (!Intrinsics.areEqual(strCurrentSelectTab, "homepage_mall")) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            }
            if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_mall")) {
                return false;
            }
        }
        return true;
    }

    public static int LIZ() {
        int tabPosition;
        IHomeBottomTabAbility bottomTabAbility;
        IHomeBottomTabAbility bottomTabAbility2;
        if (Intrinsics.areEqual(C1BTA.LIZIZ.LJIJJLI("homepage_mall"), "homepage_home")) {
            return 1;
        }
        if (C0OEE.LIZ() && (bottomTabAbility2 = EzHomePage.getBottomTabAbility()) != null && bottomTabAbility2.getTabPosition("homepage_mall") == 1) {
            return 2;
        }
        if (C0OEE.LIZ() && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null && bottomTabAbility.getTabCount() - 2 == bottomTabAbility.getTabPosition("homepage_mall")) {
            return 3;
        }
        if (C0OEE.LIZ()) {
            IHomeBottomTabAbility bottomTabAbility3 = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility3 != null) {
                tabPosition = bottomTabAbility3.getTabPosition("homepage_mall");
            } else {
                tabPosition = 0;
            }
            return RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(tabPosition, 0), 99) + 20000;
        }
        return 0;
    }

    public static void LIZJ(Integer num) {
        if (C0OEE.LIZ()) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                bottomTabAbility.hideRedPointOrBadge("homepage_mall", num, false);
                return;
            }
            return;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null) {
            return;
        }
        topTabAbility.hideRedPointOrBadge("homepage_mall", num, false);
    }

    public static void LIZLLL(Map queryMap) {
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        if ((AppContextManager.INSTANCE.isLegou() || C0OEE.LIZ()) && C3187015i.LIZ()) {
            queryMap.put("mall_category_tab_config", C0N81.LIZLLL(null).LIZ);
            queryMap.put("mall_category_tab_animation_showed", C0N81.LIZIZ());
            queryMap.put("mall_category_tab_bubble_showed", C0N81.LIZJ());
            queryMap.put("mall_category_tab_mask_guide", C0N81.LJ());
            queryMap.put("is_category_tab", 1);
        }
    }
}
