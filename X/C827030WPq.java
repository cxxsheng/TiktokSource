package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WPq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C827030WPq {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String enterFrom, String action) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(action, "action");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("action_type", action);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("obd_bigcard_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.feedcard.mob.FeedMateObdCardUtils", "com.ss.android.ugc.aweme.mate.feedcard.mob.FeedMateObdCardUtils", "onCardClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
