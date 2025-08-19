package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0epc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108050epc {
    public static boolean LIZ;
    public static boolean LIZIZ;

    public static void LIZ(String taskId, String activityId, String timerStatus, String type) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(timerStatus, "timerStatus");
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("pendant_id", taskId);
        eventMapBuilderNewBuilder.appendParam("activity_name", activityId);
        eventMapBuilderNewBuilder.appendParam("timer_status", timerStatus);
        eventMapBuilderNewBuilder.appendParam("type", type);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feedpage_activity_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.pendant_base.dylite_video_task.DyliteVideoTaskAppLog", "com.ss.android.ugc.pendant_base.dylite_video_task.DyliteVideoTaskAppLog", "mobPendantClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
