package androidx.compose.foundation.lazy.grid;

import X.C0F18;
import X.C0F2N;
import X.C387270F0g;
import X.InterfaceC371550Eak;
import X.InterfaceC385850Exo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "androidx.compose.foundation.lazy.grid.LazyGridState$scrollToItem$2", f = "LazyGridState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LazyGridState$scrollToItem$2 extends SuspendLambda implements Function2<InterfaceC371550Eak, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $index;
    public final /* synthetic */ int $scrollOffset;
    public int label;
    public final /* synthetic */ LazyGridState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyGridState$scrollToItem$2(LazyGridState lazyGridState, int i, int i2, Continuation<? super LazyGridState$scrollToItem$2> continuation) {
        super(2, continuation);
        this.this$0 = lazyGridState;
        this.$index = i;
        this.$scrollOffset = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LazyGridState$scrollToItem$2(this.this$0, this.$index, this.$scrollOffset, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC371550Eak interfaceC371550Eak, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(interfaceC371550Eak, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LazyGridState lazyGridState = this.this$0;
            int i = this.$index;
            int i2 = this.$scrollOffset;
            C387270F0g c387270F0g = lazyGridState.LIZ;
            c387270F0g.LIZ(i, i2);
            c387270F0g.LIZLLL = null;
            C0F18 c0f18 = lazyGridState.LJIILLIIL;
            c0f18.LIZ.clear();
            c0f18.LIZIZ = C0F2N.LIZ;
            c0f18.LIZJ = -1;
            InterfaceC385850Exo interfaceC385850Exo = lazyGridState.LJIIL;
            if (interfaceC385850Exo != null) {
                interfaceC385850Exo.LJFF();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
