package com.bytedance.android.ec.window.base.common.taskgraph;

import X.C1G3F;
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

@DebugMetadata(c = "com.bytedance.android.ec.window.base.common.taskgraph.PipelineNode$execute$2", f = "PipelineNode.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PipelineNode$execute$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {
    public final /* synthetic */ Object $input;
    public final /* synthetic */ C1G3O $nodeContextMgr;
    public int label;
    public final /* synthetic */ C1G3F<Object, Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipelineNode$execute$2(C1G3F<Object, Object> c1g3f, Object obj, C1G3O c1g3o, Continuation<? super PipelineNode$execute$2> continuation) {
        super(2, continuation);
        this.this$0 = c1g3f;
        this.$input = obj;
        this.$nodeContextMgr = c1g3o;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PipelineNode$execute$2(this.this$0, this.$input, this.$nodeContextMgr, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<Object> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return this.this$0.LIZIZ(this.$input, this.$nodeContextMgr);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
