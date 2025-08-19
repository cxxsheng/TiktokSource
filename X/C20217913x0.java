package X;

import android.util.SparseArray;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13x0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20217913x0 {
    public static int LIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static String LIZIZ = "";
    public static final SparseArray<Integer> LJ = new SparseArray<>();
    public static boolean LJFF = true;
    public static boolean LJI = true;

    public static String LIZIZ(int i) {
        return i != 1 ? i != 2 ? i != 4 ? i != 5 ? i != 11 ? "" : "timed_launch" : "hot_launch" : "refresh_launch" : "link_launch" : "cold_launch";
    }

    public static int LIZ(int i) {
        Integer num = LJ.get(i, 0);
        Intrinsics.checkNotNullExpressionValue(num, "get(...)");
        return num.intValue();
    }

    public static void LIZJ(String str, String str2, String str3, boolean z, boolean z2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, "feed_no_yellow_dot");
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("yellow_dot_logid", LIZIZ);
        eventMapBuilderNewBuilder.appendParam("feed_logid", str);
        eventMapBuilderNewBuilder.appendParam("yellow_dot_type", str3);
        eventMapBuilderNewBuilder.appendParam("launch_type", LIZIZ(LIZ));
        eventMapBuilderNewBuilder.appendParam("is_error", z ? 1 : 0);
        if (!z2) {
            long j = LIZLLL;
            if (j > 0) {
                eventMapBuilderNewBuilder.appendParam("author_id", j);
            }
            long j2 = LIZJ;
            if (j2 > 0) {
                eventMapBuilderNewBuilder.appendParam("group_id", j2);
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_follow_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.util.FollowFeedLogger", "com.ss.android.ugc.aweme.follow.util.FollowFeedLogger", "logFeedNoYellowDot", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "0");
    }

    public static void LIZLLL(String str, String str2, String str3, boolean z, boolean z2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, "yellow_dot_no_feed");
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("yellow_dot_logid", LIZIZ);
        eventMapBuilderNewBuilder.appendParam("feed_logid", str);
        eventMapBuilderNewBuilder.appendParam("yellow_dot_type", str3);
        eventMapBuilderNewBuilder.appendParam("launch_type", LIZIZ(LIZ));
        eventMapBuilderNewBuilder.appendParam("is_error", z ? 1 : 0);
        if (!z2) {
            long j = LIZLLL;
            if (j > 0) {
                eventMapBuilderNewBuilder.appendParam("author_id", j);
            }
            long j2 = LIZJ;
            if (j2 > 0) {
                eventMapBuilderNewBuilder.appendParam("group_id", j2);
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_follow_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.util.FollowFeedLogger", "com.ss.android.ugc.aweme.follow.util.FollowFeedLogger", "logYellowDotNoFeed", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "0");
    }
}
