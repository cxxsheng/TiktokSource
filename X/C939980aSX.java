package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aSX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939980aSX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String taskName, String taskId, Map commonParams) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        for (Map.Entry entry : commonParams.entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
        }
        eventMapBuilderNewBuilder.appendParam("task_name", taskName);
        eventMapBuilderNewBuilder.appendParam("task_id", taskId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lvideo_timer_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.videotask.common.TrackUtils", "com.ss.android.ugc.aweme.lvideo.videotask.common.TrackUtils", "logVideoTaskFinish", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(String taskName, String taskId, Map commonParams) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        for (Map.Entry entry : commonParams.entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
        }
        eventMapBuilderNewBuilder.appendParam("task_name", taskName);
        eventMapBuilderNewBuilder.appendParam("task_id", taskId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lvideo_timer_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.videotask.common.TrackUtils", "com.ss.android.ugc.aweme.lvideo.videotask.common.TrackUtils", "logVideoTaskTimerShow", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
