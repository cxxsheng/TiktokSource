package cn.ever.cloud.android.services.upload;

import cn.ever.cloud.android.coroutine.SdkScope;
import cn.ever.cloud.android.repo.UploadTaskRepository;
import cn.ever.cloud.android.services.task.TaskProvider;
import cn.ever.cloud.android.services.task.entity.PauseCancellationException;
import cn.ever.cloud.android.services.task.entity.PauseReason;
import cn.ever.cloud.android.services.task.entity.ProviderKey;
import cn.ever.cloud.android.services.task.entity.Resource;
import cn.ever.cloud.android.services.task.entity.ScheduleSignal;
import cn.ever.cloud.android.services.task.entity.TaskBag;
import cn.ever.cloud.android.services.task.entity.TaskEventProcessor;
import cn.ever.cloud.android.services.task.entity.TaskGroupEvent;
import cn.ever.cloud.android.services.task.entity.TaskItem;
import cn.ever.cloud.android.services.task.entity.TaskItemEvent;
import cn.ever.cloud.android.services.task.entity.TaskItemProcessListener;
import cn.ever.cloud.android.services.task.entity.TaskParam;
import cn.ever.cloud.android.services.task.entity.TaskState;
import cn.ever.cloud.utils.CollectKt;
import cn.ever.cloud.utils.LogHelper;
import cn.ever.cloud.utils.error.ClientError;
import cn.ever.cloud.utils.error.EpError;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS11S0300100_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes6.dex */
public final class UploadService implements TaskProvider {
    public static final Companion Companion = new Companion();
    public final UploadEventProcessor eventProcessor;
    public final UploadTaskRepository repo;
    public ScheduleSignal scheduleSignal;
    public final SdkScope scope;
    public final TaskEventProcessor<TaskGroupEvent, TaskItemEvent> taskEventProcessor;
    public final Uploader uploader;
    public final Map<Long, Job> uploadingItems;

