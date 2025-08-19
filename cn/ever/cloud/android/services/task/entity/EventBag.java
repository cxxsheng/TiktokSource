package cn.ever.cloud.android.services.task.entity;

import cn.ever.cloud.utils.error.EpError;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class EventBag {
    public final EpError error;
    public final Long groupId;
    public final String groupKey;
    public final long itemId;
    public final String itemKey;
    public ItemProgress itemProgress;
    public final ProviderKey providerKey;
    public final TaskState state;
    public final int taskKind;

    public final EpError getError() {
        return this.error;
    }

    public final Long getGroupId() {
        return this.groupId;
    }

    public final String getGroupKey() {
        return this.groupKey;
    }

    public final long getItemId() {
        return this.itemId;
    }

    public final String getItemKey() {
        return this.itemKey;
    }

    public final ItemProgress getItemProgress() {
        return this.itemProgress;
    }

    public final ProviderKey getProviderKey() {
        return this.providerKey;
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

    public final void setItemProgress(ItemProgress itemProgress) {
        this.itemProgress = itemProgress;
    }

    public EventBag(long j, String itemKey, Long l, String str, int i, ProviderKey providerKey, TaskState state, EpError epError) {
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        Intrinsics.checkNotNullParameter(providerKey, "providerKey");
        Intrinsics.checkNotNullParameter(state, "state");
        this.itemId = j;
        this.itemKey = itemKey;
        this.groupId = l;
        this.groupKey = str;
        this.taskKind = i;
        this.providerKey = providerKey;
        this.state = state;
        this.error = epError;
    }
}
