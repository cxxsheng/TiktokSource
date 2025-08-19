package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f2m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1116210f2m {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String clickPosition) {
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "homepage_follow");
        eventMapBuilder.appendParam("widget_type", "homepage_follow");
        eventMapBuilder.appendParam("guide_type", "guide_popup");
        eventMapBuilder.appendParam("click_position", clickPosition);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("widget_guide_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.following.ui.widget.FollowWidgetMobHelper", "com.ss.android.ugc.aweme.following.ui.widget.FollowWidgetMobHelper", "logFollowWidgetGuideClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
