package cn.ever.cloud.android.api.impl;

import cn.ever.cloud.android.api.SyncApi;
import cn.ever.cloud.android.exception.BizException;
import cn.ever.cloud.android.exception.BizExceptionKt;
import cn.ever.cloud.android.services.SyncService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SyncApiImpl implements SyncApi {
    public final SyncService syncService;

    public SyncApiImpl(SyncService syncService) {
        Intrinsics.checkNotNullParameter(syncService, "syncService");
        this.syncService = syncService;
    }

    @Override // cn.ever.cloud.android.api.SyncApi
    public Object triggerSync(Continuation<? super Unit> continuation) throws BizException {
        Object objCheckException = BizExceptionKt.checkException(new AnonymousClass2(null), continuation);
        if (objCheckException == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objCheckException;
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.SyncApiImpl$triggerSync$2", f = "SyncApiImpl.kt", i = {}, l = {14}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.SyncApiImpl$triggerSync$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return SyncApiImpl.this.new AnonymousClass2(completion);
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
                SyncService syncService = SyncApiImpl.this.syncService;
                this.label = 1;
                if (syncService.pull(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }
}
