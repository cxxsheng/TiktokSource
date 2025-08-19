package cn.ever.cloud.android.services.task.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ScheduleTaskItemAction {
    public final TreeMap<Long, PauseReason> itemIdsToPause;
    public final List<Long> itemIdsToRemove;
    public final List<Long> updatedItemIds;

    public final TreeMap<Long, PauseReason> getItemIdsToPause() {
        return this.itemIdsToPause;
    }

    public final List<Long> getItemIdsToRemove() {
        return this.itemIdsToRemove;
    }

    public final List<Long> getUpdatedItemIds() {
        return this.updatedItemIds;
    }

    public ScheduleTaskItemAction() {
        this(new ArrayList(), new ArrayList(), new TreeMap());
    }

    public ScheduleTaskItemAction(List<Long> updatedItemIds, List<Long> itemIdsToRemove, TreeMap<Long, PauseReason> itemIdsToPause) {
        Intrinsics.checkNotNullParameter(updatedItemIds, "updatedItemIds");
        Intrinsics.checkNotNullParameter(itemIdsToRemove, "itemIdsToRemove");
        Intrinsics.checkNotNullParameter(itemIdsToPause, "itemIdsToPause");
        this.updatedItemIds = updatedItemIds;
        this.itemIdsToRemove = itemIdsToRemove;
        this.itemIdsToPause = itemIdsToPause;
    }
}
