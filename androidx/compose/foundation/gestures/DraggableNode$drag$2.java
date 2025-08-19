package androidx.compose.foundation.gestures;

import X.C371190EaA;
import X.InterfaceC371210EaC;
import X.InterfaceC371220EaD;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "androidx.compose.foundation.gestures.DraggableNode$drag$2", f = "Draggable.kt", i = {}, l = {322}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DraggableNode$drag$2 extends SuspendLambda implements Function2<InterfaceC371210EaC, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<InterfaceC371220EaD, Continuation<? super Unit>, Object> $block;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ DraggableNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DraggableNode$drag$2(DraggableNode draggableNode, Function2<? super InterfaceC371220EaD, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super DraggableNode$drag$2> continuation) {
        super(2, continuation);
        this.this$0 = draggableNode;
        this.$block = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DraggableNode$drag$2 draggableNode$drag$2 = new DraggableNode$drag$2(this.this$0, this.$block, continuation);
        draggableNode$drag$2.L$0 = obj;
        return draggableNode$drag$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC371210EaC interfaceC371210EaC, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(interfaceC371210EaC, continuation)).invokeSuspend(Unit.INSTANCE);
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
            InterfaceC371210EaC interfaceC371210EaC = (InterfaceC371210EaC) this.L$0;
            DraggableNode draggableNode = this.this$0;
            draggableNode.F = interfaceC371210EaC;
            Function2<InterfaceC371220EaD, Continuation<? super Unit>, Object> function2 = this.$block;
            C371190EaA c371190EaA = draggableNode.G;
            this.label = 1;
            if (function2.invoke(c371190EaA, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
