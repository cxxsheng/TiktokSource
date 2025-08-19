package cn.ever.cloud.android.services.task.entity;

import cn.ever.cloud.android.services.upload.FailedItem;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class TaskGroupEvent {
    public final List<FailedItem> failedItems;
    public final long groupId;
    public final String groupKey;
    public final int itemDone;
    public final ItemProgress itemProgress;
    public final int itemTotal;
    public final List<String> pausedItems;
    public final List<String> runningItems;
    public final TaskState state;
    public final int taskKind;

    public final List<FailedItem> getFailedItems() {
        return this.failedItems;
    }

    public final long getGroupId() {
        return this.groupId;
    }

    public final String getGroupKey() {
        return this.groupKey;
    }

    public final int getItemDone() {
        return this.itemDone;
    }

    public final ItemProgress getItemProgress() {
        return this.itemProgress;
    }

    public final int getItemTotal() {
        return this.itemTotal;
    }

    public final List<String> getPausedItems() {
        return this.pausedItems;
    }

    public final List<String> getRunningItems() {
        return this.runningItems;
    }

    public final TaskState getState() {
        return this.state;
    }

    public final int getTaskKind() {
        return this.taskKind;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskGroupEvent(groupId=");
        sb.append(this.groupId);
        sb.append(", groupKey='");
        sb.append(this.groupKey);
        sb.append("', itemProgress=");
        sb.append(this.itemProgress);
        sb.append(", taskKind=");
        sb.append(this.taskKind);
        sb.append(", state=");
        sb.append(this.state);
        sb.append(", itemTotal=");
        sb.append(this.itemTotal);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public TaskGroupEvent(long j, String groupKey, ItemProgress itemProgress, int i, TaskState state, int i2, int i3, List<String> runningItems, List<FailedItem> failedItems, List<String> pausedItems) {
        Intrinsics.checkNotNullParameter(groupKey, "groupKey");
        Intrinsics.checkNotNullParameter(itemProgress, "itemProgress");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(runningItems, "runningItems");
        Intrinsics.checkNotNullParameter(failedItems, "failedItems");
        Intrinsics.checkNotNullParameter(pausedItems, "pausedItems");
        this.groupId = j;
        this.groupKey = groupKey;
        this.itemProgress = itemProgress;
        this.taskKind = i;
        this.state = state;
        this.itemTotal = i2;
        this.itemDone = i3;
        this.runningItems = runningItems;
        this.failedItems = failedItems;
        this.pausedItems = pausedItems;
    }
}
