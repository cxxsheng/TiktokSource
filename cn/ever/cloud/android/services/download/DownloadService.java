package cn.ever.cloud.android.services.download;

import cn.ever.cloud.android.coroutine.SdkScope;
import cn.ever.cloud.android.services.Service;
import cn.ever.cloud.android.services.task.TaskProvider;
import cn.ever.cloud.android.services.task.entity.PauseCancellationException;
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
import cn.ever.cloud.utils.KotlinExtKt;
import cn.ever.cloud.utils.LogHelper;
import cn.ever.cloud.utils.error.ClientError;
import cn.ever.cloud.utils.error.EpError;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes6.dex */
public final class DownloadService implements Service, TaskProvider {
    public static final Companion Companion = new Companion();
    public final Map<Long, List<Long>> cloudIdToTaskItemIds;
    public final Downloader downloader;
    public final Map<Long, Job> downloadingItems;
    public final DownloadEventProcessor eventProcessor;
    public final DownloadTaskRepository repo;
    public ScheduleSignal scheduleSignal;
    public final SdkScope scope;
    public final TaskEventProcessor<TaskGroupEvent, TaskItemEvent> taskEventProcessor;

    public static final class Companion {
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.download.DownloadService", f = "DownloadService.kt", i = {}, l = {72}, m = "download", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.services.download.DownloadService$download$1, reason: invalid class name */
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
            return DownloadService.this.download(null, null, this);
        }
    }

    @Override // cn.ever.cloud.android.services.Service
    public void setup() {
    }

    @Override // cn.ever.cloud.android.services.task.TaskProvider
    public int taskKind() {
        return 2;
    }

    @Override // cn.ever.cloud.android.services.Service
    public void tearDown() {
    }

    @Override // cn.ever.cloud.android.services.task.TaskProvider
    public TaskEventProcessor<TaskGroupEvent, TaskItemEvent> getTaskEventProcessor() {
        return this.taskEventProcessor;
    }

    public final Flow<DownloadGroupEvent> droppableGroupEvent() {
        return this.eventProcessor.getDroppableGroupEvent();
    }

    public final Flow<DownloadGroupEvent> groupEvent() {
        return this.eventProcessor.getGroupEvent();
    }

    public final Flow<DownloadItemEvent> itemEvent() {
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

    private final List<Long> getTaskItemsForCloudId(long j) {
        return new ArrayList(KotlinExtKt.getOrDefault(this.cloudIdToTaskItemIds.get(Long.valueOf(j))));
    }

    public DownloadService(SdkScope scope, Downloader downloader) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(downloader, "downloader");
        this.scope = scope;
        this.downloader = downloader;
        this.repo = new DownloadTaskRepoImpl();
        this.cloudIdToTaskItemIds = Collections.synchronizedMap(new HashMap());
        this.downloadingItems = Collections.synchronizedMap(new TreeMap());
        DownloadEventProcessor downloadEventProcessor = new DownloadEventProcessor(scope);
        this.eventProcessor = downloadEventProcessor;
        this.taskEventProcessor = downloadEventProcessor;
    }

    private final void insertTaskItemsForCloudId(long j, long j2) {
        List<Long> arrayList = this.cloudIdToTaskItemIds.get(Long.valueOf(j));
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            Map<Long, List<Long>> cloudIdToTaskItemIds = this.cloudIdToTaskItemIds;
            Intrinsics.checkNotNullExpressionValue(cloudIdToTaskItemIds, "cloudIdToTaskItemIds");
            cloudIdToTaskItemIds.put(Long.valueOf(j), arrayList);
        }
        arrayList.add(Long.valueOf(j2));
    }

    public final void deleteTaskItemForCloudId(final long j, final long j2) {
        List<Long> list = this.cloudIdToTaskItemIds.get(Long.valueOf(j));
        if (list != null) {
            CollectionsKt__MutableCollectionsKt.removeAll((List) list, (Function1) new Function1<Long, Boolean>() { // from class: cn.ever.cloud.android.services.download.DownloadService$deleteTaskItemForCloudId$$inlined$let$lambda$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                    boolean z;
                    if (l.longValue() == j2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            });
            if (list.isEmpty()) {
                this.cloudIdToTaskItemIds.remove(Long.valueOf(j));
            }
        }
    }

    @Override // cn.ever.cloud.android.services.task.TaskProvider
    public void onItemStateChanged(TaskState oldState, TaskItem taskItem) {
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(taskItem, "taskItem");
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onItemStateChanged, oldState=");
        sb.append(oldState);
        sb.append(", taskItem=");
        sb.append(taskItem);
        logHelper.d("DownloadService", StringBuilderCache.release(sb));
    }

    @Override // cn.ever.cloud.android.services.task.TaskProvider
    public boolean cancelItem(TaskItem taskItem, boolean z) {
        boolean z2;
        PauseCancellationException pauseCancellationException;
        Intrinsics.checkNotNullParameter(taskItem, "taskItem");
        Job jobRemove = this.downloadingItems.remove(Long.valueOf(taskItem.getId()));
        DownloadMedia downloadMedia = null;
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
        Object obj = taskItem.getParams().getInner().get(DownloadMedia.class);
        if (obj != null) {
            downloadMedia = (DownloadMedia) obj;
        }
        if (downloadMedia != null) {
            deleteTaskItemForCloudId(downloadMedia.getCloudId(), taskItem.getId());
        } else {
            LogHelper logHelper = LogHelper.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Found item has no param DownloadMedia,");
            sb.append(" make sure DownloadMedia has been put into params, and task kind is correct! ");
            sb.append(taskItem);
            logHelper.e("DownloadService", StringBuilderCache.release(sb));
        }
        LogHelper logHelper2 = LogHelper.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cancel item=");
        sb2.append(taskItem);
        sb2.append(", isRemove=");
        sb2.append(z);
        sb2.append(", cancel result=");
        sb2.append(z2);
        logHelper2.i("DownloadService", StringBuilderCache.release(sb2));
        return z2;
    }

    @Override // cn.ever.cloud.android.services.task.TaskProvider
    public List<TaskItem> createTaskItems(TaskBag taskBag, Function0<Long> idGen) {
        Intrinsics.checkNotNullParameter(taskBag, "taskBag");
        Intrinsics.checkNotNullParameter(idGen, "idGen");
        List<DownloadTaskItem> andRemoveItemsToSchedule = this.repo.getAndRemoveItemsToSchedule();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(andRemoveItemsToSchedule, 10));
        for (DownloadTaskItem downloadTaskItem : andRemoveItemsToSchedule) {
            long jLongValue = idGen.invoke().longValue();
            DownloadMedia media = downloadTaskItem.getMedia();
            TaskParam taskParam = new TaskParam();
            HashMap<Class<?>, Object> inner = taskParam.getInner();
            if (media != null) {
                inner.put(DownloadMedia.class, media);
                taskParam.getInner().put(DownloadCompleteExtra.class, new DownloadCompleteExtra(media.getTargetPath()));
                List<Long> taskItemsForCloudId = getTaskItemsForCloudId(media.getCloudId());
                insertTaskItemsForCloudId(media.getCloudId(), jLongValue);
                arrayList.add(new TaskItem(jLongValue, taskKind(), media.getItemKey(), uniqueKey(), Long.valueOf(downloadTaskItem.getGroupId()), downloadTaskItem.getGroupKey(), taskParam, Resource.Companion.ioDown(1), TaskState.Waiting, null, null, taskItemsForCloudId));
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
            }
        }
        return arrayList;
    }

    @Override // cn.ever.cloud.android.services.task.TaskProvider
    public boolean process(final TaskItem taskItem, final TaskItemProcessListener listener) {
        final DownloadMedia downloadMedia;
        Intrinsics.checkNotNullParameter(taskItem, "taskItem");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("process item=");
        sb.append(taskItem);
        logHelper.i("DownloadService", StringBuilderCache.release(sb));
        Object obj = taskItem.getParams().getInner().get(DownloadMedia.class);
        if (obj != null && (downloadMedia = (DownloadMedia) obj) != null) {
            final long id = taskItem.getId();
            SdkScope sdkScope = this.scope;
            DownloadService$process$job$1 downloadService$process$job$1 = new DownloadService$process$job$1(this, downloadMedia, listener, taskItem, null);
            CoroutineContext coroutineContext = sdkScope.coroutineContext;
            Job jobLaunch = sdkScope.launch(coroutineContext.plus(SupervisorKt.SupervisorJob(JobKt.getJob(coroutineContext))), downloadService$process$job$1);
            jobLaunch.invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: cn.ever.cloud.android.services.download.DownloadService.process.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable th2 = th;
                    if (th2 instanceof CancellationException) {
                        LogHelper logHelper2 = LogHelper.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("item has been cancelled, item=");
                        sb2.append(taskItem);
                        logHelper2.d("DownloadService", StringBuilderCache.release(sb2));
                        listener.onCancelled(DownloadEventBag.Companion.cancel(taskItem));
                    } else if (th2 != null) {
                        DownloadService.this.onError(listener, th2, taskItem);
                    }
                    DownloadService.this.downloadingItems.remove(Long.valueOf(id));
                    DownloadService.this.deleteTaskItemForCloudId(downloadMedia.getCloudId(), id);
                    return Unit.INSTANCE;
                }
            });
            Map<Long, Job> downloadingItems = this.downloadingItems;
            Intrinsics.checkNotNullExpressionValue(downloadingItems, "downloadingItems");
            downloadingItems.put(Long.valueOf(id), jobLaunch);
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Found item has no param DownloadMedia,");
        sb2.append(" make sure DownloadMedia has been put into params, and task kind is correct! ");
        sb2.append(taskItem);
        logHelper.e("DownloadService", StringBuilderCache.release(sb2));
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
        taskItemProcessListener.onError(DownloadEventBag.Companion.error(taskItem, epErrorInternal), epErrorInternal);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object download(java.lang.String r16, java.util.List<cn.ever.cloud.android.services.download.DownloadMedia> r17, kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            r15 = this;
            r4 = r18
            boolean r0 = r4 instanceof cn.ever.cloud.android.services.download.DownloadService.AnonymousClass1
            if (r0 == 0) goto Lbb
            r3 = r4
            cn.ever.cloud.android.services.download.DownloadService$download$1 r3 = (cn.ever.cloud.android.services.download.DownloadService.AnonymousClass1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lbb
            int r2 = r2 - r1
            r3.label = r2
        L14:
            java.lang.Object r4 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r1 = 1
            if (r0 == 0) goto L27
            if (r0 != r1) goto Lc2
            kotlin.ResultKt.throwOnFailure(r4)
        L24:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L27:
            kotlin.ResultKt.throwOnFailure(r4)
            cn.ever.cloud.utils.IdGenerator r0 = cn.ever.cloud.utils.IdGenerator.INSTANCE
            r7 = 0
            long r12 = r0.gen(r7)
            java.util.ArrayList r5 = new java.util.ArrayList
            r0 = 10
            r6 = r17
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r6, r0)
            r5.<init>(r0)
            java.util.Iterator r4 = r6.iterator()
        L42:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L60
            java.lang.Object r11 = r4.next()
            cn.ever.cloud.android.services.download.DownloadMedia r11 = (cn.ever.cloud.android.services.download.DownloadMedia) r11
            cn.ever.cloud.android.services.download.DownloadTaskItem r8 = new cn.ever.cloud.android.services.download.DownloadTaskItem
            cn.ever.cloud.utils.IdGenerator r0 = cn.ever.cloud.utils.IdGenerator.INSTANCE
            long r9 = r0.gen(r7)
            r14 = r16
            r8.<init>(r9, r11, r12, r14)
            r5.add(r8)
            r7 = 0
            goto L42
        L60:
            cn.ever.cloud.android.services.download.DownloadTaskRepository r0 = r15.repo
            java.util.List r8 = r0.batchInsert(r5)
            cn.ever.cloud.utils.LogHelper r7 = cn.ever.cloud.utils.LogHelper.INSTANCE
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            int r0 = r8.size()
            r4.append(r0)
            java.lang.String r0 = " task items have been inserted into repo."
            r4.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            java.lang.String r5 = "DownloadService"
            r7.i(r5, r0)
            int r4 = r8.size()
            int r0 = r6.size()
            if (r4 == r0) goto Lae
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
        Lae:
            cn.ever.cloud.android.services.task.entity.ScheduleSignal r0 = r15.scheduleSignal
            if (r0 == 0) goto L24
            r3.label = r1
            java.lang.Object r0 = r0.notify(r3)
            if (r0 != r2) goto L24
            return r2
        Lbb:
            cn.ever.cloud.android.services.download.DownloadService$download$1 r3 = new cn.ever.cloud.android.services.download.DownloadService$download$1
            r3.<init>(r4)
            goto L14
        Lc2:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.download.DownloadService.download(java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
