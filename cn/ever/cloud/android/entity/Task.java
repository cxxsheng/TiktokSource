package cn.ever.cloud.android.entity;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class Task {
    public final List<String> completePath;
    public final List<String> failedAddTaskList;
    public final List<TaskItem> failedList;
    public final TaskProgress progress;
    public final int state;
    public final String taskKey;
    public final int taskType;

    public final List<String> getCompletePath() {
        return this.completePath;
    }

    public final List<String> getFailedAddTaskList() {
        return this.failedAddTaskList;
    }

    public final List<TaskItem> getFailedList() {
        return this.failedList;
    }

    public final TaskProgress getProgress() {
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

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Task(taskKey='");
        sb.append(this.taskKey);
        sb.append("',");
        sb.append(" taskType=");
        sb.append(this.taskType);
        sb.append(',');
        sb.append(" state=");
        sb.append(this.state);
        sb.append(',');
        sb.append(" progress=");
        sb.append(this.progress);
        sb.append(',');
        sb.append(" failedList=");
        sb.append(this.failedList);
        sb.append(',');
        sb.append(" completePath=");
        sb.append(this.completePath);
        sb.append(',');
        sb.append(" failedAddTaskList=");
        sb.append(this.failedAddTaskList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public Task(String taskKey, int i, int i2, TaskProgress progress, List<TaskItem> list, List<String> list2, List<String> list3) {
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
