package cn.ever.cloud.android.services.task.entity;

import cn.ever.cloud.android.services.task.TaskProvider;
import cn.ever.cloud.utils.LogHelper;
import cn.ever.cloud.utils.Result;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SafeTaskProvider implements TaskProvider {
    public final TaskProvider inner;
    public final TaskEventProcessor<TaskGroupEvent, TaskItemEvent> taskEventProcessor;

    @Override // cn.ever.cloud.android.services.task.TaskProvider
    public TaskEventProcessor<TaskGroupEvent, TaskItemEvent> getTaskEventProcessor() {
        return this.taskEventProcessor;
    }

    @Override // cn.ever.cloud.android.services.task.TaskProvider
    public int taskKind() {
        return this.inner.taskKind();
    }

    @Override // cn.ever.cloud.android.services.task.TaskProvider
    public ProviderKey uniqueKey() {
        return this.inner.uniqueKey();
    }

    @Override // cn.ever.cloud.android.services.task.TaskProvider
    public void onRegistered(ScheduleSignal scheduleSignal) {
        Intrinsics.checkNotNullParameter(scheduleSignal, "scheduleSignal");
        TaskProvider.DefaultImpls.onRegistered(this, scheduleSignal);
    }

    public SafeTaskProvider(TaskProvider inner) {
        Intrinsics.checkNotNullParameter(inner, "inner");
        this.inner = inner;
        this.taskEventProcessor = inner.getTaskEventProcessor();
    }

    @Override // cn.ever.cloud.android.services.task.TaskProvider
    public void onItemStateChanged(TaskState oldState, TaskItem taskItem) {
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(taskItem, "taskItem");
        try {
            Result.Companion companion = Result.Companion;
            this.inner.onItemStateChanged(oldState, taskItem);
            companion.success(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion.failure(th);
        }
    }

    @Override // cn.ever.cloud.android.services.task.TaskProvider
    public boolean cancelItem(TaskItem taskItem, boolean z) {
        Result resultFailure;
        Object value;
        Intrinsics.checkNotNullParameter(taskItem, "taskItem");
        try {
            resultFailure = Result.Companion.success(Boolean.valueOf(this.inner.cancelItem(taskItem, z)));
        } catch (Throwable th) {
            resultFailure = Result.Companion.failure(th);
        }
        Throwable thExceptionOrNull = resultFailure.exceptionOrNull();
        if (thExceptionOrNull == null) {
            value = resultFailure.getValue();
        } else {
            LogHelper.INSTANCE.e("SafeTaskProvider", "provider catch error: " + thExceptionOrNull + ", inner:" + this.inner);
            value = Boolean.FALSE;
        }
        return ((Boolean) value).booleanValue();
    }

    @Override // cn.ever.cloud.android.services.task.TaskProvider
    public List<TaskItem> createTaskItems(TaskBag taskBag, Function0<Long> idGen) {
        Result resultFailure;
        Object objEmptyList;
        Intrinsics.checkNotNullParameter(taskBag, "taskBag");
        Intrinsics.checkNotNullParameter(idGen, "idGen");
        try {
            resultFailure = Result.Companion.success(this.inner.createTaskItems(taskBag, idGen));
        } catch (Throwable th) {
            resultFailure = Result.Companion.failure(th);
        }
        Throwable thExceptionOrNull = resultFailure.exceptionOrNull();
        if (thExceptionOrNull == null) {
            objEmptyList = resultFailure.getValue();
        } else {
            LogHelper.INSTANCE.e("SafeTaskProvider", "provider catch error: " + thExceptionOrNull + ", inner:" + this.inner);
            objEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return (List) objEmptyList;
    }

    @Override // cn.ever.cloud.android.services.task.TaskProvider
    public boolean process(TaskItem taskItem, TaskItemProcessListener listener) {
        Result resultFailure;
        Object value;
        Intrinsics.checkNotNullParameter(taskItem, "taskItem");
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            resultFailure = Result.Companion.success(Boolean.valueOf(this.inner.process(taskItem, listener)));
        } catch (Throwable th) {
            resultFailure = Result.Companion.failure(th);
        }
        Throwable thExceptionOrNull = resultFailure.exceptionOrNull();
        if (thExceptionOrNull == null) {
            value = resultFailure.getValue();
        } else {
            LogHelper.INSTANCE.e("SafeTaskProvider", "provider catch error: " + thExceptionOrNull + ", inner:" + this.inner);
            value = Boolean.FALSE;
        }
        return ((Boolean) value).booleanValue();
    }
}
