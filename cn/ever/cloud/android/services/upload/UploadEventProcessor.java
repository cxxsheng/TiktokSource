package cn.ever.cloud.android.services.upload;

import cn.ever.cloud.android.coroutine.SdkScope;
import cn.ever.cloud.android.services.task.entity.EventBag;
import cn.ever.cloud.android.services.task.entity.TaskEventProcessor;
import cn.ever.cloud.android.services.task.entity.TaskGroupEventAggregator;
import cn.ever.cloud.android.services.task.entity.TaskItem;
import cn.ever.cloud.utils.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes6.dex */
public final class UploadEventProcessor extends TaskEventProcessor<UploadGroupEvent, UploadItemEvent> {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // cn.ever.cloud.android.services.task.entity.TaskEventProcessor
    public TaskGroupEventAggregator<UploadGroupEvent> groupEventAggregator() {
        return new UploadGroupEventAggregator();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadEventProcessor(SdkScope scope) {
        super(scope, SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null), SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null), SharedFlowKt.MutableSharedFlow(0, 20, BufferOverflow.DROP_OLDEST));
        Intrinsics.checkNotNullParameter(scope, "scope");
    }

    @Override // cn.ever.cloud.android.services.task.entity.TaskEventProcessor
    public Result<UploadItemEvent> createItemEventFrom(EventBag eventBag) {
        Intrinsics.checkNotNullParameter(eventBag, "eventBag");
        if (eventBag instanceof UploadEventBag) {
            return Result.Companion.success(new UploadItemEvent((UploadEventBag) eventBag));
        }
        return Result.Companion.failure(new IllegalStateException("send task item event but bag is not a UploadEventBag, found "));
    }

    @Override // cn.ever.cloud.android.services.task.entity.TaskEventProcessor
    public Result<UploadItemEvent> createItemEventFrom(TaskItem taskItem) {
        Intrinsics.checkNotNullParameter(taskItem, "taskItem");
        return createItemEventFrom(new UploadEventBag(taskItem.getId(), taskItem.getItemKey(), taskItem.getGroupId(), taskItem.getGroupKey(), taskItem.getKind(), taskItem.getProviderKey(), taskItem.getState(), taskItem.getError()));
    }
}
