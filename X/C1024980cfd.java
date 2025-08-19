package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0cfd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024980cfd {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static String LIZJ;
    public static String LIZLLL;
    public static Long LJ;
    public static Long LJFF;
    public static Long LJI;

    public static void LIZIZ() {
        if (LIZ) {
            return;
        }
        LIZ = true;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LIZJ);
        eventMapBuilderNewBuilder.appendParam("enter_method", LIZLLL);
        eventMapBuilderNewBuilder.appendParam("enter_to_data_duration", LIZ(LJ, LJFF));
        eventMapBuilderNewBuilder.appendParam("data_to_frame_duration", LIZ(LJFF, LJI));
        eventMapBuilderNewBuilder.appendParam("enter_to_frame_duration", LIZ(LJ, LJI));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_first_feed_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarFirstFeedMobHelper", "com.ss.android.ugc.aweme.feed.statistics.FamiliarFirstFeedMobHelper", "sendMobEvent", "()V", "0");
    }

    public static int LIZ(Long l, Long l2) {
        if (l != null && l2 != null) {
            return (int) (l2.longValue() - l.longValue());
        }
        return -1;
    }
}
