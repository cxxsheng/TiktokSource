package androidx.compose.foundation.gestures;

import X.C371620Ear;
import X.C386420Eyj;
import X.C386440Eyl;
import X.InterfaceC371550Eak;
import X.InterfaceC384990EwQ;
import androidx.compose.animation.core.SuspendAnimationKt;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS88S0400000_8;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2", f = "Scrollable.kt", i = {0, 0}, l = {965}, m = "invokeSuspend", n = {"velocityLeft", "animationState"}, s = {"L$0", "L$1"})
/* loaded from: classes54.dex */
public final class DefaultFlingBehavior$performFling$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Float>, Object> {
    public final /* synthetic */ float $initialVelocity;
    public final /* synthetic */ InterfaceC371550Eak $this_performFling;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ C371620Ear this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultFlingBehavior$performFling$2(float f, C371620Ear c371620Ear, InterfaceC371550Eak interfaceC371550Eak, Continuation<? super DefaultFlingBehavior$performFling$2> continuation) {
        super(2, continuation);
        this.$initialVelocity = f;
        this.this$0 = c371620Ear;
        this.$this_performFling = interfaceC371550Eak;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultFlingBehavior$performFling$2(this.$initialVelocity, this.this$0, this.$this_performFling, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Float> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f;
        Ref.FloatRef floatRef;
        C386420Eyj c386420EyjLIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (CancellationException unused) {
            floatRef.element = ((Number) c386420EyjLIZ.LJI()).floatValue();
        }
        if (i != 0) {
            if (i == 1) {
                c386420EyjLIZ = (C386420Eyj) this.L$1;
                floatRef = (Ref.FloatRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            if (Math.abs(this.$initialVelocity) > 1.0f) {
                floatRef = new Ref.FloatRef();
                floatRef.element = this.$initialVelocity;
                Ref.FloatRef floatRef2 = new Ref.FloatRef();
                c386420EyjLIZ = C386440Eyl.LIZ(0.0f, this.$initialVelocity, 28);
                C371620Ear c371620Ear = this.this$0;
                InterfaceC384990EwQ<Float> interfaceC384990EwQ = c371620Ear.LIZ;
                ALambdaS88S0400000_8 aLambdaS88S0400000_8 = new ALambdaS88S0400000_8(floatRef2, this.$this_performFling, floatRef, c371620Ear, 2);
                this.L$0 = floatRef;
                this.L$1 = c386420EyjLIZ;
                this.label = 1;
                if (SuspendAnimationKt.LIZJ(c386420EyjLIZ, interfaceC384990EwQ, false, aLambdaS88S0400000_8, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                f = this.$initialVelocity;
                return Boxing.boxFloat(f);
            }
        }
        f = floatRef.element;
        return Boxing.boxFloat(f);
    }
}
