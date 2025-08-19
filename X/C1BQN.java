package X;

import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BQN, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BQN {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(String tabId, String activityId) {
        IHomeBottomTabAbility bottomTabAbility;
        String enterFrom;
        String enterFrom2;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
        if (iMPFPageAbility == null) {
            return "";
        }
        C20199513u2 c20199513u2Zi0 = iMPFPageAbility.zi0(tabId);
        if (c20199513u2Zi0 instanceof C1BTK) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility == null || (enterFrom2 = topTabAbility.getEnterFrom(tabId, false)) == null) {
                return "unknown";
            }
            return enterFrom2;
        }
        if (!(c20199513u2Zi0 instanceof C1BTI) || (bottomTabAbility = EzHomePage.getBottomTabAbility()) == null || (enterFrom = bottomTabAbility.getEnterFrom(tabId, false)) == null) {
            return "unknown";
        }
        return enterFrom;
    }

    public static void LIZIZ(String tabId, String enterFrom, String enterMethod, String activityId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LIZ(tabId, activityId));
        eventMapBuilderNewBuilder.appendParam("previous_page", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_landing_tab", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.mob.ColdLandingMobHelper", "com.ss.android.ugc.aweme.homepage.mob.ColdLandingMobHelper", "reportEnterLandingTab", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(int i, int i2, long j, int i3, String enterFrom, String enterMethod, String tabId, String toTabId, String activityId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(toTabId, "toTabId");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LIZ(tabId, activityId));
        eventMapBuilderNewBuilder.appendParam("previous_page", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("enter_page_name", LIZ(toTabId, ""));
        eventMapBuilderNewBuilder.appendParam("has_background", i);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("is_login_state_changed", i3);
        eventMapBuilderNewBuilder.appendParam("has_enter_page_notice", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.mob.ColdLandingMobHelper", "com.ss.android.ugc.aweme.homepage.mob.ColdLandingMobHelper", "reportExitLandingTab", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIJILjava/lang/String;)V", "0");
    }
}
