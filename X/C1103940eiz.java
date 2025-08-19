package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eiz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103940eiz {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(ITask iTask) {
        ITask.State stateLJFF;
        ITask.State stateLJFF2;
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(ITask.State.RUNNING, ITask.State.START, ITask.State.INIT);
        ITask.State stateLJFF3 = null;
        if (iTask != null) {
            stateLJFF = iTask.LJFF();
        } else {
            stateLJFF = null;
        }
        if (CollectionsKt___CollectionsKt.contains(arrayListArrayListOf, stateLJFF)) {
            return "ongoing";
        }
        ArrayList arrayListArrayListOf2 = CollectionsKt__CollectionsKt.arrayListOf(ITask.State.PAUSE, ITask.State.STOP, ITask.State.ERROR);
        if (iTask != null) {
            stateLJFF2 = iTask.LJFF();
        } else {
            stateLJFF2 = null;
        }
        if (CollectionsKt___CollectionsKt.contains(arrayListArrayListOf2, stateLJFF2)) {
            return "stopped";
        }
        ArrayList arrayListArrayListOf3 = CollectionsKt__CollectionsKt.arrayListOf(ITask.State.FINISH, ITask.State.SUBMITTING, ITask.State.SUBMITTED);
        if (iTask != null) {
            stateLJFF3 = iTask.LJFF();
        }
        if (CollectionsKt___CollectionsKt.contains(arrayListArrayListOf3, stateLJFF3)) {
            return "finished";
        }
        return "";
    }

    public static void LIZIZ(String activityName, String taskId, String status, String position, String feedbackType, String bodyStatus) {
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(feedbackType, "feedbackType");
        Intrinsics.checkNotNullParameter(bodyStatus, "bodyStatus");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("activity_name", activityName);
        eventMapBuilder.appendParam("task_id", taskId);
        eventMapBuilder.appendParam("status", status);
        eventMapBuilder.appendParam("position", position);
        eventMapBuilder.appendParam("feedback_type", feedbackType);
        eventMapBuilder.appendParam("body_status", bodyStatus);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("activity_task_timer_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.task.commontask.videotask.utils.CountDownTimerMobHelper", "com.ss.android.ugc.aweme.task.commontask.videotask.utils.CountDownTimerMobHelper", "mobClickCountDownTimer", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(int i, int i2, String activityName, String taskId, String status, String bodyStatus) {
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(bodyStatus, "bodyStatus");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("activity_name", activityName);
        eventMapBuilder.appendParam("task_id", taskId);
        eventMapBuilder.appendParam("status", status);
        eventMapBuilder.appendParam("if_clickable", i);
        eventMapBuilder.appendParam("upload_type", i2);
        eventMapBuilder.appendParam("body_status", bodyStatus);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("activity_task_timer_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.task.commontask.videotask.utils.CountDownTimerMobHelper", "com.ss.android.ugc.aweme.task.commontask.videotask.utils.CountDownTimerMobHelper", "mobCountDownTimerShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "0");
    }
}
