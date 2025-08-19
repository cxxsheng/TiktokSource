package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XOM, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XOM {
    public static int LIZ = 1;
    public static int LIZIZ;
    public static int LIZJ;

    public static void LIZ(int i, long j, String enterMethod, String barTitle, String barId) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(barTitle, "barTitle");
        Intrinsics.checkNotNullParameter(barId, "barId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("bar_title", barTitle);
        eventMapBuilderNewBuilder.appendParam("bar_id", barId);
        eventMapBuilderNewBuilder.appendParam("click_duration", j);
        int i2 = LIZ;
        LIZ = i2 + 1;
        eventMapBuilderNewBuilder.appendParam("click_order", i2);
        eventMapBuilderNewBuilder.appendParam("page_rank", i);
        LIZIZ = 1;
        TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_homepage_navigation_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.sidebar.ProfileSideBarMobHelper", "com.ss.android.ugc.aweme.profile.sidebar.ProfileSideBarMobHelper", "mobSideBarBusinessClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JI)V", "0");
    }
}
