package cn.ever.cloud.android.services.task.entity;

import androidx.core.view.MotionEventCompat;
import cn.ever.cloud.android.coroutine.SdkScope;
import cn.ever.cloud.android.services.task.entity.TaskGroupEvent;
import cn.ever.cloud.android.services.task.entity.TaskItemEvent;
import cn.ever.cloud.utils.KotlinExtKt;
import cn.ever.cloud.utils.LogHelper;
import cn.ever.cloud.utils.Result;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes6.dex */
public abstract class TaskEventProcessor<GroupEvent extends TaskGroupEvent, ItemEvent extends TaskItemEvent> {
    public final SharedFlow<GroupEvent> droppableGroupEvent;
    public final MutableSharedFlow<GroupEvent> droppableGroupEventFlow;
    public final SharedFlow<GroupEvent> groupEvent;
    public final MutableSharedFlow<GroupEvent> groupEventFlow;
    public final SharedFlow<ItemEvent> itemEvent;
    public final MutableSharedFlow<ItemEvent> itemEventFlow;
    public final SdkScope scope;

    public abstract Result<ItemEvent> createItemEventFrom(EventBag eventBag);

    public abstract Result<ItemEvent> createItemEventFrom(TaskItem taskItem);

    public abstract TaskGroupEventAggregator<GroupEvent> groupEventAggregator();

    public final SharedFlow<GroupEvent> getDroppableGroupEvent() {
        return this.droppableGroupEvent;
    }

    public final SharedFlow<GroupEvent> getGroupEvent() {
        return this.groupEvent;
    }

    public final SharedFlow<ItemEvent> getItemEvent() {
        return this.itemEvent;
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.task.entity.TaskEventProcessor$sendTaskItemEvent$5", f = "TaskEventProcessor.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.services.task.entity.TaskEventProcessor$sendTaskItemEvent$5, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ TaskItemEvent $itemEvent;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(TaskItemEvent taskItemEvent, Continuation continuation) {
            super(2, continuation);
            this.$itemEvent = taskItemEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return new AnonymousClass5(this.$itemEvent, completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow<ItemEvent> mutableSharedFlow = TaskEventProcessor.this.itemEventFlow;
                TaskItemEvent taskItemEvent = this.$itemEvent;
                this.label = 1;
                if (mutableSharedFlow.emit(taskItemEvent, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    private final void sendTaskItemEvent(ItemEvent itemevent) {
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send item event ");
        sb.append(itemevent);
        logHelper.i("TaskEventProcessor", StringBuilderCache.release(sb));
        SdkScope sdkScope = this.scope;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(itemevent, null);
        CoroutineContext coroutineContext = sdkScope.coroutineContext;
        sdkScope.launch(coroutineContext.plus(SupervisorKt.SupervisorJob(JobKt.getJob(coroutineContext))), anonymousClass5);
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.task.entity.TaskEventProcessor$sendTaskGroupEvent$1", f = "TaskEventProcessor.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_7, MotionEventCompat.AXIS_GENERIC_10}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.services.task.entity.TaskEventProcessor$sendTaskGroupEvent$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $dropIfOverflow;
        public final /* synthetic */ TaskGroupEvent $groupEvent;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, TaskGroupEvent taskGroupEvent, Continuation continuation) {
            super(2, continuation);
            this.$dropIfOverflow = z;
            this.$groupEvent = taskGroupEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return new AnonymousClass1(this.$dropIfOverflow, this.$groupEvent, completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                if (this.$dropIfOverflow) {
                    MutableSharedFlow<GroupEvent> mutableSharedFlow = TaskEventProcessor.this.droppableGroupEventFlow;
                    TaskGroupEvent taskGroupEvent = this.$groupEvent;
                    this.label = 1;
                    if (mutableSharedFlow.emit(taskGroupEvent, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    LogHelper logHelper = LogHelper.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("send group event event ");
                    sb.append(this.$groupEvent);
                    logHelper.i("TaskEventProcessor", StringBuilderCache.release(sb));
                    MutableSharedFlow<GroupEvent> mutableSharedFlow2 = TaskEventProcessor.this.groupEventFlow;
                    TaskGroupEvent taskGroupEvent2 = this.$groupEvent;
                    this.label = 2;
                    if (mutableSharedFlow2.emit(taskGroupEvent2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void sendTaskItemEvent(EventBag eventBag) {
        Intrinsics.checkNotNullParameter(eventBag, "eventBag");
        Result<ItemEvent> resultCreateItemEventFrom = createItemEventFrom(eventBag);
        if (resultCreateItemEventFrom.isSuccess()) {
            sendTaskItemEvent((TaskEventProcessor<GroupEvent, ItemEvent>) resultCreateItemEventFrom.getValue());
        }
        Throwable thExceptionOrNull = resultCreateItemEventFrom.exceptionOrNull();
        if (thExceptionOrNull != null) {
            LogHelper.INSTANCE.e("TaskEventProcessor", KotlinExtKt.getOrDefault(thExceptionOrNull.getMessage()));
        }
    }

    public final void sendTaskItemEvent(TaskItem taskItem) {
        Intrinsics.checkNotNullParameter(taskItem, "taskItem");
        Result<ItemEvent> resultCreateItemEventFrom = createItemEventFrom(taskItem);
        if (resultCreateItemEventFrom.isSuccess()) {
            sendTaskItemEvent((TaskEventProcessor<GroupEvent, ItemEvent>) resultCreateItemEventFrom.getValue());
        }
        Throwable thExceptionOrNull = resultCreateItemEventFrom.exceptionOrNull();
        if (thExceptionOrNull != null) {
            LogHelper.INSTANCE.e("TaskEventProcessor", KotlinExtKt.getOrDefault(thExceptionOrNull.getMessage()));
        }
    }

    public final void sendTaskGroupEvent(GroupEvent groupEvent, boolean z) {
        Intrinsics.checkNotNullParameter(groupEvent, "groupEvent");
        SdkScope sdkScope = this.scope;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(z, groupEvent, null);
        CoroutineContext coroutineContext = sdkScope.coroutineContext;
        sdkScope.launch(coroutineContext.plus(SupervisorKt.SupervisorJob(JobKt.getJob(coroutineContext))), anonymousClass1);
    }

    public TaskEventProcessor(SdkScope scope, MutableSharedFlow<GroupEvent> groupEventFlow, MutableSharedFlow<GroupEvent> droppableGroupEventFlow, MutableSharedFlow<ItemEvent> itemEventFlow) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(groupEventFlow, "groupEventFlow");
        Intrinsics.checkNotNullParameter(droppableGroupEventFlow, "droppableGroupEventFlow");
        Intrinsics.checkNotNullParameter(itemEventFlow, "itemEventFlow");
        this.scope = scope;
        this.groupEventFlow = groupEventFlow;
        this.droppableGroupEventFlow = droppableGroupEventFlow;
        this.itemEventFlow = itemEventFlow;
        this.groupEvent = FlowKt.asSharedFlow(groupEventFlow);
        this.droppableGroupEvent = FlowKt.asSharedFlow(droppableGroupEventFlow);
        this.itemEvent = FlowKt.asSharedFlow(itemEventFlow);
    }
}
