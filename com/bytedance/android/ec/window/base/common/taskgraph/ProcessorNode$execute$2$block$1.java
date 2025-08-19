package com.bytedance.android.ec.window.base.common.taskgraph;

import X.C1G3D;
import X.C1G3F;
import X.C1G3G;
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

@DebugMetadata(c = "com.bytedance.android.ec.window.base.common.taskgraph.ProcessorNode$execute$2$block$1", f = "ProcessorNode.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ProcessorNode$execute$2$block$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1G3F<Object, ?> $nextNode;
    public final /* synthetic */ C1G3O $nodeContextMgr;
    public final /* synthetic */ C1G3D<Object, Object> $parentNode;
    public final /* synthetic */ Object $t;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessorNode$execute$2$block$1(C1G3O c1g3o, C1G3D<Object, Object> c1g3d, C1G3F<Object, ?> c1g3f, Object obj, Continuation<? super ProcessorNode$execute$2$block$1> continuation) {
        super(2, continuation);
        this.$nodeContextMgr = c1g3o;
        this.$parentNode = c1g3d;
        this.$nextNode = c1g3f;
        this.$t = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProcessorNode$execute$2$block$1(this.$nodeContextMgr, this.$parentNode, this.$nextNode, this.$t, continuation);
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
            this.$nodeContextMgr.LIZIZ(this.$parentNode, this.$nextNode);
            C1G3F<Object, ?> c1g3f = this.$nextNode;
            C1G3D<Object, Object> c1g3d = this.$parentNode;
            Object obj2 = this.$t;
            C1G3O c1g3o = this.$nodeContextMgr;
            this.label = 1;
            if (c1g3f.LIZ(c1g3d, obj2, c1g3o, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C1G3F<?, ?> c1g3f2 = this.$nextNode;
        if (c1g3f2 instanceof C1G3G) {
            this.$nodeContextMgr.LIZ(this.$parentNode, c1g3f2);
        }
        return Unit.INSTANCE;
    }
}
