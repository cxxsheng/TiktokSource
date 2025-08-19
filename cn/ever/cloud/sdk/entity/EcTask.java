package cn.ever.cloud.sdk.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EcTask {
    public final List<String> completePath;
    public final List<String> failedAddTaskList;
    public final List<EcTaskItem> failedList;
    public final EcTaskProgress progress;
    public final int state;
    public final String taskKey;
    public final int taskType;

    private Object[] getObjects() {
        return new Object[]{this.taskKey, Integer.valueOf(this.taskType), Integer.valueOf(this.state), this.progress, this.failedList, this.completePath, this.failedAddTaskList};
    }

    public final EcTask copy(String taskKey, int i, int i2, EcTaskProgress progress, List<EcTaskItem> list, List<String> list2, List<String> list3) {
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        Intrinsics.checkNotNullParameter(progress, "progress");
        return new EcTask(taskKey, i, i2, progress, list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EcTask) {
            return CheckNpe.checkEqual(((EcTask) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EcTask:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final List<String> getCompletePath() {
        return this.completePath;
    }

    public final List<String> getFailedAddTaskList() {
        return this.failedAddTaskList;
    }

    public final List<EcTaskItem> getFailedList() {
        return this.failedList;
    }

    public final EcTaskProgress getProgress() {
        return this.progress;
    }

    public final int getState() {
        return this.state;
    }

    public final String getTaskKey() {
        return this.taskKey;
    }

    public final int getTaskType() {
        return this.taskType;
    }

    public EcTask(String taskKey, int i, int i2, EcTaskProgress progress, List<EcTaskItem> list, List<String> list2, List<String> list3) {
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        Intrinsics.checkNotNullParameter(progress, "progress");
        this.taskKey = taskKey;
        this.taskType = i;
        this.state = i2;
        this.progress = progress;
        this.failedList = list;
        this.completePath = list2;
        this.failedAddTaskList = list3;
    }
}
