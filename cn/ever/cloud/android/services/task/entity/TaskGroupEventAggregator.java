package cn.ever.cloud.android.services.task.entity;

import cn.ever.cloud.android.services.task.entity.TaskGroupEvent;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public interface TaskGroupEventAggregator<GroupEvent extends TaskGroupEvent> {

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TaskState.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[TaskState.Waiting.ordinal()] = 1;
            iArr[TaskState.Running.ordinal()] = 2;
            iArr[TaskState.Pause.ordinal()] = 3;
            iArr[TaskState.Deleted.ordinal()] = 4;
            iArr[TaskState.Failed.ordinal()] = 5;
            iArr[TaskState.Succeeded.ordinal()] = 6;
        }
    }

    GroupEvent aggregateGroupEvent(TaskGroup taskGroup, List<TaskItem> list);

    ItemProgress aggregateProgress(List<TaskItem> list);

    public static final class DefaultImpls {
        public static <GroupEvent extends TaskGroupEvent> ItemProgress aggregateProgress(TaskGroupEventAggregator<? extends GroupEvent> taskGroupEventAggregator, List<TaskItem> items) {
            ItemProgress itemProgress;
            ItemProgress itemProgress2;
            Intrinsics.checkNotNullParameter(items, "items");
            ItemProgress itemProgress3 = new ItemProgress(0L, 0L);
            for (TaskItem taskItem : items) {
                Object obj = taskItem.getParams().getInner().get(ItemProgress.class);
                if (obj != null && (itemProgress = (ItemProgress) obj) != null) {
                    switch (WhenMappings.$EnumSwitchMapping$0[taskItem.getState().ordinal()]) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                            itemProgress3 = new ItemProgress(itemProgress3.getTotalBytes() + itemProgress.getTotalBytes(), itemProgress3.getDoneBytes() + itemProgress.getDoneBytes());
                            continue;
                        case 5:
                            itemProgress2 = new ItemProgress(itemProgress.getTotalBytes(), 0L);
                            break;
                        case 6:
                            itemProgress2 = new ItemProgress(itemProgress.getTotalBytes(), itemProgress.getTotalBytes());
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    itemProgress = itemProgress2;
                    itemProgress3 = new ItemProgress(itemProgress3.getTotalBytes() + itemProgress.getTotalBytes(), itemProgress3.getDoneBytes() + itemProgress.getDoneBytes());
                    continue;
                }
            }
            return itemProgress3;
        }
    }
}
