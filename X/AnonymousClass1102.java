package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1102, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1102 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String noticeType, boolean z) {
        int i2;
        Intrinsics.checkNotNullParameter(noticeType, "noticeType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
        eventMapBuilderNewBuilder.appendParam("notice_type", noticeType);
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("accuracy_check", i2);
        eventMapBuilderNewBuilder.appendParam("consumption_count", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("concern_red_reminder_accuracy_check", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.util.FollowFeedAccuracyMobHelper", "com.ss.android.ugc.aweme.feed.util.FollowFeedAccuracyMobHelper", "mobReminderAccuracy", "(Ljava/lang/String;ZI)V", "0");
    }
}