    public static final class Companion {
    }

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[TaskState.values().length];
            $EnumSwitchMapping$0 = iArr;
            TaskState taskState = TaskState.Waiting;
            iArr[taskState.ordinal()] = 1;
            TaskState taskState2 = TaskState.Running;
            iArr[taskState2.ordinal()] = 2;
            int[] iArr2 = new int[TaskState.values().length];
            $EnumSwitchMapping$1 = iArr2;
            iArr2[taskState.ordinal()] = 1;
            TaskState taskState3 = TaskState.Pause;
            iArr2[taskState3.ordinal()] = 2;
            TaskState taskState4 = TaskState.Failed;
            iArr2[taskState4.ordinal()] = 3;
            iArr2[taskState2.ordinal()] = 4;
            int[] iArr3 = new int[TaskState.values().length];
            $EnumSwitchMapping$2 = iArr3;
            iArr3[taskState.ordinal()] = 1;
            iArr3[taskState2.ordinal()] = 2;
            iArr3[TaskState.Deleted.ordinal()] = 3;
            iArr3[taskState4.ordinal()] = 4;
            iArr3[TaskState.Succeeded.ordinal()] = 5;
            iArr3[taskState3.ordinal()] = 6;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.upload.UploadService", f = "UploadService.kt", i = {}, l = {61}, m = "upload", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.services.upload.UploadService$upload$1, reason: invalid class name */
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
            return UploadService.this.upload(null, null, null, this);
        }
    }

    @Override // cn.ever.cloud.android.services.task.TaskProvider
    public int taskKind() {
        return 1;
    }

    @Override // cn.ever.cloud.android.services.task.TaskProvider
    public TaskEventProcessor<TaskGroupEvent, TaskItemEvent> getTaskEventProcessor() {
        return this.taskEventProcessor;
    }

    public final SharedFlow<UploadGroupEvent> droppableGroupEvent() {
        return this.eventProcessor.getDroppableGroupEvent();
    }

    public final SharedFlow<UploadGroupEvent> groupEvent() {
        return this.eventProcessor.getGroupEvent();
    }

    public final SharedFlow<UploadItemEvent> itemEvent() {
        return this.eventProcessor.getItemEvent();
    }

    @Override // cn.ever.cloud.android.services.task.TaskProvider
    public ProviderKey uniqueKey() {
        return new ProviderKey(new Long[]{Long.valueOf(taskKind())});
    }

    @Override // cn.ever.cloud.android.services.task.TaskProvider
    public void onRegistered(ScheduleSignal scheduleSignal) {
        Intrinsics.checkNotNullParameter(scheduleSignal, "scheduleSignal");
        TaskProvider.DefaultImpls.onRegistered(this, scheduleSignal);
        this.scheduleSignal = scheduleSignal;
    }

    @Override // cn.ever.cloud.android.services.task.TaskProvider
    public boolean cancelItem(TaskItem taskItem, boolean z) {
        boolean z2;
        PauseCancellationException pauseCancellationException;
        Intrinsics.checkNotNullParameter(taskItem, "taskItem");
        Job jobRemove = this.uploadingItems.remove(Long.valueOf(taskItem.getId()));
        if (jobRemove != null) {
            if (!z) {
                pauseCancellationException = new PauseCancellationException();
            } else {
                pauseCancellationException = null;
            }
            jobRemove.cancel((CancellationException) pauseCancellationException);
            z2 = true;
        } else {
            z2 = false;
        }
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel item=");
        sb.append(taskItem);
        sb.append(", isRemove=");
        sb.append(z);
        sb.append(", cancel result=");
        sb.append(z2);
        logHelper.i("UploadService", StringBuilderCache.release(sb));
        return z2;
    }

    @Override // cn.ever.cloud.android.services.task.TaskProvider
    public List<TaskItem> createTaskItems(TaskBag taskBag, Function0<Long> idGen) {
        TaskState status;
        Intrinsics.checkNotNullParameter(taskBag, "taskBag");
        Intrinsics.checkNotNullParameter(idGen, "idGen");
        TreeSet treeSetCollect = CollectKt.collect(SequencesKt___SequencesKt.mapNotNull(CollectionsKt___CollectionsKt.asSequence(taskBag), AFLambdaS367S0000000_13.get$arr$(10)).iterator());
        List<UploadTaskItem> itemsToSchedule = this.repo.getItemsToSchedule();
        ArrayList arrayList = new ArrayList();
        for (UploadTaskItem uploadTaskItem : itemsToSchedule) {
            if (!treeSetCollect.contains(Long.valueOf(uploadTaskItem.getId()))) {
                long jLongValue = idGen.invoke().longValue();
                int i = WhenMappings.$EnumSwitchMapping$0[uploadTaskItem.getStatus().ordinal()];
                if (i != 1 && i != 2) {
                    status = uploadTaskItem.getStatus();
                } else {
                    status = TaskState.Waiting;
                }
                TaskParam taskParam = new TaskParam();
                taskParam.getInner().put(UploadTaskItemId.class, new UploadTaskItemId(uploadTaskItem.getId()));
                arrayList.add(new TaskItem(jLongValue, taskKind(), uploadTaskItem.getMedia().getItemKey(), uniqueKey(), Long.valueOf(uploadTaskItem.getGroupId()), uploadTaskItem.getGroupKey(), taskParam, Resource.Companion.ioUp(1), status, uploadTaskItem.getPauseReason(), uploadTaskItem.getError(), CollectionsKt__CollectionsKt.emptyList()));
            }
        }
        return arrayList;
    }

    @Override // cn.ever.cloud.android.services.task.TaskProvider
    public void onItemStateChanged(TaskState oldState, TaskItem taskItem) {
        UploadTaskItemId uploadTaskItemId;
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(taskItem, "taskItem");
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("state changed from ");
        sb.append(oldState);
        sb.append(" to ");
        sb.append(taskItem.getState());
        sb.append(", item=");
        sb.append(taskItem);
        logHelper.d("UploadService", StringBuilderCache.release(sb));
        Object obj = taskItem.getParams().getInner().get(UploadTaskItemId.class);
        if (obj != null && (uploadTaskItemId = (UploadTaskItemId) obj) != null) {
            long inner = uploadTaskItemId.getInner();
            int i = WhenMappings.$EnumSwitchMapping$2[taskItem.getState().ordinal()];
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 6) {
                            PauseReason reason = taskItem.getReason();
                            if (reason != null) {
                                this.repo.markTaskItemPaused(inner, reason);
                                return;
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("item: ");
                            sb2.append(taskItem);
                            sb2.append(" paused with no reason.");
                            logHelper.e("UploadService", StringBuilderCache.release(sb2));
                            return;
                        }
                        return;
                    }
                    this.repo.markTaskItemFailed(inner, taskItem.getError());
                    return;
                }
                this.repo.markTaskItemCancelled(inner);
                return;
            }
            this.repo.markTaskItemUploading(inner);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("cannot get UploadTaskItemId from item=");
        sb3.append(taskItem);
        logHelper.e("UploadService", StringBuilderCache.release(sb3));
    }

    @Override // cn.ever.cloud.android.services.task.TaskProvider
    public boolean process(TaskItem taskItem, TaskItemProcessListener listener) {
        UploadTaskItemId uploadTaskItemId;
        Intrinsics.checkNotNullParameter(taskItem, "taskItem");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("process item=");
        sb.append(taskItem);
        logHelper.i("UploadService", StringBuilderCache.release(sb));
        Object obj = taskItem.getParams().getInner().get(UploadTaskItemId.class);
        if (obj != null) {
            uploadTaskItemId = (UploadTaskItemId) obj;
        } else {
            uploadTaskItemId = null;
        }
        if (uploadTaskItemId == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Found item has no param UploadItemId,");
            sb2.append(" make sure UploadItemId has been put into params, and task kind is correct! ");
            sb2.append(taskItem);
            logHelper.e("UploadService", StringBuilderCache.release(sb2));
            return false;
        }
        UploadTaskItem taskItem2 = this.repo.getTaskItem(uploadTaskItemId.getInner());
        if (taskItem2 != null) {
            int i = WhenMappings.$EnumSwitchMapping$1[taskItem2.getStatus().ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("UploadTaskItem ");
                        sb3.append(taskItem2);
                        sb3.append(" cannot be processed because its state:");
                        sb3.append(taskItem2.getStatus());
                        logHelper.e("UploadService", StringBuilderCache.release(sb3));
                        return false;
                    }
                    if (this.uploadingItems.containsKey(Long.valueOf(taskItem.getId()))) {
                        return false;
                    }
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("failed item is retrying now: ");
                    sb4.append(uploadTaskItemId);
                    logHelper.i("UploadService", StringBuilderCache.release(sb4));
                }
            }
            long id = taskItem.getId();
            SdkScope sdkScope = this.scope;
            UploadService$process$job$1 uploadService$process$job$1 = new UploadService$process$job$1(this, taskItem2, listener, taskItem, null);
            CoroutineContext coroutineContext = sdkScope.coroutineContext;
            Job jobLaunch = sdkScope.launch(coroutineContext.plus(SupervisorKt.SupervisorJob(JobKt.getJob(coroutineContext))), uploadService$process$job$1);
            jobLaunch.invokeOnCompletion(new ALambdaS11S0300100_13(this, taskItem, listener, id, 1));
            Map<Long, Job> uploadingItems = this.uploadingItems;
            Intrinsics.checkNotNullExpressionValue(uploadingItems, "uploadingItems");
            uploadingItems.put(Long.valueOf(id), jobLaunch);
            return true;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("Cannot find item from upload repo via id:");
        sb5.append(uploadTaskItemId.getInner());
        sb5.append(", check your code.");
        logHelper.e("UploadService", StringBuilderCache.release(sb5));
        return false;
    }

    public final void onError(TaskItemProcessListener taskItemProcessListener, Throwable th, TaskItem taskItem) {
        EpError epErrorInternal;
        String message;
        if (!(th instanceof EpError)) {
            ClientError.Companion companion = ClientError.Companion;
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            epErrorInternal = companion.internal(message);
        } else {
            epErrorInternal = (EpError) th;
        }
        taskItemProcessListener.onError(UploadEventBag.Companion.error(taskItem, epErrorInternal), epErrorInternal);
    }

    public UploadService(Uploader uploader, UploadTaskRepository repo, SdkScope scope) {
        Intrinsics.checkNotNullParameter(uploader, "uploader");
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.uploader = uploader;
        this.repo = repo;
        this.scope = scope;
        this.uploadingItems = Collections.synchronizedMap(new TreeMap());
        UploadEventProcessor uploadEventProcessor = new UploadEventProcessor(scope);
        this.eventProcessor = uploadEventProcessor;
        this.taskEventProcessor = uploadEventProcessor;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object upload(java.lang.Long r20, java.lang.String r21, java.util.List<cn.ever.cloud.android.services.upload.UploadMedia> r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
            r19 = this;
            r5 = r23
            boolean r0 = r5 instanceof cn.ever.cloud.android.services.upload.UploadService.AnonymousClass1
            r1 = r19
            if (r0 == 0) goto Lcd
            r3 = r5
            cn.ever.cloud.android.services.upload.UploadService$upload$1 r3 = (cn.ever.cloud.android.services.upload.UploadService.AnonymousClass1) r3
            int r4 = r3.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r4 & r2
            if (r0 == 0) goto Lcd
            int r4 = r4 - r2
            r3.label = r4
        L16:
            java.lang.Object r5 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r3.label
            r0 = 1
            if (r4 == 0) goto L29
            if (r4 != r0) goto Ld4
            kotlin.ResultKt.throwOnFailure(r5)
        L26:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r5)
            r7 = 0
            if (r20 == 0) goto L6a
            long r12 = r20.longValue()
        L33:
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            r6 = r22
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r6, r0)
            r4.<init>(r0)
            java.util.Iterator r5 = r6.iterator()
        L44:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L71
            java.lang.Object r11 = r5.next()
            cn.ever.cloud.android.services.upload.UploadMedia r11 = (cn.ever.cloud.android.services.upload.UploadMedia) r11
            cn.ever.cloud.android.services.upload.UploadTaskItem r8 = new cn.ever.cloud.android.services.upload.UploadTaskItem
            cn.ever.cloud.utils.IdGenerator r0 = cn.ever.cloud.utils.IdGenerator.INSTANCE
            long r9 = r0.gen(r7)
            cn.ever.cloud.android.services.task.entity.TaskState r15 = cn.ever.cloud.android.services.task.entity.TaskState.Waiting
            r16 = 0
            r14 = r21
            r17 = r16
            r18 = r16
            r8.<init>(r9, r11, r12, r14, r15, r16, r17, r18)
            r4.add(r8)
            r7 = 0
            goto L44
        L6a:
            cn.ever.cloud.utils.IdGenerator r0 = cn.ever.cloud.utils.IdGenerator.INSTANCE
            long r12 = r0.gen(r7)
            goto L33
        L71:
            cn.ever.cloud.android.repo.UploadTaskRepository r0 = r1.repo
            java.util.List r8 = r0.batchInsert(r4)
            cn.ever.cloud.utils.LogHelper r7 = cn.ever.cloud.utils.LogHelper.INSTANCE
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            int r0 = r8.size()
            r4.append(r0)
            java.lang.String r0 = " task items have been inserted into repo."
            r4.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            java.lang.String r5 = "UploadService"
            r7.i(r5, r0)
            int r4 = r8.size()
            int r0 = r6.size()
            if (r4 == r0) goto Lbf
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            int r0 = r6.size()
            r4.append(r0)
            java.lang.String r0 = " medias wanted but inserted "
            r4.append(r0)
            int r0 = r8.size()
            r4.append(r0)
            java.lang.String r0 = " tasks."
            r4.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            r7.e(r5, r0)
        Lbf:
            cn.ever.cloud.android.services.task.entity.ScheduleSignal r1 = r1.scheduleSignal
            if (r1 == 0) goto L26
            r0 = 1
            r3.label = r0
            java.lang.Object r0 = r1.notify(r3)
            if (r0 != r2) goto L26
            return r2
        Lcd:
            cn.ever.cloud.android.services.upload.UploadService$upload$1 r3 = new cn.ever.cloud.android.services.upload.UploadService$upload$1
            r3.<init>(r5)
            goto L16
        Ld4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.upload.UploadService.upload(java.lang.Long, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
