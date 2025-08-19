package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l7i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349910l7i {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("musician_id", userId);
        eventMapBuilderNewBuilder.appendParam("enter_from", "musician_personal_homepage");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("musician_activity_show_more", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.adapter.performance.MusicPerformanceTeaLogger", "com.ss.android.ugc.aweme.music.adapter.performance.MusicPerformanceTeaLogger", "logPerformanceEntryShowMoreAppear", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @JvmStatic
    public static final void LIZIZ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("musician_id", userId);
        eventMapBuilderNewBuilder.appendParam("enter_from", "musician_personal_homepage");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("musician_activity_click_more", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.adapter.performance.MusicPerformanceTeaLogger", "com.ss.android.ugc.aweme.music.adapter.performance.MusicPerformanceTeaLogger", "logPerformanceEntryShowMoreClick", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static void LIZJ(String userId, String enterFrom, String performanceId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(performanceId, "performanceId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("musician_id", userId);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("activity_id", performanceId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("musician_activity_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.adapter.performance.MusicPerformanceTeaLogger", "com.ss.android.ugc.aweme.music.adapter.performance.MusicPerformanceTeaLogger", "logPerformanceItemClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(String userId, String enterFrom, String performanceId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(performanceId, "performanceId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("musician_id", userId);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("activity_id", performanceId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("musician_activity_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.adapter.performance.MusicPerformanceTeaLogger", "com.ss.android.ugc.aweme.music.adapter.performance.MusicPerformanceTeaLogger", "logPerformanceItemShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
