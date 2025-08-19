package cn.ever.cloud.sdk.api;

import androidx.core.view.MotionEventCompat;
import cn.ever.cloud.android.component.SdkComponent;
import cn.ever.cloud.android.entity.Task;
import cn.ever.cloud.android.entity.TaskItem;
import cn.ever.cloud.android.entity.TaskReq;
import cn.ever.cloud.sdk.entity.EcTask;
import cn.ever.cloud.sdk.entity.EcTaskItem;
import cn.ever.cloud.sdk.entity.EcTaskReq;
import cn.ever.cloud.sdk.entity.Result;
import cn.ever.cloud.sdk.mapper.MapperKt;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes6.dex */
public final class DownloadApi {
    public SdkComponent component;

    public final void setComponent$sdk_douyin_release(SdkComponent sdkComponent) {
        Intrinsics.checkNotNullParameter(sdkComponent, "sdkComponent");
        this.component = sdkComponent;
    }

    public DownloadApi(SdkComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.component = component;
    }

    public final Flow<EcTask> getTaskState(String taskKey) {
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        final Flow<Task> taskState = this.component.downloadApi().getTaskState(taskKey);
        return new Flow<EcTask>() { // from class: cn.ever.cloud.sdk.api.DownloadApi$getTaskState$$inlined$map$1

            /* renamed from: cn.ever.cloud.sdk.api.DownloadApi$getTaskState$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2 implements FlowCollector<Task> {
                public final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                public final /* synthetic */ DownloadApi$getTaskState$$inlined$map$1 this$0;

                @DebugMetadata(c = "cn.ever.cloud.sdk.api.DownloadApi$getTaskState$$inlined$map$1$2", f = "DownloadApi.kt", i = {}, l = {135}, m = "emit", n = {}, s = {})
                /* renamed from: cn.ever.cloud.sdk.api.DownloadApi$getTaskState$$inlined$map$1$2$1, reason: invalid class name */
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

                public AnonymousClass2(FlowCollector flowCollector, DownloadApi$getTaskState$$inlined$map$1 downloadApi$getTaskState$$inlined$map$1) {
                    this.$this_unsafeFlow$inlined = flowCollector;
                    this.this$0 = downloadApi$getTaskState$$inlined$map$1;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public java.lang.Object emit(cn.ever.cloud.android.entity.Task r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof cn.ever.cloud.sdk.api.DownloadApi$getTaskState$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L39
                        r4 = r7
                        cn.ever.cloud.sdk.api.DownloadApi$getTaskState$$inlined$map$1$2$1 r4 = (cn.ever.cloud.sdk.api.DownloadApi$getTaskState$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                        int r2 = r4.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L39
                        int r2 = r2 - r1
                        r4.label = r2
                    L12:
                        java.lang.Object r1 = r4.result
                        java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r4.label
                        r2 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r2) goto L3f
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r1 = r5.$this_unsafeFlow$inlined
                        cn.ever.cloud.android.entity.Task r6 = (cn.ever.cloud.android.entity.Task) r6
                        cn.ever.cloud.sdk.entity.EcTask r0 = cn.ever.cloud.sdk.mapper.MapperKt.toEcTask(r6)
                        r4.label = r2
                        java.lang.Object r0 = r1.emit(r0, r4)
                        if (r0 != r3) goto L22
                        return r3
                    L39:
                        cn.ever.cloud.sdk.api.DownloadApi$getTaskState$$inlined$map$1$2$1 r4 = new cn.ever.cloud.sdk.api.DownloadApi$getTaskState$$inlined$map$1$2$1
                        r4.<init>(r7)
                        goto L12
                    L3f:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.sdk.api.DownloadApi$getTaskState$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super EcTask> flowCollector, Continuation continuation) {
                Object objCollect = taskState.collect(new AnonymousClass2(flowCollector, this), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }
        };
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.api.DownloadApi$cancel$2", f = "DownloadApi.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.api.DownloadApi$cancel$2, reason: invalid class name */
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
            return DownloadApi.this.new AnonymousClass2(this.$taskKey, completion);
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
                cn.ever.cloud.android.api.DownloadApi downloadApi = DownloadApi.this.component.downloadApi();
                String str = this.$taskKey;
                this.label = 1;
                if (downloadApi.cancel(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.api.DownloadApi$download$2", f = "DownloadApi.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_4}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.api.DownloadApi$download$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2427292 extends SuspendLambda implements Function1<Continuation<? super Pair<? extends String, ? extends List<? extends String>>>, Object> {
        public final /* synthetic */ EcTaskReq $downloadReq;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2427292(EcTaskReq ecTaskReq, Continuation continuation) {
            super(1, continuation);
            this.$downloadReq = ecTaskReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return DownloadApi.this.new C2427292(this.$downloadReq, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Pair<? extends String, ? extends List<? extends String>>> continuation) {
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
                cn.ever.cloud.android.api.DownloadApi downloadApi = DownloadApi.this.component.downloadApi();
                TaskReq taskReq = MapperKt.toTaskReq(this.$downloadReq);
                this.label = 1;
                obj = downloadApi.download(taskReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.api.DownloadApi$pauseAll$2", f = "DownloadApi.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.api.DownloadApi$pauseAll$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2427302 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public final /* synthetic */ int $reason;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2427302(int i, Continuation continuation) {
            super(1, continuation);
            this.$reason = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return DownloadApi.this.new C2427302(this.$reason, completion);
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
                cn.ever.cloud.android.api.DownloadApi downloadApi = DownloadApi.this.component.downloadApi();
                Integer numBoxInt = Boxing.boxInt(this.$reason);
                this.label = 1;
                if (downloadApi.pauseAll(numBoxInt, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.api.DownloadApi$resumeAll$2", f = "DownloadApi.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.api.DownloadApi$resumeAll$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2427312 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public final /* synthetic */ int $reason;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2427312(int i, Continuation continuation) {
            super(1, continuation);
            this.$reason = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return DownloadApi.this.new C2427312(this.$reason, completion);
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
                cn.ever.cloud.android.api.DownloadApi downloadApi = DownloadApi.this.component.downloadApi();
                Integer numBoxInt = Boxing.boxInt(this.$reason);
                this.label = 1;
                if (downloadApi.resumeAll(numBoxInt, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final Object cancel(String str, Continuation<? super Result<Unit>> continuation) {
        return MapperKt.checkException(new AnonymousClass2(str, null), continuation);
    }

    public final Object download(EcTaskReq ecTaskReq, Continuation<? super Result<Pair<String, List<String>>>> continuation) {
        return MapperKt.checkException(new C2427292(ecTaskReq, null), continuation);
    }

    public final Object pauseAll(int i, Continuation<? super Result<Unit>> continuation) {
        return MapperKt.checkException(new C2427302(i, null), continuation);
    }

    public final Object resumeAll(int i, Continuation<? super Result<Unit>> continuation) {
        return MapperKt.checkException(new C2427312(i, null), continuation);
    }

    public final Flow<EcTaskItem> getItemState(String taskKey, String assetId) {
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        final Flow<TaskItem> itemState = this.component.downloadApi().getItemState(taskKey, assetId);
        return new Flow<EcTaskItem>() { // from class: cn.ever.cloud.sdk.api.DownloadApi$getItemState$$inlined$map$1

            /* renamed from: cn.ever.cloud.sdk.api.DownloadApi$getItemState$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2 implements FlowCollector<TaskItem> {
                public final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                public final /* synthetic */ DownloadApi$getItemState$$inlined$map$1 this$0;

                @DebugMetadata(c = "cn.ever.cloud.sdk.api.DownloadApi$getItemState$$inlined$map$1$2", f = "DownloadApi.kt", i = {}, l = {135}, m = "emit", n = {}, s = {})
                /* renamed from: cn.ever.cloud.sdk.api.DownloadApi$getItemState$$inlined$map$1$2$1, reason: invalid class name */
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

                public AnonymousClass2(FlowCollector flowCollector, DownloadApi$getItemState$$inlined$map$1 downloadApi$getItemState$$inlined$map$1) {
                    this.$this_unsafeFlow$inlined = flowCollector;
                    this.this$0 = downloadApi$getItemState$$inlined$map$1;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public java.lang.Object emit(cn.ever.cloud.android.entity.TaskItem r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof cn.ever.cloud.sdk.api.DownloadApi$getItemState$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L39
                        r4 = r7
                        cn.ever.cloud.sdk.api.DownloadApi$getItemState$$inlined$map$1$2$1 r4 = (cn.ever.cloud.sdk.api.DownloadApi$getItemState$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                        int r2 = r4.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L39
                        int r2 = r2 - r1
                        r4.label = r2
                    L12:
                        java.lang.Object r1 = r4.result
                        java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r4.label
                        r2 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r2) goto L3f
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r1 = r5.$this_unsafeFlow$inlined
                        cn.ever.cloud.android.entity.TaskItem r6 = (cn.ever.cloud.android.entity.TaskItem) r6
                        cn.ever.cloud.sdk.entity.EcTaskItem r0 = cn.ever.cloud.sdk.mapper.MapperKt.toEcTaskItem(r6)
                        r4.label = r2
                        java.lang.Object r0 = r1.emit(r0, r4)
                        if (r0 != r3) goto L22
                        return r3
                    L39:
                        cn.ever.cloud.sdk.api.DownloadApi$getItemState$$inlined$map$1$2$1 r4 = new cn.ever.cloud.sdk.api.DownloadApi$getItemState$$inlined$map$1$2$1
                        r4.<init>(r7)
                        goto L12
                    L3f:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.sdk.api.DownloadApi$getItemState$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super EcTaskItem> flowCollector, Continuation continuation) {
                Object objCollect = itemState.collect(new AnonymousClass2(flowCollector, this), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }
        };
    }
}
