package cn.ever.cloud.android.services.task.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TaskGroup {
    public final long id;
    public final String key;
    public final int kind;
    public final TaskParam params;
    public final List<Long> taskItems;

    private final List<Long> component4() {
        return this.taskItems;
    }

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.id), this.key, Integer.valueOf(this.kind), this.taskItems, this.params};
    }

    public final TaskGroup copy(long j, String key, int i, List<Long> taskItems, TaskParam params) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(taskItems, "taskItems");
        Intrinsics.checkNotNullParameter(params, "params");
        return new TaskGroup(j, key, i, taskItems, params);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TaskGroup) {
            return CheckNpe.checkEqual(((TaskGroup) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TaskGroup:%s,%s,%s,%s,%s", getObjects());
    }

    public final long getId() {
        return this.id;
    }

    public final String getKey() {
        return this.key;
    }

    public final int getKind() {
        return this.kind;
    }

    public final TaskParam getParams() {
        return this.params;
    }

    public final ArrayList<Long> getTaskItems() {
        return new ArrayList<>(this.taskItems);
    }

    public final void attachTask(long j) {
        if (!this.taskItems.contains(Long.valueOf(j))) {
            this.taskItems.add(Long.valueOf(j));
        }
    }

    public TaskGroup(long j, String key, int i, List<Long> taskItems, TaskParam params) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(taskItems, "taskItems");
        Intrinsics.checkNotNullParameter(params, "params");
        this.id = j;
        this.key = key;
        this.kind = i;
        this.taskItems = taskItems;
        this.params = params;
    }
}
