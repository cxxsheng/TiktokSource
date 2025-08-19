package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotFeedDataMonitor;
import com.ss.android.ugc.aweme.feed.snapshot.SurfaceSnapShotAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jil, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1296000jil {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String sourceId, String dataFrom, String detail, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(dataFrom, "dataFrom");
        Intrinsics.checkNotNullParameter(detail, "detail");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("play_strategy", SurfaceSnapShotAB.LIZ().getPlayStrategy());
        eventMapBuilderNewBuilder.appendParam("source_id", sourceId);
        eventMapBuilderNewBuilder.appendParam("detail", detail);
        eventMapBuilderNewBuilder.appendParam("data_from", dataFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("snapshot_data_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.snapshot.SnapShotMobHelper", "com.ss.android.ugc.aweme.feed.snapshot.SnapShotMobHelper", "mobDataStatus", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(boolean z, String error, long j, int i) {
        if ((i & 2) != 0) {
            error = "";
        }
        if ((i & 4) != 0) {
            j = 0;
        }
        Intrinsics.checkNotNullParameter(error, "error");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("play_strategy", SurfaceSnapShotAB.LIZ().getPlayStrategy());
        eventMapBuilderNewBuilder.appendParam("source_id", SnapShotFeedDataMonitor.LIZ);
        eventMapBuilderNewBuilder.appendParam("error", error);
        eventMapBuilderNewBuilder.appendParam("render_time", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("snapshot_play_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.snapshot.SnapShotMobHelper", "com.ss.android.ugc.aweme.feed.snapshot.SnapShotMobHelper", "mobPlayStatus", "(ZLjava/lang/String;J)V", "0");
    }
}
