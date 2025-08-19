package androidx.compose.animation.core;

import X.AbstractC386260EyT;
import X.C386210EyO;
import X.C386420Eyj;
import X.C386470Eyo;
import X.InterfaceC386460Eyn;
import androidx.compose.animation.core.AnimationEndReason;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS88S0400000_8;
import kotlin.jvm.internal.Ref;

@DebugMetadata(c = "androidx.compose.animation.core.Animatable$runAnimation$2", f = "Animatable.kt", i = {0, 0}, l = {312}, m = "invokeSuspend", n = {"endState", "clampingNeeded"}, s = {"L$0", "L$1"})
/* loaded from: classes54.dex */
public final class Animatable$runAnimation$2 extends SuspendLambda implements Function1<Continuation<? super C386470Eyo<Object, AbstractC386260EyT>>, Object> {
    public final /* synthetic */ InterfaceC386460Eyn<Object, AbstractC386260EyT> $animation;
    public final /* synthetic */ Function1<Animatable<Object, AbstractC386260EyT>, Unit> $block;
    public final /* synthetic */ Object $initialVelocity;
    public final /* synthetic */ long $startTime;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ Animatable<Object, AbstractC386260EyT> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Animatable$runAnimation$2(Animatable<Object, AbstractC386260EyT> animatable, Object obj, InterfaceC386460Eyn<Object, AbstractC386260EyT> interfaceC386460Eyn, long j, Function1<? super Animatable<Object, AbstractC386260EyT>, Unit> function1, Continuation<? super Animatable$runAnimation$2> continuation) {
        super(1, continuation);
        this.this$0 = animatable;
        this.$initialVelocity = obj;
        this.$animation = interfaceC386460Eyn;
        this.$startTime = j;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new Animatable$runAnimation$2(this.this$0, this.$initialVelocity, this.$animation, this.$startTime, this.$block, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super C386470Eyo<Object, AbstractC386260EyT>> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.BooleanRef booleanRef;
        final C386420Eyj c386420Eyj;
        final AnimationEndReason animationEndReason;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    booleanRef = (Ref.BooleanRef) this.L$1;
                    c386420Eyj = (C386420Eyj) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Animatable<Object, AbstractC386260EyT> animatable = this.this$0;
                animatable.LIZJ.c = (V) animatable.LIZ.LIZ().invoke(this.$initialVelocity);
                Animatable<Object, AbstractC386260EyT> animatable2 = this.this$0;
                animatable2.LJ.setValue(this.$animation.LJFF());
                this.this$0.LIZLLL.setValue(Boolean.TRUE);
                C386420Eyj<Object, V> c386420Eyj2 = this.this$0.LIZJ;
                C386420Eyj c386420Eyj3 = new C386420Eyj(c386420Eyj2.a, c386420Eyj2.getValue(), C386210EyO.LIZ(c386420Eyj2.c), c386420Eyj2.d, Long.MIN_VALUE, c386420Eyj2.f);
                booleanRef = new Ref.BooleanRef();
                InterfaceC386460Eyn<Object, AbstractC386260EyT> interfaceC386460Eyn = this.$animation;
                long j = this.$startTime;
                ALambdaS88S0400000_8 aLambdaS88S0400000_8 = new ALambdaS88S0400000_8((Animatable) this.this$0, (Animatable<Object, AbstractC386260EyT>) c386420Eyj3, (C386420Eyj<Object, AbstractC386260EyT>) this.$block, (Function1<? super Animatable<Object, AbstractC386260EyT>, Unit>) booleanRef, (Ref.BooleanRef) 0);
                this.L$0 = c386420Eyj3;
                this.L$1 = booleanRef;
                this.label = 1;
                c386420Eyj = c386420Eyj3;
                if (SuspendAnimationKt.LIZ(c386420Eyj, interfaceC386460Eyn, j, aLambdaS88S0400000_8, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (booleanRef.element) {
                animationEndReason = AnimationEndReason.BoundReached;
            } else {
                animationEndReason = AnimationEndReason.Finished;
            }
            this.this$0.LIZJ();
            return new Object(c386420Eyj, animationEndReason) { // from class: X.0Eyo
                public final C386420Eyj<T, V> LIZ;
                public final AnimationEndReason LIZIZ;

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AnimationResult(endReason=");
                    sb.append(this.LIZIZ);
                    sb.append(", endState=");
                    sb.append(this.LIZ);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }

                {
                    this.LIZ = c386420Eyj;
                    this.LIZIZ = animationEndReason;
                }
            };
        } catch (CancellationException e) {
            this.this$0.LIZJ();
            throw e;
        }
    }
}
