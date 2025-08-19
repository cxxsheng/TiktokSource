package cn.ever.cloud.android.services.task;

import cn.ever.cloud.android.coroutine.SdkScope;
import cn.ever.cloud.android.services.Service;
import cn.ever.cloud.android.services.task.TaskRepository;
import cn.ever.cloud.android.services.task.entity.Command;
import cn.ever.cloud.android.services.task.entity.Context;
import cn.ever.cloud.android.services.task.entity.DefaultTaskItemProcessListener;
import cn.ever.cloud.android.services.task.entity.EventBagWrapper;
import cn.ever.cloud.android.services.task.entity.EventBagWrapperKt;
import cn.ever.cloud.android.services.task.entity.PauseReason;
import cn.ever.cloud.android.services.task.entity.ProviderKey;
import cn.ever.cloud.android.services.task.entity.Resource;
import cn.ever.cloud.android.services.task.entity.ScheduleTaskItemAction;
import cn.ever.cloud.android.services.task.entity.TaskBag;
import cn.ever.cloud.android.services.task.entity.TaskEventProcessor;
import cn.ever.cloud.android.services.task.entity.TaskGroup;
import cn.ever.cloud.android.services.task.entity.TaskGroupEvent;
import cn.ever.cloud.android.services.task.entity.TaskItem;
import cn.ever.cloud.android.services.task.entity.TaskItemEvent;
import cn.ever.cloud.android.services.task.entity.TaskState;
import cn.ever.cloud.utils.LogHelper;
import cn.ever.cloud.utils.error.ClientError;
import cn.ever.cloud.utils.error.ErrorCode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS11S0300100_13;
import kotlin.jvm.internal.ALambdaS236S0300000_13;
import kotlin.jvm.internal.ALambdaS333S0300000_13;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS589S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* loaded from: classes6.dex */
public final class TaskService implements Service {
    public static final Companion Companion = new Companion();
    public final Channel<Command> commandChannel;
    public final IdGen idGen;
    public final List<TaskProvider> providers;
    public final TaskRepository repo;
    public final SdkScope scope;

