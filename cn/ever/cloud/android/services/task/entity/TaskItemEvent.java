package cn.ever.cloud.android.services.task.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class TaskItemEvent {
    public final String groupKey;
    public final long itemId;
    public final String itemKey;
    public final TaskState state;
    public final int taskKind;

    public final String getGroupKey() {
        return this.groupKey;
    }

    public final long getItemId() {
        return this.itemId;
    }

    public final String getItemKey() {
        return this.itemKey;
    }

    public final TaskState getState() {
        return this.state;
    }

    public final int getTaskKind() {
        return this.taskKind;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("itemId=");
        sb.append(this.itemId);
        sb.append(", itemKey='");
        sb.append(this.itemKey);
        sb.append("', groupKey=");
        sb.append(this.groupKey);
        sb.append(", taskKind=");
        sb.append(this.taskKind);
        sb.append(", state=");
        sb.append(this.state);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TaskItemEvent(EventBag eventBag) {
        this(eventBag.getItemId(), eventBag.getItemKey(), eventBag.getGroupKey(), eventBag.getTaskKind(), eventBag.getState());
        Intrinsics.checkNotNullParameter(eventBag, "eventBag");
    }

    public TaskItemEvent(long j, String str, String str2, int i, TaskState taskState) {
        this.itemId = j;
        this.itemKey = str;
        this.groupKey = str2;
        this.taskKind = i;
        this.state = taskState;
    }
}
