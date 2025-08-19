package cn.ever.cloud.android.services.task.entity;

import cn.ever.cloud.utils.error.EpError;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TaskItem {
    public static final Companion Companion = new Companion();
    public final Resource cost;
    public final List<Long> dependencies;
    public final EpError error;
    public final Long groupId;
    public final String groupKey;
    public final long id;
    public final String itemKey;
    public final int kind;
    public final TaskParam params;
    public final ProviderKey providerKey;
    public final PauseReason reason;
    public final TaskState state;

    public static final class Companion {
    }

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.id), Integer.valueOf(this.kind), this.itemKey, this.providerKey, this.groupId, this.groupKey, this.params, this.cost, this.state, this.reason, this.error, this.dependencies};
    }

    public final TaskItem copy(long j, int i, String itemKey, ProviderKey providerKey, Long l, String str, TaskParam params, Resource cost, TaskState state, PauseReason pauseReason, EpError epError, List<Long> dependencies) {
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        Intrinsics.checkNotNullParameter(providerKey, "providerKey");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(cost, "cost");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(dependencies, "dependencies");
        return new TaskItem(j, i, itemKey, providerKey, l, str, params, cost, state, pauseReason, epError, dependencies);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TaskItem) {
            return CheckNpe.checkEqual(((TaskItem) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TaskItem:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final Resource getCost() {
        return this.cost;
    }

    public final List<Long> getDependencies() {
        return this.dependencies;
    }

    public final EpError getError() {
        return this.error;
    }

    public final Long getGroupId() {
        return this.groupId;
    }

    public final String getGroupKey() {
        return this.groupKey;
    }

    public final long getId() {
        return this.id;
    }

    public final String getItemKey() {
        return this.itemKey;
    }

    public final int getKind() {
        return this.kind;
    }

    public final TaskParam getParams() {
        return this.params;
    }

    public final ProviderKey getProviderKey() {
        return this.providerKey;
    }

    public final PauseReason getReason() {
        return this.reason;
    }

    public final TaskState getState() {
        return this.state;
    }

    public final boolean ableToResume(PauseReason pauseReason) {
        PauseReason pauseReason2;
        if (!this.state.ableToResume()) {
            return false;
        }
        if (pauseReason == null || (pauseReason2 = this.reason) == null) {
            return true;
        }
        return pauseReason2.isAbleToResumeBy(pauseReason);
    }

    public TaskItem(long j, int i, String itemKey, ProviderKey providerKey, Long l, String str, TaskParam params, Resource cost, TaskState state, PauseReason pauseReason, EpError epError, List<Long> dependencies) {
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        Intrinsics.checkNotNullParameter(providerKey, "providerKey");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(cost, "cost");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(dependencies, "dependencies");
        this.id = j;
        this.kind = i;
        this.itemKey = itemKey;
        this.providerKey = providerKey;
        this.groupId = l;
        this.groupKey = str;
        this.params = params;
        this.cost = cost;
        this.state = state;
        this.reason = pauseReason;
        this.error = epError;
        this.dependencies = dependencies;
    }
}
