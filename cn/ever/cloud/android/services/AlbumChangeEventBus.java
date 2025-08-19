package cn.ever.cloud.android.services;

import cn.ever.cloud.android.coroutine.SdkScope;
import cn.ever.cloud.android.entity.AlbumChange;
import cn.ever.cloud.utils.LogHelper;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes6.dex */
public final class AlbumChangeEventBus {
    public static final Companion Companion = new Companion();
    public final MutableSharedFlow<AlbumChange> albumChangeEvent;
    public final SdkScope scope;

    public static final class Companion {
    }

    public final Flow<AlbumChange> albumChanges() {
        return FlowKt.asSharedFlow(this.albumChangeEvent);
    }

    public AlbumChangeEventBus(SdkScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
        this.albumChangeEvent = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    }

    public final void notifyAlbums(AlbumChange change) {
        Intrinsics.checkNotNullParameter(change, "change");
        SdkScope sdkScope = this.scope;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(change, null);
        CoroutineContext coroutineContext = sdkScope.coroutineContext;
        sdkScope.launch(coroutineContext.plus(SupervisorKt.SupervisorJob(JobKt.getJob(coroutineContext))), anonymousClass1);
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.AlbumChangeEventBus$notifyAlbums$1", f = "AlbumChangeEventBus.kt", i = {}, l = {26}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.services.AlbumChangeEventBus$notifyAlbums$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ AlbumChange $change;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AlbumChange albumChange, Continuation continuation) {
            super(2, continuation);
            this.$change = albumChange;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumChangeEventBus.this.new AnonymousClass1(this.$change, completion);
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
                MutableSharedFlow<AlbumChange> mutableSharedFlow = AlbumChangeEventBus.this.albumChangeEvent;
                AlbumChange albumChange = this.$change;
                this.label = 1;
                if (mutableSharedFlow.emit(albumChange, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            LogHelper logHelper = LogHelper.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notify albums -> upsert: ");
            sb.append(this.$change.getUpsert().size());
            sb.append(", deleted: ");
            sb.append(this.$change.getDeleted().size());
            logHelper.i("AlbumChangeEventBus", StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
    }
}
