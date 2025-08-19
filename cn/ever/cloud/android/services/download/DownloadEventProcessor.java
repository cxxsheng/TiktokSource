package cn.ever.cloud.android.services.download;

import cn.ever.cloud.android.coroutine.SdkScope;
import cn.ever.cloud.android.services.task.entity.EventBag;
import cn.ever.cloud.android.services.task.entity.TaskEventProcessor;
import cn.ever.cloud.android.services.task.entity.TaskGroupEventAggregator;
import cn.ever.cloud.android.services.task.entity.TaskItem;
import cn.ever.cloud.android.services.task.entity.TaskState;
import cn.ever.cloud.utils.Result;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes6.dex */
public final class DownloadEventProcessor extends TaskEventProcessor<DownloadGroupEvent, DownloadItemEvent> {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // cn.ever.cloud.android.services.task.entity.TaskEventProcessor
    public TaskGroupEventAggregator<DownloadGroupEvent> groupEventAggregator() {
        return new DownloadEventAggregator();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadEventProcessor(SdkScope scope) {
        super(scope, SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null), SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null), SharedFlowKt.MutableSharedFlow(0, 20, BufferOverflow.DROP_OLDEST));
        Intrinsics.checkNotNullParameter(scope, "scope");
    }

    @Override // cn.ever.cloud.android.services.task.entity.TaskEventProcessor
    public Result<DownloadItemEvent> createItemEventFrom(EventBag eventBag) {
        Intrinsics.checkNotNullParameter(eventBag, "eventBag");
        if (eventBag instanceof DownloadEventBag) {
            return Result.Companion.success(new DownloadItemEvent((DownloadEventBag) eventBag));
        }
        Result.Companion companion = Result.Companion;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send task item event but bag is not a DownloadEventBag, found ");
        sb.append(eventBag);
        return companion.failure(new IllegalStateException(StringBuilderCache.release(sb)));
    }

    @Override // cn.ever.cloud.android.services.task.entity.TaskEventProcessor
    public Result<DownloadItemEvent> createItemEventFrom(TaskItem taskItem) {
        Object obj;
        DownloadCompleteExtra downloadCompleteExtra;
        Intrinsics.checkNotNullParameter(taskItem, "taskItem");
        String path = null;
        if (taskItem.getState() == TaskState.Succeeded && (obj = taskItem.getParams().getInner().get(DownloadCompleteExtra.class)) != null && (downloadCompleteExtra = (DownloadCompleteExtra) obj) != null) {
            path = downloadCompleteExtra.getPath();
        }
        return createItemEventFrom(new DownloadEventBag(taskItem.getId(), taskItem.getItemKey(), taskItem.getGroupId(), taskItem.getGroupKey(), taskItem.getKind(), taskItem.getProviderKey(), taskItem.getState(), taskItem.getError(), path));
    }
}
