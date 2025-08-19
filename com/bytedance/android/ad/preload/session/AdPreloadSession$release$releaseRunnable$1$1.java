package com.bytedance.android.ad.preload.session;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

@DebugMetadata(c = "com.bytedance.android.ad.preload.session.AdPreloadSession$release$releaseRunnable$1$1", f = "AdPreloadSession.kt", i = {}, l = {398}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AdPreloadSession$release$releaseRunnable$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CoroutineContext>, Object> {
    public final /* synthetic */ CoroutineContext $adPreloadSessionCoroutineContext;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdPreloadSession$release$releaseRunnable$1$1(CoroutineContext coroutineContext, Continuation<? super AdPreloadSession$release$releaseRunnable$1$1> continuation) {
        super(2, continuation);
        this.$adPreloadSessionCoroutineContext = coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdPreloadSession$release$releaseRunnable$1$1(this.$adPreloadSessionCoroutineContext, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CoroutineContext> continuation) {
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
            Job job = (Job) this.$adPreloadSessionCoroutineContext.get(Job.Key);
            if (job != null) {
                this.label = 1;
                if (JobKt.cancelAndJoin(job, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return this.$adPreloadSessionCoroutineContext.minusKey(Job.Key);
    }
}
