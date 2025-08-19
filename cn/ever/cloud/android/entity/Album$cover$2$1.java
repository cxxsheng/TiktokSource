package cn.ever.cloud.android.entity;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "cn.ever.cloud.android.entity.Album$cover$2$1", f = "Album.kt", i = {}, l = {21}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class Album$cover$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Asset>, Object> {
    public int label;
    public final /* synthetic */ ALambdaS844S0100000_13 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Album$cover$2$1(ALambdaS844S0100000_13 aLambdaS844S0100000_13, Continuation continuation) {
        super(2, continuation);
        this.this$0 = aLambdaS844S0100000_13;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new Album$cover$2$1(this.this$0, completion);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Asset> continuation) {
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
            Function2<Long, Continuation<? super Asset>, Object> getCoverClosure = ((Album) this.this$0.l0).getGetCoverClosure();
            Long coverLink = ((Album) this.this$0.l0).getCoverLink();
            this.label = 1;
            obj = getCoverClosure.invoke(coverLink, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
