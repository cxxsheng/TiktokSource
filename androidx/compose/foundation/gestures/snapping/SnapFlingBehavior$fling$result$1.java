package androidx.compose.foundation.gestures.snapping;

import X.C373210EdQ;
import X.C386420Eyj;
import X.C386440Eyl;
import X.C386540Eyv;
import X.InterfaceC371550Eak;
import X.InterfaceC386000Ey3;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1", f = "SnapFlingBehavior.kt", i = {0}, l = {174, 187}, m = "invokeSuspend", n = {"remainingScrollOffset"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class SnapFlingBehavior$fling$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C386540Eyv<Float, C373210EdQ>>, Object> {
    public final /* synthetic */ float $initialVelocity;
    public final /* synthetic */ Function1<Float, Unit> $onRemainingScrollOffsetUpdate;
    public final /* synthetic */ InterfaceC371550Eak $this_fling;
    public Object L$0;
    public int label;
    public final /* synthetic */ SnapFlingBehavior this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SnapFlingBehavior$fling$result$1(SnapFlingBehavior snapFlingBehavior, float f, Function1<? super Float, Unit> function1, InterfaceC371550Eak interfaceC371550Eak, Continuation<? super SnapFlingBehavior$fling$result$1> continuation) {
        super(2, continuation);
        this.this$0 = snapFlingBehavior;
        this.$initialVelocity = f;
        this.$onRemainingScrollOffsetUpdate = function1;
        this.$this_fling = interfaceC371550Eak;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SnapFlingBehavior$fling$result$1(this.this$0, this.$initialVelocity, this.$onRemainingScrollOffsetUpdate, this.$this_fling, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C386540Eyv<Float, C373210EdQ>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.FloatRef floatRef;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            floatRef = (Ref.FloatRef) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            float fAbs = Math.abs(this.this$0.LIZ.LIZ(this.$initialVelocity)) * Math.signum(this.$initialVelocity);
            floatRef = new Ref.FloatRef();
            floatRef.element = fAbs;
            this.$onRemainingScrollOffsetUpdate.invoke(Boxing.boxFloat(fAbs));
            SnapFlingBehavior snapFlingBehavior = this.this$0;
            InterfaceC371550Eak interfaceC371550Eak = this.$this_fling;
            float f = floatRef.element;
            float f2 = this.$initialVelocity;
            ALambdaS477S0200000_4 aLambdaS477S0200000_4 = new ALambdaS477S0200000_4(floatRef, (Ref.FloatRef) this.$onRemainingScrollOffsetUpdate, (Function1<? super Float, Unit>) 1);
            this.L$0 = floatRef;
            this.label = 1;
            obj = snapFlingBehavior.LIZLLL(interfaceC371550Eak, f, f2, aLambdaS477S0200000_4, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C386420Eyj c386420Eyj = (C386420Eyj) obj;
        float fLIZIZ = this.this$0.LIZ.LIZIZ(((Number) c386420Eyj.LJI()).floatValue());
        floatRef.element = fLIZIZ;
        InterfaceC371550Eak interfaceC371550Eak2 = this.$this_fling;
        C386420Eyj c386420EyjLIZIZ = C386440Eyl.LIZIZ(c386420Eyj, 0.0f, 0.0f, 30);
        InterfaceC386000Ey3<Float> interfaceC386000Ey3 = this.this$0.LIZLLL;
        ALambdaS477S0200000_4 aLambdaS477S0200000_42 = new ALambdaS477S0200000_4(floatRef, (Ref.FloatRef) this.$onRemainingScrollOffsetUpdate, (Function1<? super Float, Unit>) 0);
        this.L$0 = null;
        this.label = 2;
        obj = SnapFlingBehaviorKt.LIZIZ(interfaceC371550Eak2, fLIZIZ, fLIZIZ, c386420EyjLIZIZ, interfaceC386000Ey3, aLambdaS477S0200000_42, this);
        if (obj != coroutine_suspended) {
            return obj;
        }
        return coroutine_suspended;
    }
}
