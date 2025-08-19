package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0cdv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023920cdv {
    public static String LIZ(Integer num) {
        int iIntValue;
        if (num == null) {
            iIntValue = 4;
        } else {
            iIntValue = num.intValue();
        }
        int iIntValue2 = Integer.valueOf(iIntValue).intValue();
        if (iIntValue2 != 4) {
            if (iIntValue2 != 5) {
                return null;
            }
            return "prefetch";
        }
        return "slide_up";
    }

    public static String LIZIZ(Integer num) {
        int iIntValue;
        if (num == null) {
            iIntValue = 3;
        } else {
            iIntValue = num.intValue();
        }
        int iIntValue2 = Integer.valueOf(iIntValue).intValue();
        if (iIntValue2 != 1) {
            if (iIntValue2 != 2) {
                if (iIntValue2 != 3) {
                    if (iIntValue2 != 7) {
                        if (iIntValue2 != 8) {
                            return null;
                        }
                        return "slide_right";
                    }
                    return "launch";
                }
                return "slide_down";
            }
            return "click_top_icon";
        }
        return "click_bottom_icon";
    }

    public static void LIZJ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
        eventMapBuilderNewBuilder.appendParam("refresh_method", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("page_refresh", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.newfollow.statistics.FollowPageRefreshStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowPageRefreshStatistics", "sendPageRefreshEvent", "(Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static void LIZLLL(String str, boolean z, boolean z2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
        eventMapBuilderNewBuilder.appendParam("refresh_method", str);
        eventMapBuilderNewBuilder.appendParam("is_success", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("no_more_content", !z2 ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("page_refresh_response", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.newfollow.statistics.FollowPageRefreshStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowPageRefreshStatistics", "sendPageRefreshResponseEvent", "(Ljava/lang/String;ZZ)V", ProfileManager.VERSION);
    }
}