    public static final class Companion {
    }

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[TaskState.values().length];
            $EnumSwitchMapping$0 = iArr;
            TaskState taskState = TaskState.Succeeded;
            iArr[taskState.ordinal()] = 1;
            TaskState taskState2 = TaskState.Deleted;
            iArr[taskState2.ordinal()] = 2;
            int[] iArr2 = new int[TaskState.values().length];
            $EnumSwitchMapping$1 = iArr2;
            iArr2[taskState.ordinal()] = 1;
            iArr2[taskState2.ordinal()] = 2;
            int[] iArr3 = new int[TaskState.values().length];
            $EnumSwitchMapping$2 = iArr3;
            TaskState taskState3 = TaskState.Waiting;
            iArr3[taskState3.ordinal()] = 1;
            TaskState taskState4 = TaskState.Running;
            iArr3[taskState4.ordinal()] = 2;
            int[] iArr4 = new int[TaskState.values().length];
            $EnumSwitchMapping$3 = iArr4;
            iArr4[taskState4.ordinal()] = 1;
            iArr4[taskState3.ordinal()] = 2;
            iArr4[TaskState.Pause.ordinal()] = 3;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.task.TaskService", f = "TaskService.kt", i = {}, l = {162}, m = "cancelItems", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.services.task.TaskService$cancelItems$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TaskService.this.cancelItems(0, null, null, this);
        }
    }

    @Override // cn.ever.cloud.android.services.Service
    public void setup() {
    }

    @Override // cn.ever.cloud.android.services.Service
    public void tearDown() {
    }

    public static final class IdGen {
        public final AtomicLong counter;

        public final long gen() {
            return this.counter.getAndAdd(1L);
        }

        public IdGen(long j) {
            this.counter = new AtomicLong(j);
        }
    }

    public TaskService(SdkScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
        this.commandChannel = ChannelKt.Channel$default(UserPublishActiveness.INVALID_VALUE, null, null, 6, null);
        this.repo = new TaskRepository();
        this.idGen = new IdGen(0L);
        this.providers = new ArrayList();
    }

    private final TaskBag getAllForKind(int i) {
        List<TaskItem> all = this.repo.getAll();
        ArrayList arrayList = new ArrayList();
        for (Object obj : all) {
            if (((TaskItem) obj).getKind() == i) {
                arrayList.add(obj);
            }
        }
        return new TaskBag(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void startCommandLoop(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = context;
        SdkScope sdkScope = this.scope;
        C2427101 c2427101 = new C2427101(objectRef, null);
        CoroutineContext coroutineContext = sdkScope.coroutineContext;
        sdkScope.launch(coroutineContext.plus(SupervisorKt.SupervisorJob(JobKt.getJob(coroutineContext))), c2427101);
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.task.TaskService$startCommandLoop$1", f = "TaskService.kt", i = {}, l = {210}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.services.task.TaskService$startCommandLoop$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2427101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef $curContext;
        public Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2427101(Ref.ObjectRef objectRef, Continuation continuation) {
            super(2, continuation);
            this.$curContext = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return TaskService.this.new C2427101(this.$curContext, completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0273 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0274  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
        /* JADX WARN: Type inference failed for: r5v71, types: [T, cn.ever.cloud.android.services.task.entity.Context] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x0271 -> B:6:0x0016). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instructions count: 639
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.task.TaskService.C2427101.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final TaskGroup getLatestAliveTaskGroupId(int i, String groupKey) {
        Intrinsics.checkNotNullParameter(groupKey, "groupKey");
        return this.repo.getLatestAliveGroup(i, groupKey);
    }

    private final TaskGroup getLatestTaskGroup(int i, String str) {
        List<TaskGroup> latestGroups = this.repo.getLatestGroups(i, str);
        if (latestGroups != null) {
            return (TaskGroup) CollectionsKt___CollectionsKt.lastOrNull((List) latestGroups);
        }
        return null;
    }

    public final TaskProvider get(List<? extends TaskProvider> list, ProviderKey providerKey) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((TaskProvider) next).uniqueKey(), providerKey)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (TaskProvider) next;
    }

    public final Object register(TaskProvider taskProvider, Continuation<? super Unit> continuation) {
        Object objSend = this.commandChannel.send(new Command.RegisterProviderCommand(taskProvider), continuation);
        if (objSend == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objSend;
        }
        return Unit.INSTANCE;
    }

    private final List<TaskItem> getTaskGroupItems(int i, String str) {
        ArrayList<Long> taskItems;
        TaskGroup latestAliveTaskGroupId = getLatestAliveTaskGroupId(i, str);
        if ((latestAliveTaskGroupId != null || (latestAliveTaskGroupId = getLatestTaskGroup(i, str)) != null) && (taskItems = latestAliveTaskGroupId.getTaskItems()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<Long> it = taskItems.iterator();
            while (it.hasNext()) {
                TaskItem taskItem = this.repo.get(it.next().longValue());
                if (taskItem != null) {
                    arrayList.add(taskItem);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final boolean triggerTaskGroupEvent(int i, String groupKey) {
        TaskProvider taskProvider;
        Intrinsics.checkNotNullParameter(groupKey, "groupKey");
        TaskGroup latestAliveTaskGroupId = getLatestAliveTaskGroupId(i, groupKey);
        if (latestAliveTaskGroupId == null) {
            latestAliveTaskGroupId = getLatestTaskGroup(i, groupKey);
        }
        if (latestAliveTaskGroupId == null) {
            return false;
        }
        Iterator<Long> it = latestAliveTaskGroupId.getTaskItems().iterator();
        while (it.hasNext()) {
            Long itemId = it.next();
            TaskRepository taskRepository = this.repo;
            Intrinsics.checkNotNullExpressionValue(itemId, "itemId");
            TaskItem taskItem = taskRepository.get(itemId.longValue());
            if (taskItem != null) {
                ProviderKey providerKey = taskItem.getProviderKey();
                if (providerKey == null || (taskProvider = get(this.providers, providerKey)) == null) {
                    return false;
                }
                updateProgressAndSendGroupProgress(latestAliveTaskGroupId.getId(), taskProvider, false);
                return true;
            }
        }
        return false;
    }

    private final TaskItem getTaskItem(int i, String str, String str2) {
        Object next;
        Iterator<T> it = getTaskGroupItems(i, str).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((TaskItem) next).getItemKey(), str2)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (TaskItem) next;
    }

    public final Object cancelByGroupKey(int i, String str, Continuation<? super Unit> continuation) {
        TaskGroup latestAliveTaskGroupId = getLatestAliveTaskGroupId(i, str);
        if (latestAliveTaskGroupId != null) {
            Object objSend = this.commandChannel.send(new Command.TaskItemRemoveCommand(latestAliveTaskGroupId.getTaskItems()), continuation);
            if (objSend == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objSend;
            }
            return Unit.INSTANCE;
        }
        throw new ClientError(ErrorCode.CLIENT_UPLOAD_GROUP_NOT_EXISTS);
    }

    public final Object pauseByGroupKey(int i, String str, Continuation<? super Unit> continuation) {
        TaskGroup latestAliveTaskGroupId = getLatestAliveTaskGroupId(i, str);
        if (latestAliveTaskGroupId != null) {
            Object objSend = this.commandChannel.send(new Command.TaskItemPauseCommand(latestAliveTaskGroupId.getTaskItems(), PauseReason.Manual), continuation);
            if (objSend == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objSend;
            }
            return Unit.INSTANCE;
        }
        throw new ClientError(ErrorCode.CLIENT_UPLOAD_GROUP_NOT_EXISTS);
    }

    public final Object resumeByGroupKey(int i, String str, Continuation<? super Unit> continuation) {
        TaskGroup latestAliveTaskGroupId = getLatestAliveTaskGroupId(i, str);
        if (latestAliveTaskGroupId != null) {
            Object objSend = this.commandChannel.send(new Command.TaskItemPauseCommand(latestAliveTaskGroupId.getTaskItems(), PauseReason.Manual), continuation);
            if (objSend == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objSend;
            }
            return Unit.INSTANCE;
        }
        throw new ClientError(ErrorCode.CLIENT_UPLOAD_GROUP_NOT_EXISTS);
    }

    public final Object retryByGroupKey(int i, String str, Continuation<? super Unit> continuation) {
        TaskGroup latestAliveTaskGroupId = getLatestAliveTaskGroupId(i, str);
        if (latestAliveTaskGroupId != null) {
            Object objSend = this.commandChannel.send(new Command.TaskItemRetryCommand(latestAliveTaskGroupId.getTaskItems()), continuation);
            if (objSend == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objSend;
            }
            return Unit.INSTANCE;
        }
        throw new ClientError(ErrorCode.CLIENT_UPLOAD_GROUP_NOT_EXISTS);
    }

    public final void triggerTaskItemEvent(int i, String groupKey, String taskKey) {
        ProviderKey providerKey;
        TaskProvider taskProvider;
        TaskEventProcessor<TaskGroupEvent, TaskItemEvent> taskEventProcessor;
        Intrinsics.checkNotNullParameter(groupKey, "groupKey");
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        TaskItem taskItem = getTaskItem(i, groupKey, taskKey);
        if (taskItem != null && (providerKey = taskItem.getProviderKey()) != null && (taskProvider = get(this.providers, providerKey)) != null && (taskEventProcessor = taskProvider.getTaskEventProcessor()) != null) {
            taskEventProcessor.sendTaskItemEvent(taskItem);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object pauseKind(int r5, java.lang.Integer r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r4 = this;
            cn.ever.cloud.android.services.task.entity.TaskBag r1 = r4.getAllForKind(r5)
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r3.<init>(r0)
            java.util.Iterator r2 = r1.iterator()
        L13:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2b
            java.lang.Object r0 = r2.next()
            cn.ever.cloud.android.services.task.entity.TaskItem r0 = (cn.ever.cloud.android.services.task.entity.TaskItem) r0
            long r0 = r0.getId()
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            r3.add(r0)
            goto L13
        L2b:
            if (r6 == 0) goto L4b
            int r1 = r6.intValue()
            cn.ever.cloud.android.services.task.entity.PauseReason$Companion r0 = cn.ever.cloud.android.services.task.entity.PauseReason.Companion
            cn.ever.cloud.android.services.task.entity.PauseReason r2 = r0.from(r1)
            if (r2 == 0) goto L4b
        L39:
            kotlinx.coroutines.channels.Channel<cn.ever.cloud.android.services.task.entity.Command> r1 = r4.commandChannel
            cn.ever.cloud.android.services.task.entity.Command$TaskItemPauseCommand r0 = new cn.ever.cloud.android.services.task.entity.Command$TaskItemPauseCommand
            r0.<init>(r3, r2)
            java.lang.Object r1 = r1.send(r0, r7)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L4e
            return r1
        L4b:
            cn.ever.cloud.android.services.task.entity.PauseReason r2 = cn.ever.cloud.android.services.task.entity.PauseReason.Unknown
            goto L39
        L4e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.task.TaskService.pauseKind(int, java.lang.Integer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object resumeKind(int r5, java.lang.Integer r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r4 = this;
            cn.ever.cloud.android.services.task.entity.TaskBag r1 = r4.getAllForKind(r5)
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r3.<init>(r0)
            java.util.Iterator r2 = r1.iterator()
        L13:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2b
            java.lang.Object r0 = r2.next()
            cn.ever.cloud.android.services.task.entity.TaskItem r0 = (cn.ever.cloud.android.services.task.entity.TaskItem) r0
            long r0 = r0.getId()
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            r3.add(r0)
            goto L13
        L2b:
            if (r6 == 0) goto L4b
            int r1 = r6.intValue()
            cn.ever.cloud.android.services.task.entity.PauseReason$Companion r0 = cn.ever.cloud.android.services.task.entity.PauseReason.Companion
            cn.ever.cloud.android.services.task.entity.PauseReason r2 = r0.from(r1)
            if (r2 == 0) goto L4b
        L39:
            kotlinx.coroutines.channels.Channel<cn.ever.cloud.android.services.task.entity.Command> r1 = r4.commandChannel
            cn.ever.cloud.android.services.task.entity.Command$TaskItemResumeCommand r0 = new cn.ever.cloud.android.services.task.entity.Command$TaskItemResumeCommand
            r0.<init>(r3, r2)
            java.lang.Object r1 = r1.send(r0, r7)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L4e
            return r1
        L4b:
            cn.ever.cloud.android.services.task.entity.PauseReason r2 = cn.ever.cloud.android.services.task.entity.PauseReason.Unknown
            goto L39
        L4e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.task.TaskService.resumeKind(int, java.lang.Integer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void updateProgressAndSendGroupProgress(long j, TaskProvider taskProvider, boolean z) {
        TaskRepository.GroupItemsPair itemsForGroup = this.repo.getItemsForGroup(j);
        if (itemsForGroup != null) {
            TaskGroup group = itemsForGroup.getGroup();
            List<TaskItem> items = itemsForGroup.getItems();
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                if (((TaskItem) obj).getState() != TaskState.Deleted) {
                    arrayList.add(obj);
                }
            }
            TaskEventProcessor<TaskGroupEvent, TaskItemEvent> taskEventProcessor = taskProvider.getTaskEventProcessor();
            taskEventProcessor.sendTaskGroupEvent(taskEventProcessor.groupEventAggregator().aggregateGroupEvent(group, arrayList), z);
        }
    }

    public final List<Pair<Long, ProviderKey>> schedule(List<? extends TaskProvider> list, Context context, ScheduleTaskItemAction scheduleTaskItemAction) {
        Resource resource = context.getResource();
        TaskBag taskBag = new TaskBag(this.repo.getAll());
        for (TaskProvider taskProvider : list) {
            List<TaskItem> listCreateTaskItems = taskProvider.createTaskItems(taskBag.taskBagForKind(taskProvider.taskKind()), new ALambdaS844S0100000_13(this, 4));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listCreateTaskItems) {
                TaskItem taskItem = (TaskItem) obj;
                if (taskItem.getState() == TaskState.Running) {
                    LogHelper logHelper = LogHelper.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("A new task item ");
                    sb.append(taskItem);
                    sb.append(" from provider must have a non-running state. Check provider.");
                    logHelper.e("TaskService", StringBuilderCache.release(sb));
                }
                if (this.repo.insertIfAbsent(taskItem)) {
                    arrayList.add(obj);
                }
            }
            LogHelper logHelper2 = LogHelper.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("create taskItems: ");
            sb2.append(arrayList.size());
            logHelper2.i("TaskService", StringBuilderCache.release(sb2));
            taskBag.merge(new TaskBag(arrayList));
        }
        List<TaskItem> running = taskBag.getRunning();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(running, 10));
        Iterator<T> it = running.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((TaskItem) it.next()).getId()));
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        List<TaskItem> running2 = taskBag.getRunning();
        Resource resourceZero = Resource.Companion.zero();
        Iterator<T> it2 = running2.iterator();
        while (it2.hasNext()) {
            resourceZero.add(((TaskItem) it2.next()).getCost());
        }
        Resource resourceSubtract = resource.subtract(resourceZero);
        LogHelper logHelper3 = LogHelper.INSTANCE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("fr resource t");
        sb3.append(resource);
        sb3.append(" l");
        sb3.append(resourceSubtract);
        sb3.append(" task_item r");
        sb3.append(taskBag.getRunning().size());
        sb3.append(" w");
        sb3.append(taskBag.getWaiting().size());
        sb3.append(" f");
        sb3.append(taskBag.getFailed().size());
        sb3.append(" p");
        sb3.append(taskBag.getPaused().size());
        sb3.append(" c");
        sb3.append(taskBag.getCompleted().size());
        logHelper3.i("TaskService", StringBuilderCache.release(sb3));
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        Iterator<TaskItem> it3 = taskBag.iterator();
        while (it3.hasNext()) {
            TaskItem next = it3.next();
            if (scheduleTaskItemAction.getItemIdsToRemove().contains(Long.valueOf(next.getId()))) {
                arrayList6.add(next);
            } else if (next.getState().ableToSchedule()) {
                if (get(list, next.getProviderKey()) == null) {
                    arrayList6.add(next);
                } else {
                    PauseReason pauseReason = scheduleTaskItemAction.getItemIdsToPause().get(Long.valueOf(next.getId()));
                    if (pauseReason != null) {
                        arrayList5.add(new Pair(next, pauseReason));
                    } else {
                        int i = WhenMappings.$EnumSwitchMapping$2[next.getState().ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                LogHelper.INSTANCE.e("TaskService", "else state branch, should not reach here.");
                            }
                        } else {
                            if (!next.getDependencies().isEmpty()) {
                                List<Long> dependencies = next.getDependencies();
                                if (!(dependencies instanceof Collection) || !dependencies.isEmpty()) {
                                    Iterator<T> it4 = dependencies.iterator();
                                    while (it4.hasNext()) {
                                        if (mutableList.contains(Long.valueOf(((Number) it4.next()).longValue()))) {
                                            break;
                                        }
                                    }
                                }
                            }
                            if (resourceSubtract.gte(next.getCost())) {
                                mutableList.add(Long.valueOf(next.getId()));
                                arrayList3.add(next);
                                resourceSubtract = resourceSubtract.subtract(next.getCost());
                            }
                        }
                    }
                }
            }
        }
        LogHelper logHelper4 = LogHelper.INSTANCE;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("to resource t");
        sb4.append(resource);
        sb4.append(" l");
        sb4.append(resourceSubtract);
        sb4.append(" task_item +r");
        sb4.append(arrayList3.size());
        sb4.append(" +w");
        sb4.append(arrayList4.size());
        sb4.append(" +p");
        sb4.append(arrayList5.size());
        sb4.append(" +d");
        sb4.append(arrayList6.size());
        logHelper4.i("TaskService", StringBuilderCache.release(sb4));
        List<Long> updatedItemIds = scheduleTaskItemAction.getUpdatedItemIds();
        ArrayList arrayList7 = new ArrayList();
        Iterator<T> it5 = updatedItemIds.iterator();
        while (it5.hasNext()) {
            TaskItem taskItem2 = this.repo.get(((Number) it5.next()).longValue());
            if (taskItem2 != null) {
                arrayList7.add(taskItem2);
            }
        }
        Map map = MapsKt__MapsKt.toMap(SequencesKt___SequencesKt.mapNotNull(SequencesKt___SequencesKt.plus(SequencesKt___SequencesKt.plus(SequencesKt___SequencesKt.plus(SequencesKt___SequencesKt.plus(CollectionsKt___CollectionsKt.asSequence(arrayList3), CollectionsKt___CollectionsKt.asSequence(arrayList4)), SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(arrayList5), AFLambdaS367S0000000_13.get$arr$(6))), CollectionsKt___CollectionsKt.asSequence(arrayList6)), CollectionsKt___CollectionsKt.asSequence(arrayList7)), AFLambdaS367S0000000_13.get$arr$(7)));
        Iterator it6 = arrayList6.iterator();
        while (it6.hasNext()) {
            TaskItem taskItem3 = (TaskItem) it6.next();
            TaskProvider taskProvider2 = get(list, taskItem3.getProviderKey());
            if (taskProvider2 != null && updateAndNotifyProvider(this.repo, taskItem3.getId(), taskProvider2, EventBagWrapperKt.EventBagWrapper(2, null), AFLambdaS367S0000000_13.get$arr$(4))) {
                taskProvider2.cancelItem(taskItem3, true);
            }
        }
        Iterator it7 = arrayList5.iterator();
        while (it7.hasNext()) {
            Pair pair = (Pair) it7.next();
            long id = ((TaskItem) pair.getFirst()).getId();
            PauseReason pauseReason2 = (PauseReason) pair.getSecond();
            TaskProvider taskProvider3 = get(list, ((TaskItem) pair.getFirst()).getProviderKey());
            if (taskProvider3 != null && updateAndNotifyProvider(this.repo, id, taskProvider3, EventBagWrapperKt.EventBagWrapper(2, null), new ALambdaS11S0300100_13(this, id, pauseReason2, pair, 0))) {
                taskProvider3.cancelItem((TaskItem) pair.getFirst(), false);
            }
        }
        Iterator it8 = arrayList3.iterator();
        while (it8.hasNext()) {
            TaskItem taskItem4 = (TaskItem) it8.next();
            TaskProvider taskProvider4 = get(list, taskItem4.getProviderKey());
            if (taskProvider4 == null) {
                LogHelper.INSTANCE.e("TaskService", "there is no provider for kind, skip this task");
            } else if (taskProvider4.process(taskItem4, new DefaultTaskItemProcessListener(this.scope, this.commandChannel, this.repo, new ALambdaS486S0200000_13(this, taskProvider4, 2)))) {
                updateAndNotifyProvider(this.repo, taskItem4.getId(), taskProvider4, EventBagWrapperKt.EventBagWrapper(2, null), AFLambdaS367S0000000_13.get$arr$(5));
            } else {
                LogHelper.INSTANCE.i("TaskService", taskItem4 + " skip process.");
            }
        }
        return CollectionsKt___CollectionsKt.toList(map.values());
    }

    private final boolean updateAndNotifyProviderInner(TaskRepository taskRepository, long j, Function1<? super TaskItem, TaskItem> function1, Function2<? super TaskState, ? super TaskItem, Unit> function2) {
        Object obj;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = null;
        boolean zUpdate = taskRepository.update(j, new ALambdaS236S0300000_13(objectRef, function1, objectRef2, 1));
        if (zUpdate && (obj = objectRef.element) != null && objectRef2.element != 0) {
            Intrinsics.checkNotNull(obj);
            Object obj2 = objectRef2.element;
            Intrinsics.checkNotNull(obj2);
            function2.invoke(obj, obj2);
        }
        return zUpdate;
    }

    public final Object retryItems(int i, String str, List<String> list, Continuation<? super Unit> continuation) {
        List<TaskItem> taskGroupItems = getTaskGroupItems(i, str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : taskGroupItems) {
            if (Boxing.boxBoolean(list.contains(((TaskItem) obj).getItemKey())).booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Boxing.boxLong(((TaskItem) it.next()).getId()));
        }
        if (!arrayList2.isEmpty()) {
            Object objSend = this.commandChannel.send(new Command.TaskItemRetryCommand(arrayList2), continuation);
            if (objSend == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objSend;
            }
            return Unit.INSTANCE;
        }
        throw new ClientError(ErrorCode.CLIENT_UPLOAD_TASKS_EMPTY);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object cancelItems(int r8, java.lang.String r9, java.util.List<java.lang.String> r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof cn.ever.cloud.android.services.task.TaskService.AnonymousClass1
            if (r0 == 0) goto L97
            r3 = r11
            cn.ever.cloud.android.services.task.TaskService$cancelItems$1 r3 = (cn.ever.cloud.android.services.task.TaskService.AnonymousClass1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L97
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r1 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r4 = 1
            if (r0 == 0) goto L25
            if (r0 != r4) goto L9e
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L25:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.List r0 = r7.getTaskGroupItems(r8, r9)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r6 = r0.iterator()
        L35:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L58
            java.lang.Object r1 = r6.next()
            r0 = r1
            cn.ever.cloud.android.services.task.entity.TaskItem r0 = (cn.ever.cloud.android.services.task.entity.TaskItem) r0
            java.lang.String r0 = r0.getItemKey()
            boolean r0 = r10.contains(r0)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L35
            r5.add(r1)
            goto L35
        L58:
            java.util.ArrayList r6 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r5, r0)
            r6.<init>(r0)
            java.util.Iterator r5 = r5.iterator()
        L67:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r5.next()
            cn.ever.cloud.android.services.task.entity.TaskItem r0 = (cn.ever.cloud.android.services.task.entity.TaskItem) r0
            long r0 = r0.getId()
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            r6.add(r0)
            goto L67
        L7f:
            boolean r0 = r6.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L22
            kotlinx.coroutines.channels.Channel<cn.ever.cloud.android.services.task.entity.Command> r1 = r7.commandChannel
            cn.ever.cloud.android.services.task.entity.Command$TaskItemRemoveCommand r0 = new cn.ever.cloud.android.services.task.entity.Command$TaskItemRemoveCommand
            r0.<init>(r6)
            r3.label = r4
            java.lang.Object r0 = r1.send(r0, r3)
            if (r0 != r2) goto L22
            return r2
        L97:
            cn.ever.cloud.android.services.task.TaskService$cancelItems$1 r3 = new cn.ever.cloud.android.services.task.TaskService$cancelItems$1
            r3.<init>(r11)
            goto L12
        L9e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.task.TaskService.cancelItems(int, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean updateAndNotifyProvider(TaskRepository taskRepository, long j, List<? extends TaskProvider> list, EventBagWrapper eventBagWrapper, Function1<? super TaskItem, TaskItem> function1) {
        return updateAndNotifyProviderInner(taskRepository, j, function1, new ALambdaS333S0300000_13(this, list, eventBagWrapper, 1));
    }

    private final boolean updateAndNotifyProvider(TaskRepository taskRepository, long j, TaskProvider taskProvider, EventBagWrapper eventBagWrapper, Function1<? super TaskItem, TaskItem> function1) {
        return updateAndNotifyProviderInner(taskRepository, j, function1, new ALambdaS589S0200000_13(taskProvider, eventBagWrapper, 0));
    }
}
