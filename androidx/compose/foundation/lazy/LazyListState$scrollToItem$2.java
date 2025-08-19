package androidx.compose.foundation.lazy;

import X.C0F0P;
import X.C0F2N;
import X.C387350F0o;
import X.InterfaceC371550Eak;
import X.InterfaceC385850Exo;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "androidx.compose.foundation.lazy.LazyListState$scrollToItem$2", f = "LazyListState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LazyListState$scrollToItem$2 extends SuspendLambda implements Function2<InterfaceC371550Eak, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $index;
    public final /* synthetic */ int $scrollOffset;
    public int label;
    public final /* synthetic */ LazyListState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyListState$scrollToItem$2(LazyListState lazyListState, int i, int i2, Continuation<? super LazyListState$scrollToItem$2> continuation) {
        super(2, continuation);
        this.this$0 = lazyListState;
        this.$index = i;
        this.$scrollOffset = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LazyListState$scrollToItem$2(this.this$0, this.$index, this.$scrollOffset, continuation);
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
            LazyListState lazyListState = this.this$0;
            int i = this.$index;
            int i2 = this.$scrollOffset;
            C0F0P c0f0p = lazyListState.LIZJ;
            c0f0p.LIZ(i, i2);
            c0f0p.LIZLLL = null;
            C387350F0o c387350F0o = lazyListState.LJIILLIIL;
            ((LinkedHashMap) c387350F0o.LIZ).clear();
            c387350F0o.LIZIZ = C0F2N.LIZ;
            c387350F0o.LIZJ = -1;
            InterfaceC385850Exo interfaceC385850Exo = lazyListState.LJIILIIL;
            if (interfaceC385850Exo != null) {
                interfaceC385850Exo.LJFF();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
