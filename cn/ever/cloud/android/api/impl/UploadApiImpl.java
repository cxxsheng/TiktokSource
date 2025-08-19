package cn.ever.cloud.android.api.impl;

import cn.ever.cloud.android.api.UploadApi;
import cn.ever.cloud.android.entity.Task;
import cn.ever.cloud.android.entity.TaskItem;
import cn.ever.cloud.android.exception.BizException;
import cn.ever.cloud.android.exception.BizExceptionKt;
import cn.ever.cloud.android.services.task.TaskService;
import cn.ever.cloud.android.services.task.entity.ItemProgress;
import cn.ever.cloud.android.services.task.entity.TaskState;
import cn.ever.cloud.android.services.upload.UploadGroupEvent;
import cn.ever.cloud.android.services.upload.UploadItemEvent;
import cn.ever.cloud.android.services.upload.UploadService;
import cn.ever.cloud.utils.LogHelper;
import cn.ever.cloud.utils.error.ClientError;
import cn.ever.cloud.utils.error.ErrorCode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes6.dex */
public final class UploadApiImpl implements UploadApi {
    public final int kind;
    public final TaskService taskService;
    public final UploadService uploadService;

    @Override // cn.ever.cloud.android.api.UploadApi
    public Flow<TaskItem> getItemState() {
        final SharedFlow<UploadItemEvent> sharedFlowItemEvent = this.uploadService.itemEvent();
        return new Flow<TaskItem>() { // from class: cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$map$1

            /* renamed from: cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2 implements FlowCollector<UploadItemEvent> {
                public final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                public final /* synthetic */ UploadApiImpl$getItemState$$inlined$map$1 this$0;

                @DebugMetadata(c = "cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$map$1$2", f = "UploadApiImpl.kt", i = {}, l = {135}, m = "emit", n = {}, s = {})
                /* renamed from: cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
                    public Object L$2;
                    public Object L$3;
                    public Object L$4;
                    public Object L$5;
                    public Object L$6;
                    public Object L$7;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, UploadApiImpl$getItemState$$inlined$map$1 uploadApiImpl$getItemState$$inlined$map$1) {
                    this.$this_unsafeFlow$inlined = flowCollector;
                    this.this$0 = uploadApiImpl$getItemState$$inlined$map$1;
                }

                /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public java.lang.Object emit(cn.ever.cloud.android.services.upload.UploadItemEvent r13, kotlin.coroutines.Continuation r14) {
                    /*
                        r12 = this;
                        boolean r0 = r14 instanceof cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L72
                        r3 = r14
                        cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$map$1$2$1 r3 = (cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$map$1.AnonymousClass2.AnonymousClass1) r3
                        int r2 = r3.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L72
                        int r2 = r2 - r1
                        r3.label = r2
                    L12:
                        java.lang.Object r1 = r3.result
                        java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r3.label
                        r4 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r4) goto L78
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r1 = r12.$this_unsafeFlow$inlined
                        cn.ever.cloud.android.services.upload.UploadItemEvent r13 = (cn.ever.cloud.android.services.upload.UploadItemEvent) r13
                        cn.ever.cloud.android.entity.TaskItem r5 = new cn.ever.cloud.android.entity.TaskItem
                        java.lang.String r0 = r13.getGroupKey()
                        java.lang.String r6 = cn.ever.cloud.utils.KotlinExtKt.getOrDefault(r0)
                        java.lang.String r7 = r13.getItemKey()
                        cn.ever.cloud.android.services.task.entity.TaskState r0 = r13.getState()
                        int r8 = cn.ever.cloud.android.entity.TaskItemKt.toState(r0)
                        cn.ever.cloud.android.services.upload.UploadEventBag r0 = r13.getEventBag()
                        cn.ever.cloud.utils.error.EpError r0 = r0.getError()
                        r10 = 0
                        if (r0 == 0) goto L70
                        int r0 = r0.getCode()
                        java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
                    L55:
                        cn.ever.cloud.android.services.upload.UploadEventBag r0 = r13.getEventBag()
                        cn.ever.cloud.utils.error.EpError r0 = r0.getError()
                        if (r0 == 0) goto L63
                        java.lang.String r10 = r0.getHumanMessage()
                    L63:
                        r11 = 0
                        r5.<init>(r6, r7, r8, r9, r10, r11)
                        r3.label = r4
                        java.lang.Object r0 = r1.emit(r5, r3)
                        if (r0 != r2) goto L22
                        return r2
                    L70:
                        r9 = r10
                        goto L55
                    L72:
                        cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$map$1$2$1 r3 = new cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$map$1$2$1
                        r3.<init>(r14)
                        goto L12
                    L78:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super TaskItem> flowCollector, Continuation continuation) {
                Object objCollect = sharedFlowItemEvent.collect(new AnonymousClass2(flowCollector, this), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }
        };
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.UploadApiImpl$cancel$2", f = "UploadApiImpl.kt", i = {}, l = {145}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.UploadApiImpl$cancel$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $taskKey;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation continuation) {
            super(1, continuation);
            this.$taskKey = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return UploadApiImpl.this.new AnonymousClass2(this.$taskKey, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    UploadApiImpl uploadApiImpl = UploadApiImpl.this;
                    TaskService taskService = uploadApiImpl.taskService;
                    int i2 = uploadApiImpl.kind;
                    String str = this.$taskKey;
                    this.label = 1;
                    if (taskService.cancelByGroupKey(i2, str, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } catch (ClientError e) {
                if (ErrorCode.Companion.findByCode(e.getCode()) != ErrorCode.CLIENT_UPLOAD_GROUP_NOT_EXISTS) {
                    throw e;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$2", f = "UploadApiImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2426862 extends SuspendLambda implements Function2<FlowCollector<? super UploadItemEvent>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $assetId;
        public final /* synthetic */ String $taskKey;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2426862(String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.$taskKey = str;
            this.$assetId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return UploadApiImpl.this.new C2426862(this.$taskKey, this.$assetId, completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super UploadItemEvent> flowCollector, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                UploadApiImpl uploadApiImpl = UploadApiImpl.this;
                uploadApiImpl.taskService.triggerTaskItemEvent(uploadApiImpl.kind, this.$taskKey, this.$assetId);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.UploadApiImpl$pause$2", f = "UploadApiImpl.kt", i = {}, l = {BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.UploadApiImpl$pause$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2426872 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $taskKey;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2426872(String str, Continuation continuation) {
            super(1, continuation);
            this.$taskKey = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return UploadApiImpl.this.new C2426872(this.$taskKey, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                UploadApiImpl uploadApiImpl = UploadApiImpl.this;
                TaskService taskService = uploadApiImpl.taskService;
                int i2 = uploadApiImpl.kind;
                String str = this.$taskKey;
                this.label = 1;
                if (taskService.pauseByGroupKey(i2, str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.UploadApiImpl$pauseAll$2", f = "UploadApiImpl.kt", i = {}, l = {156}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.UploadApiImpl$pauseAll$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2426882 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public final /* synthetic */ Integer $reason;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2426882(Integer num, Continuation continuation) {
            super(1, continuation);
            this.$reason = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return UploadApiImpl.this.new C2426882(this.$reason, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                UploadApiImpl uploadApiImpl = UploadApiImpl.this;
                TaskService taskService = uploadApiImpl.taskService;
                int i2 = uploadApiImpl.kind;
                Integer num = this.$reason;
                this.label = 1;
                if (taskService.pauseKind(i2, num, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.UploadApiImpl$resume$2", f = "UploadApiImpl.kt", i = {}, l = {NitaOptAB.OPEN_ALL}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.UploadApiImpl$resume$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2426892 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $taskKey;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2426892(String str, Continuation continuation) {
            super(1, continuation);
            this.$taskKey = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return UploadApiImpl.this.new C2426892(this.$taskKey, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                UploadApiImpl uploadApiImpl = UploadApiImpl.this;
                TaskService taskService = uploadApiImpl.taskService;
                int i2 = uploadApiImpl.kind;
                String str = this.$taskKey;
                this.label = 1;
                if (taskService.resumeByGroupKey(i2, str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.UploadApiImpl$resumeAll$2", f = "UploadApiImpl.kt", i = {}, l = {162}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.UploadApiImpl$resumeAll$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2426902 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public final /* synthetic */ Integer $reason;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2426902(Integer num, Continuation continuation) {
            super(1, continuation);
            this.$reason = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return UploadApiImpl.this.new C2426902(this.$reason, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                UploadApiImpl uploadApiImpl = UploadApiImpl.this;
                TaskService taskService = uploadApiImpl.taskService;
                int i2 = uploadApiImpl.kind;
                Integer num = this.$reason;
                this.label = 1;
                if (taskService.resumeKind(i2, num, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // cn.ever.cloud.android.api.UploadApi
    public Flow<Task> getTaskState(final String taskKey) {
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        final Flow flowMerge = FlowKt.merge(FlowKt.onSubscription(this.uploadService.groupEvent(), new AnonymousClass1(taskKey, null)), this.uploadService.droppableGroupEvent());
        final Flow<UploadGroupEvent> flow = new Flow<UploadGroupEvent>() { // from class: cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$$inlined$filter$1

            /* renamed from: cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$$inlined$filter$1$2, reason: invalid class name */
            public static final class AnonymousClass2 implements FlowCollector<UploadGroupEvent> {
                public final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                public final /* synthetic */ UploadApiImpl$getTaskState$$inlined$filter$1 this$0;

                @DebugMetadata(c = "cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$$inlined$filter$1$2", f = "UploadApiImpl.kt", i = {}, l = {135}, m = "emit", n = {}, s = {})
                /* renamed from: cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$$inlined$filter$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
                    public Object L$2;
                    public Object L$3;
                    public Object L$4;
                    public Object L$5;
                    public Object L$6;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, UploadApiImpl$getTaskState$$inlined$filter$1 uploadApiImpl$getTaskState$$inlined$filter$1) {
                    this.$this_unsafeFlow$inlined = flowCollector;
                    this.this$0 = uploadApiImpl$getTaskState$$inlined$filter$1;
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public java.lang.Object emit(cn.ever.cloud.android.services.upload.UploadGroupEvent r7, kotlin.coroutines.Continuation r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L4c
                        r5 = r8
                        cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$$inlined$filter$1$2$1 r5 = (cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r5
                        int r2 = r5.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L4c
                        int r2 = r2 - r1
                        r5.label = r2
                    L12:
                        java.lang.Object r1 = r5.result
                        java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r5.label
                        r3 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r3) goto L52
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r2 = r6.$this_unsafeFlow$inlined
                        r0 = r7
                        cn.ever.cloud.android.services.task.entity.TaskGroupEvent r0 = (cn.ever.cloud.android.services.task.entity.TaskGroupEvent) r0
                        java.lang.String r1 = r0.getGroupKey()
                        cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$$inlined$filter$1 r0 = r6.this$0
                        java.lang.String r0 = r2
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L5a
                        r5.label = r3
                        java.lang.Object r0 = r2.emit(r7, r5)
                        if (r0 != r4) goto L22
                        return r4
                    L4c:
                        cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$$inlined$filter$1$2$1 r5 = new cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$$inlined$filter$1$2$1
                        r5.<init>(r8)
                        goto L12
                    L52:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    L5a:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super UploadGroupEvent> flowCollector, Continuation continuation) {
                Object objCollect = flowMerge.collect(new AnonymousClass2(flowCollector, this), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }
        };
        return new Flow<Task>() { // from class: cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$$inlined$map$1

            /* renamed from: cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2 implements FlowCollector<UploadGroupEvent> {
                public final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                public final /* synthetic */ UploadApiImpl$getTaskState$$inlined$map$1 this$0;

                @DebugMetadata(c = "cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$$inlined$map$1$2", f = "UploadApiImpl.kt", i = {}, l = {135}, m = "emit", n = {}, s = {})
                /* renamed from: cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
                    public Object L$2;
                    public Object L$3;
                    public Object L$4;
                    public Object L$5;
                    public Object L$6;
                    public Object L$7;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, UploadApiImpl$getTaskState$$inlined$map$1 uploadApiImpl$getTaskState$$inlined$map$1) {
                    this.$this_unsafeFlow$inlined = flowCollector;
                    this.this$0 = uploadApiImpl$getTaskState$$inlined$map$1;
                }

                /* JADX WARN: Removed duplicated region for block: B:20:0x00be  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public java.lang.Object emit(cn.ever.cloud.android.services.upload.UploadGroupEvent r20, kotlin.coroutines.Continuation r21) {
                    /*
                        r19 = this;
                        r5 = r21
                        r3 = r20
                        boolean r0 = r5 instanceof cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        r6 = r19
                        if (r0 == 0) goto Lbe
                        r0 = r5
                        cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$$inlined$map$1$2$1 r0 = (cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r4 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r4 & r2
                        if (r1 == 0) goto Lbe
                        int r4 = r4 - r2
                        r0.label = r4
                    L18:
                        java.lang.Object r5 = r0.result
                        java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r4 = r0.label
                        r1 = 1
                        if (r4 == 0) goto L2b
                        if (r4 != r1) goto Lc5
                        kotlin.ResultKt.throwOnFailure(r5)
                    L28:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L2b:
                        kotlin.ResultKt.throwOnFailure(r5)
                        kotlinx.coroutines.flow.FlowCollector r4 = r6.$this_unsafeFlow$inlined
                        cn.ever.cloud.android.services.task.entity.TaskGroupEvent r3 = (cn.ever.cloud.android.services.task.entity.TaskGroupEvent) r3
                        java.lang.String r7 = r3.getGroupKey()
                        int r8 = r3.getTaskKind()
                        cn.ever.cloud.android.services.task.entity.TaskState r5 = r3.getState()
                        int r9 = cn.ever.cloud.android.entity.TaskItemKt.toState(r5)
                        cn.ever.cloud.android.entity.TaskProgress r10 = new cn.ever.cloud.android.entity.TaskProgress
                        java.util.List r11 = r3.getRunningItems()
                        java.util.List r5 = r3.getFailedItems()
                        int r12 = r5.size()
                        int r13 = r3.getItemDone()
                        int r14 = r3.getItemTotal()
                        cn.ever.cloud.android.services.task.entity.ItemProgress r5 = r3.getItemProgress()
                        long r5 = r5.getDoneBytes()
                        java.lang.Long r15 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r5)
                        cn.ever.cloud.android.services.task.entity.ItemProgress r5 = r3.getItemProgress()
                        long r5 = r5.getTotalBytes()
                        java.lang.Long r16 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r5)
                        r10.<init>(r11, r12, r13, r14, r15, r16)
                        java.util.List r6 = r3.getFailedItems()
                        java.util.ArrayList r11 = new java.util.ArrayList
                        r5 = 10
                        int r5 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r6, r5)
                        r11.<init>(r5)
                        java.util.Iterator r6 = r6.iterator()
                    L86:
                        boolean r5 = r6.hasNext()
                        if (r5 == 0) goto Lae
                        java.lang.Object r5 = r6.next()
                        cn.ever.cloud.android.services.upload.FailedItem r5 = (cn.ever.cloud.android.services.upload.FailedItem) r5
                        cn.ever.cloud.android.entity.TaskItem r12 = new cn.ever.cloud.android.entity.TaskItem
                        java.lang.String r13 = r3.getGroupKey()
                        java.lang.String r14 = r5.getItemKey()
                        r15 = 4
                        java.lang.Integer r16 = r5.getErrCode()
                        java.lang.String r17 = r5.getErrMsg()
                        r18 = 0
                        r12.<init>(r13, r14, r15, r16, r17, r18)
                        r11.add(r12)
                        goto L86
                    Lae:
                        r12 = 0
                        cn.ever.cloud.android.entity.Task r6 = new cn.ever.cloud.android.entity.Task
                        r13 = r12
                        r6.<init>(r7, r8, r9, r10, r11, r12, r13)
                        r0.label = r1
                        java.lang.Object r0 = r4.emit(r6, r0)
                        if (r0 != r2) goto L28
                        return r2
                    Lbe:
                        cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$$inlined$map$1$2$1 r0 = new cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$$inlined$map$1$2$1
                        r0.<init>(r5)
                        goto L18
                    Lc5:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Task> flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector, this), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }
        };
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$1", f = "UploadApiImpl.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.UploadApiImpl$getTaskState$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super UploadGroupEvent>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $taskKey;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation continuation) {
            super(2, continuation);
            this.$taskKey = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            AnonymousClass1 anonymousClass1 = UploadApiImpl.this.new AnonymousClass1(this.$taskKey, completion);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super UploadGroupEvent> flowCollector, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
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
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                UploadApiImpl uploadApiImpl = UploadApiImpl.this;
                boolean zTriggerTaskGroupEvent = uploadApiImpl.taskService.triggerTaskGroupEvent(uploadApiImpl.kind, this.$taskKey);
                LogHelper logHelper = LogHelper.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getTaskState triggered = ");
                sb.append(zTriggerTaskGroupEvent);
                sb.append(", taskKey: ");
                sb.append(this.$taskKey);
                logHelper.i("UploadApi", StringBuilderCache.release(sb));
                if (!zTriggerTaskGroupEvent) {
                    UploadGroupEvent uploadGroupEvent = new UploadGroupEvent(-1L, this.$taskKey, new ItemProgress(0L, 0L), UploadApiImpl.this.kind, TaskState.Waiting, 0, 0, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
                    this.label = 1;
                    if (flowCollector.emit(uploadGroupEvent, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.UploadApiImpl$retry$2", f = "UploadApiImpl.kt", i = {}, l = {134, 136}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.UploadApiImpl$retry$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2426912 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public final /* synthetic */ List $assetIds;
        public final /* synthetic */ String $taskKey;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2426912(List list, String str, Continuation continuation) {
            super(1, continuation);
            this.$assetIds = list;
            this.$taskKey = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return UploadApiImpl.this.new C2426912(this.$assetIds, this.$taskKey, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                List list = this.$assetIds;
                if (list != null && !list.isEmpty()) {
                    UploadApiImpl uploadApiImpl = UploadApiImpl.this;
                    TaskService taskService = uploadApiImpl.taskService;
                    int i2 = uploadApiImpl.kind;
                    String str = this.$taskKey;
                    List<String> list2 = this.$assetIds;
                    this.label = 2;
                    if (taskService.retryItems(i2, str, list2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    UploadApiImpl uploadApiImpl2 = UploadApiImpl.this;
                    TaskService taskService2 = uploadApiImpl2.taskService;
                    int i3 = uploadApiImpl2.kind;
                    String str2 = this.$taskKey;
                    this.label = 1;
                    if (taskService2.retryByGroupKey(i3, str2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    public UploadApiImpl(UploadService uploadService, TaskService taskService) {
        Intrinsics.checkNotNullParameter(uploadService, "uploadService");
        Intrinsics.checkNotNullParameter(taskService, "taskService");
        this.uploadService = uploadService;
        this.taskService = taskService;
        this.kind = 1;
    }

    @Override // cn.ever.cloud.android.api.UploadApi
    public Object cancel(String str, Continuation<? super Unit> continuation) throws BizException {
        Object objCheckException = BizExceptionKt.checkException(new AnonymousClass2(str, null), continuation);
        if (objCheckException == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objCheckException;
        }
        return Unit.INSTANCE;
    }

    @Override // cn.ever.cloud.android.api.UploadApi
    public Object pause(String str, Continuation<? super Unit> continuation) throws BizException {
        Object objCheckException = BizExceptionKt.checkException(new C2426872(str, null), continuation);
        if (objCheckException == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objCheckException;
        }
        return Unit.INSTANCE;
    }

    @Override // cn.ever.cloud.android.api.UploadApi
    public Object pauseAll(Integer num, Continuation<? super Unit> continuation) throws BizException {
        Object objCheckException = BizExceptionKt.checkException(new C2426882(num, null), continuation);
        if (objCheckException == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objCheckException;
        }
        return Unit.INSTANCE;
    }

    @Override // cn.ever.cloud.android.api.UploadApi
    public Object resume(String str, Continuation<? super Unit> continuation) throws BizException {
        Object objCheckException = BizExceptionKt.checkException(new C2426892(str, null), continuation);
        if (objCheckException == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objCheckException;
        }
        return Unit.INSTANCE;
    }

    @Override // cn.ever.cloud.android.api.UploadApi
    public Object resumeAll(Integer num, Continuation<? super Unit> continuation) throws BizException {
        Object objCheckException = BizExceptionKt.checkException(new C2426902(num, null), continuation);
        if (objCheckException == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objCheckException;
        }
        return Unit.INSTANCE;
    }

    @Override // cn.ever.cloud.android.api.UploadApi
    public Flow<TaskItem> getItemState(final String taskKey, final String assetId) {
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        final SharedFlow sharedFlowOnSubscription = FlowKt.onSubscription(this.uploadService.itemEvent(), new C2426862(taskKey, assetId, null));
        final Flow<TaskItem> flow = new Flow<TaskItem>() { // from class: cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$map$2

            /* renamed from: cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$map$2$2, reason: invalid class name */
            public static final class AnonymousClass2 implements FlowCollector<UploadItemEvent> {
                public final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                public final /* synthetic */ UploadApiImpl$getItemState$$inlined$map$2 this$0;

                @DebugMetadata(c = "cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$map$2$2", f = "UploadApiImpl.kt", i = {}, l = {135}, m = "emit", n = {}, s = {})
                /* renamed from: cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$map$2$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
                    public Object L$2;
                    public Object L$3;
                    public Object L$4;
                    public Object L$5;
                    public Object L$6;
                    public Object L$7;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, UploadApiImpl$getItemState$$inlined$map$2 uploadApiImpl$getItemState$$inlined$map$2) {
                    this.$this_unsafeFlow$inlined = flowCollector;
                    this.this$0 = uploadApiImpl$getItemState$$inlined$map$2;
                }

                /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public java.lang.Object emit(cn.ever.cloud.android.services.upload.UploadItemEvent r13, kotlin.coroutines.Continuation r14) {
                    /*
                        r12 = this;
                        boolean r0 = r14 instanceof cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$map$2.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L72
                        r3 = r14
                        cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$map$2$2$1 r3 = (cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$map$2.AnonymousClass2.AnonymousClass1) r3
                        int r2 = r3.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L72
                        int r2 = r2 - r1
                        r3.label = r2
                    L12:
                        java.lang.Object r1 = r3.result
                        java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r3.label
                        r4 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r4) goto L78
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r1 = r12.$this_unsafeFlow$inlined
                        cn.ever.cloud.android.services.upload.UploadItemEvent r13 = (cn.ever.cloud.android.services.upload.UploadItemEvent) r13
                        cn.ever.cloud.android.entity.TaskItem r5 = new cn.ever.cloud.android.entity.TaskItem
                        java.lang.String r0 = r13.getGroupKey()
                        java.lang.String r6 = cn.ever.cloud.utils.KotlinExtKt.getOrDefault(r0)
                        java.lang.String r7 = r13.getItemKey()
                        cn.ever.cloud.android.services.task.entity.TaskState r0 = r13.getState()
                        int r8 = cn.ever.cloud.android.entity.TaskItemKt.toState(r0)
                        cn.ever.cloud.android.services.upload.UploadEventBag r0 = r13.getEventBag()
                        cn.ever.cloud.utils.error.EpError r0 = r0.getError()
                        r10 = 0
                        if (r0 == 0) goto L70
                        int r0 = r0.getCode()
                        java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
                    L55:
                        cn.ever.cloud.android.services.upload.UploadEventBag r0 = r13.getEventBag()
                        cn.ever.cloud.utils.error.EpError r0 = r0.getError()
                        if (r0 == 0) goto L63
                        java.lang.String r10 = r0.getHumanMessage()
                    L63:
                        r11 = 0
                        r5.<init>(r6, r7, r8, r9, r10, r11)
                        r3.label = r4
                        java.lang.Object r0 = r1.emit(r5, r3)
                        if (r0 != r2) goto L22
                        return r2
                    L70:
                        r9 = r10
                        goto L55
                    L72:
                        cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$map$2$2$1 r3 = new cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$map$2$2$1
                        r3.<init>(r14)
                        goto L12
                    L78:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super TaskItem> flowCollector, Continuation continuation) {
                Object objCollect = sharedFlowOnSubscription.collect(new AnonymousClass2(flowCollector, this), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }
        };
        return new Flow<TaskItem>() { // from class: cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$filter$1

            /* renamed from: cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$filter$1$2, reason: invalid class name */
            public static final class AnonymousClass2 implements FlowCollector<TaskItem> {
                public final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                public final /* synthetic */ UploadApiImpl$getItemState$$inlined$filter$1 this$0;

                @DebugMetadata(c = "cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$filter$1$2", f = "UploadApiImpl.kt", i = {}, l = {135}, m = "emit", n = {}, s = {})
                /* renamed from: cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$filter$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
                    public Object L$2;
                    public Object L$3;
                    public Object L$4;
                    public Object L$5;
                    public Object L$6;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, UploadApiImpl$getItemState$$inlined$filter$1 uploadApiImpl$getItemState$$inlined$filter$1) {
                    this.$this_unsafeFlow$inlined = flowCollector;
                    this.this$0 = uploadApiImpl$getItemState$$inlined$filter$1;
                }

                /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public java.lang.Object emit(cn.ever.cloud.android.entity.TaskItem r8, kotlin.coroutines.Continuation r9) {
                    /*
                        r7 = this;
                        boolean r0 = r9 instanceof cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L5f
                        r4 = r9
                        cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$filter$1$2$1 r4 = (cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r4
                        int r2 = r4.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L5f
                        int r2 = r2 - r1
                        r4.label = r2
                    L12:
                        java.lang.Object r1 = r4.result
                        java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r4.label
                        r5 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r5) goto L65
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r2 = r7.$this_unsafeFlow$inlined
                        r6 = r8
                        cn.ever.cloud.android.entity.TaskItem r6 = (cn.ever.cloud.android.entity.TaskItem) r6
                        cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$filter$1 r0 = r7.this$0
                        java.lang.String r1 = r2
                        java.lang.String r0 = r6.getTaskKey()
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L5d
                        cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$filter$1 r0 = r7.this$0
                        java.lang.String r1 = r3
                        java.lang.String r0 = r6.getAssetId()
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L5d
                        r0 = 1
                    L4a:
                        java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L6d
                        r4.label = r5
                        java.lang.Object r0 = r2.emit(r8, r4)
                        if (r0 != r3) goto L22
                        return r3
                    L5d:
                        r0 = 0
                        goto L4a
                    L5f:
                        cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$filter$1$2$1 r4 = new cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$filter$1$2$1
                        r4.<init>(r9)
                        goto L12
                    L65:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    L6d:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.api.impl.UploadApiImpl$getItemState$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super TaskItem> flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector, this), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }
        };
    }

    @Override // cn.ever.cloud.android.api.UploadApi
    public Object retry(String str, List<String> list, Continuation<? super Unit> continuation) throws BizException {
        Object objCheckException = BizExceptionKt.checkException(new C2426912(list, str, null), continuation);
        if (objCheckException == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objCheckException;
        }
        return Unit.INSTANCE;
    }
}
