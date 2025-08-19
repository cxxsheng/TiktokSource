package com.bytedance.android.ec.core.arch.state;

import X.C374050Eem;
import X.InterfaceC374030Eek;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.android.ec.core.arch.state.CoroutinesStateStore$flushQueuesOnce$2$1", f = "CoroutinesStateStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class CoroutinesStateStore$flushQueuesOnce$2$1 extends SuspendLambda implements Function2<Function1<InterfaceC374030Eek, InterfaceC374030Eek>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C374050Eem<InterfaceC374030Eek> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutinesStateStore$flushQueuesOnce$2$1(C374050Eem<InterfaceC374030Eek> c374050Eem, Continuation<? super CoroutinesStateStore$flushQueuesOnce$2$1> continuation) {
        super(2, continuation);
        this.this$0 = c374050Eem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CoroutinesStateStore$flushQueuesOnce$2$1 coroutinesStateStore$flushQueuesOnce$2$1 = new CoroutinesStateStore$flushQueuesOnce$2$1(this.this$0, continuation);
        coroutinesStateStore$flushQueuesOnce$2$1.L$0 = obj;
        return coroutinesStateStore$flushQueuesOnce$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Function1<InterfaceC374030Eek, InterfaceC374030Eek> function1, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(function1, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            S s = (S) ((Function1) this.L$0).invoke(this.this$0.LJFF);
            if (!Intrinsics.areEqual(s, this.this$0.LJFF)) {
                C374050Eem<InterfaceC374030Eek> c374050Eem = this.this$0;
                c374050Eem.getClass();
                Intrinsics.checkNotNullParameter(s, "<set-?>");
                c374050Eem.LJFF = s;
                this.this$0.LJ.postValue(s);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
