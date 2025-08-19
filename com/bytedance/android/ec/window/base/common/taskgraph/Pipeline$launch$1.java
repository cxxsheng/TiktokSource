package com.bytedance.android.ec.window.base.common.taskgraph;

import X.C1G3B;
import X.C1G3E;
import X.C1G3O;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.ec.window.base.common.taskgraph.Pipeline$launch$1", f = "Pipeline.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class Pipeline$launch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Object $s;
    public final /* synthetic */ C1G3E<Object, Object> $sourceNode;
    public int label;
    public final /* synthetic */ C1G3B<Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Pipeline$launch$1(C1G3E<Object, Object> c1g3e, Object obj, C1G3B<Object> c1g3b, Continuation<? super Pipeline$launch$1> continuation) {
        super(2, continuation);
        this.$sourceNode = c1g3e;
        this.$s = obj;
        this.this$0 = c1g3b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Pipeline$launch$1(this.$sourceNode, this.$s, this.this$0, continuation);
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
            C1G3E<Object, Object> c1g3e = this.$sourceNode;
            Object obj2 = this.$s;
            C1G3O c1g3o = this.this$0.LIZ;
            this.label = 1;
            if (c1g3e.LIZ(null, obj2, c1g3o, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
