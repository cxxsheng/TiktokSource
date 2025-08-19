package cn.ever.cloud.android.services.upload;

import cn.ever.cloud.android.services.task.entity.ItemProgress;
import cn.ever.cloud.android.services.task.entity.TaskGroupEvent;
import cn.ever.cloud.android.services.task.entity.TaskState;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class UploadGroupEvent extends TaskGroupEvent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadGroupEvent(long j, String groupKey, ItemProgress itemProgress, int i, TaskState state, int i2, int i3, List<String> runningItems, List<FailedItem> failedItems, List<String> pausedItems) {
        super(j, groupKey, itemProgress, i, state, i2, i3, runningItems, failedItems, pausedItems);
        Intrinsics.checkNotNullParameter(groupKey, "groupKey");
        Intrinsics.checkNotNullParameter(itemProgress, "itemProgress");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(runningItems, "runningItems");
        Intrinsics.checkNotNullParameter(failedItems, "failedItems");
        Intrinsics.checkNotNullParameter(pausedItems, "pausedItems");
    }
}
