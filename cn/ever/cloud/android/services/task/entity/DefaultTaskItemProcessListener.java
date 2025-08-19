package cn.ever.cloud.android.services.task.entity;

import androidx.core.view.MotionEventCompat;
import cn.ever.cloud.android.coroutine.SdkScope;
import cn.ever.cloud.android.services.task.TaskRepository;
import cn.ever.cloud.android.services.task.entity.Command;
import cn.ever.cloud.utils.LogHelper;
import cn.ever.cloud.utils.error.EpError;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.Channel;

/* loaded from: classes6.dex */
public final class DefaultTaskItemProcessListener implements TaskItemProcessListener {
    public boolean closed;
    public final Channel<Command> commandChannel;
    public final TaskRepository repo;
    public final SdkScope scope;
    public final Function1<TaskItem, Unit> updateProgressAndSendGroupProgress;

    @DebugMetadata(c = "cn.ever.cloud.android.services.task.entity.DefaultTaskItemProcessListener$onCancelled$1", f = "DefaultTaskItemProcessListener.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.services.task.entity.DefaultTaskItemProcessListener$onCancelled$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ EventBag $bag;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EventBag eventBag, Continuation continuation) {
            super(2, continuation);
            this.$bag = eventBag;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return DefaultTaskItemProcessListener.this.new AnonymousClass1(this.$bag, completion);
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
                Channel<Command> channel = DefaultTaskItemProcessListener.this.commandChannel;
                Command.TaskItemCancelledCommand taskItemCancelledCommand = new Command.TaskItemCancelledCommand(CollectionsKt__CollectionsJVMKt.listOf(this.$bag));
                this.label = 1;
                if (channel.send(taskItemCancelledCommand, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.task.entity.DefaultTaskItemProcessListener$onCompleted$1", f = "DefaultTaskItemProcessListener.kt", i = {}, l = {32}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.services.task.entity.DefaultTaskItemProcessListener$onCompleted$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2427111 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ EventBag $bag;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2427111(EventBag eventBag, Continuation continuation) {
            super(2, continuation);
            this.$bag = eventBag;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return DefaultTaskItemProcessListener.this.new C2427111(this.$bag, completion);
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
                Channel<Command> channel = DefaultTaskItemProcessListener.this.commandChannel;
                Command.TaskItemCompleteCommand taskItemCompleteCommand = new Command.TaskItemCompleteCommand(CollectionsKt__CollectionsJVMKt.listOf(this.$bag));
                this.label = 1;
                if (channel.send(taskItemCompleteCommand, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.task.entity.DefaultTaskItemProcessListener$onError$1", f = "DefaultTaskItemProcessListener.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.services.task.entity.DefaultTaskItemProcessListener$onError$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2427121 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ EventBag $bag;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2427121(EventBag eventBag, Continuation continuation) {
            super(2, continuation);
            this.$bag = eventBag;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return DefaultTaskItemProcessListener.this.new C2427121(this.$bag, completion);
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
                Channel<Command> channel = DefaultTaskItemProcessListener.this.commandChannel;
                Command.TaskItemFailCommand taskItemFailCommand = new Command.TaskItemFailCommand(CollectionsKt__CollectionsJVMKt.listOf(this.$bag));
                this.label = 1;
                if (channel.send(taskItemFailCommand, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // cn.ever.cloud.android.services.task.entity.TaskItemProcessListener
    public void onCancelled(EventBag bag) {
        Intrinsics.checkNotNullParameter(bag, "bag");
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCancelled, bag=");
        sb.append(bag);
        logHelper.i("TaskService", StringBuilderCache.release(sb));
        TaskState state = bag.getState();
        TaskState taskState = TaskState.Deleted;
        if (state != taskState) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("state of event bag inconsistent, required: ");
            sb2.append(taskState);
            sb2.append(", found: ");
            sb2.append(bag.getState());
            logHelper.e("TaskService", StringBuilderCache.release(sb2));
        }
        this.closed = true;
        SdkScope sdkScope = this.scope;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(bag, null);
        CoroutineContext coroutineContext = sdkScope.coroutineContext;
        sdkScope.launch(coroutineContext.plus(SupervisorKt.SupervisorJob(JobKt.getJob(coroutineContext))), anonymousClass1);
    }

    @Override // cn.ever.cloud.android.services.task.entity.TaskItemProcessListener
    public void onCompleted(EventBag bag) {
        Intrinsics.checkNotNullParameter(bag, "bag");
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onComplete, bag=");
        sb.append(bag);
        logHelper.i("TaskService", StringBuilderCache.release(sb));
        TaskState state = bag.getState();
        TaskState taskState = TaskState.Succeeded;
        if (state != taskState) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("state of event bag inconsistent, required: ");
            sb2.append(taskState);
            sb2.append(", found: ");
            sb2.append(bag.getState());
            logHelper.e("TaskService", StringBuilderCache.release(sb2));
        }
        this.closed = true;
        SdkScope sdkScope = this.scope;
        C2427111 c2427111 = new C2427111(bag, null);
        CoroutineContext coroutineContext = sdkScope.coroutineContext;
        sdkScope.launch(coroutineContext.plus(SupervisorKt.SupervisorJob(JobKt.getJob(coroutineContext))), c2427111);
    }

    @Override // cn.ever.cloud.android.services.task.entity.TaskItemProcessListener
    public void onError(EventBag bag, EpError error) {
        Intrinsics.checkNotNullParameter(bag, "bag");
        Intrinsics.checkNotNullParameter(error, "error");
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError, bag=");
        sb.append(bag);
        sb.append(", error=");
        sb.append(error);
        logHelper.e("TaskService", StringBuilderCache.release(sb));
        TaskState state = bag.getState();
        TaskState taskState = TaskState.Failed;
        if (state != taskState) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("state of event bag inconsistent, required: ");
            sb2.append(taskState);
            sb2.append(", found: ");
            sb2.append(bag.getState());
            logHelper.e("TaskService", StringBuilderCache.release(sb2));
        }
        this.closed = true;
        SdkScope sdkScope = this.scope;
        C2427121 c2427121 = new C2427121(bag, null);
        CoroutineContext coroutineContext = sdkScope.coroutineContext;
        sdkScope.launch(coroutineContext.plus(SupervisorKt.SupervisorJob(JobKt.getJob(coroutineContext))), c2427121);
    }

    @Override // cn.ever.cloud.android.services.task.entity.TaskItemProcessListener
    public void onProgress(EventBag bag, ItemProgress itemProgress) {
        TaskParam params;
        Intrinsics.checkNotNullParameter(bag, "bag");
        Intrinsics.checkNotNullParameter(itemProgress, "itemProgress");
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onProgress, bag=");
        sb.append(bag);
        sb.append(". progress: ");
        sb.append(itemProgress);
        logHelper.d("TaskService", StringBuilderCache.release(sb));
        TaskState state = bag.getState();
        TaskState taskState = TaskState.Running;
        if (state != taskState) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("state of event bag inconsistent, required: ");
            sb2.append(taskState);
            sb2.append(", found: ");
            sb2.append(bag.getState());
            logHelper.e("TaskService", StringBuilderCache.release(sb2));
        }
        TaskItem taskItem = this.repo.get(bag.getItemId());
        if (taskItem != null && (params = taskItem.getParams()) != null) {
            params.getInner().put(ItemProgress.class, itemProgress);
        }
        if (this.closed) {
            logHelper.d("TaskService", "listener closed, skip notify.");
        } else if (taskItem != null) {
            this.updateProgressAndSendGroupProgress.invoke(taskItem);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultTaskItemProcessListener(SdkScope scope, Channel<Command> commandChannel, TaskRepository repo, Function1<? super TaskItem, Unit> updateProgressAndSendGroupProgress) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(commandChannel, "commandChannel");
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(updateProgressAndSendGroupProgress, "updateProgressAndSendGroupProgress");
        this.scope = scope;
        this.commandChannel = commandChannel;
        this.repo = repo;
        this.updateProgressAndSendGroupProgress = updateProgressAndSendGroupProgress;
    }
}
