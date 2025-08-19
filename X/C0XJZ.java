package X;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XJZ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XJZ {
    public static int LIZ;
    public static int LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static Map<String, String> LJ;
    public static long LJFF = -1;

    public static void LIZIZ() {
        String strCurrentShowTab;
        Long lValueOf;
        String enterFrom;
        String enterMethod;
        String strLJJIIJZLJL;
        if (LIZJ > 0) {
            LIZLLL = SystemClock.elapsedRealtime() - LIZJ;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            strCurrentShowTab = "homepage_home";
        }
        eventMapBuilderNewBuilder.appendParam("show_page", strCurrentShowTab);
        eventMapBuilderNewBuilder.appendParam("is_click_btn", LIZ);
        eventMapBuilderNewBuilder.appendParam("is_slide", LIZIZ);
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        InterfaceC829820Wa9 homeSideBarAbility = ezHomePage.getHomeSideBarAbility();
        if (homeSideBarAbility != null) {
            lValueOf = Long.valueOf(homeSideBarAbility.LJJLI());
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("duration", lValueOf);
        InterfaceC829820Wa9 homeSideBarAbility2 = ezHomePage.getHomeSideBarAbility();
        String str = "";
        if (homeSideBarAbility2 == null || (enterFrom = homeSideBarAbility2.getEnterFrom()) == null) {
            enterFrom = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        InterfaceC829820Wa9 homeSideBarAbility3 = ezHomePage.getHomeSideBarAbility();
        if (homeSideBarAbility3 == null || (enterMethod = homeSideBarAbility3.getEnterMethod()) == null) {
            enterMethod = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        InterfaceC829820Wa9 homeSideBarAbility4 = ezHomePage.getHomeSideBarAbility();
        if (homeSideBarAbility4 != null && (strLJJIIJZLJL = homeSideBarAbility4.LJJIIJZLJL()) != null) {
            str = strLJJIIJZLJL;
        }
        eventMapBuilderNewBuilder.appendParam("entrance_status", str);
        eventMapBuilderNewBuilder.appendParam("panel_duration", LIZLLL);
        eventMapBuilderNewBuilder.appendParam("last_dot_time", LJFF);
        LJFF = -1L;
        if (IMsgReachSideBarEntranceService.LIZ.Y()) {
            Map<String, String> map = LJ;
            if (map != null) {
                eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, map);
            }
            LJ = null;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_navigation_exit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mob.SideBarExitMobManager", "com.ss.android.ugc.aweme.mob.SideBarExitMobManager", "mobExitSideBar", "()V", "0");
        LIZLLL = 0L;
        LIZJ = 0L;
    }

    public static boolean LIZ(MotionEvent event, View view) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (view != null && view.getVisibility() == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
            if (event.getRawX() >= r4[0] && event.getRawX() < r4[0] + view.getWidth() && event.getRawY() >= r4[1] && event.getRawY() < r4[1] + view.getHeight()) {
                if (view.isClickable()) {
                    return true;
                }
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        if (LIZ(event, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
