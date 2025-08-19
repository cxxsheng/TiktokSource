package cn.ever.cloud.android.services.task;

import cn.ever.cloud.android.services.task.entity.ProviderKey;
import cn.ever.cloud.android.services.task.entity.ScheduleSignal;
import cn.ever.cloud.android.services.task.entity.TaskBag;
import cn.ever.cloud.android.services.task.entity.TaskEventProcessor;
import cn.ever.cloud.android.services.task.entity.TaskGroupEvent;
import cn.ever.cloud.android.services.task.entity.TaskItem;
import cn.ever.cloud.android.services.task.entity.TaskItemEvent;
import cn.ever.cloud.android.services.task.entity.TaskItemProcessListener;
import cn.ever.cloud.android.services.task.entity.TaskState;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public interface TaskProvider {

    public static final class DefaultImpls {
        public static void onRegistered(TaskProvider taskProvider, ScheduleSignal scheduleSignal) {
            Intrinsics.checkNotNullParameter(scheduleSignal, "scheduleSignal");
        }
    }

    boolean cancelItem(TaskItem taskItem, boolean z);

    List<TaskItem> createTaskItems(TaskBag taskBag, Function0<Long> function0);

    TaskEventProcessor<TaskGroupEvent, TaskItemEvent> getTaskEventProcessor();

    void onItemStateChanged(TaskState taskState, TaskItem taskItem);

    void onRegistered(ScheduleSignal scheduleSignal);

    boolean process(TaskItem taskItem, TaskItemProcessListener taskItemProcessListener);

    int taskKind();

    ProviderKey uniqueKey();
}
