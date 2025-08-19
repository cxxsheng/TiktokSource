package androidx.compose.foundation.lazy.layout;

import X.C371070EZy;
import X.C386310EyY;
import X.C386500Eyr;
import X.C387380F0r;
import X.InterfaceC386000Ey3;
import X.InterfaceC386160EyJ;
import androidx.compose.animation.core.Animatable;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS37S0100100_8;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animatePlacementDelta$1", f = "LazyLayoutAnimation.kt", i = {0}, l = {NitaOptAB.OPEN_ALL, 133}, m = "invokeSuspend", n = {"finalSpec"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class LazyLayoutAnimation$animatePlacementDelta$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC386160EyJ<C387380F0r> $spec;
    public final /* synthetic */ long $totalDelta;
    public Object L$0;
    public int label;
    public final /* synthetic */ LazyLayoutAnimation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyLayoutAnimation$animatePlacementDelta$1(LazyLayoutAnimation lazyLayoutAnimation, InterfaceC386160EyJ<C387380F0r> interfaceC386160EyJ, long j, Continuation<? super LazyLayoutAnimation$animatePlacementDelta$1> continuation) {
        super(2, continuation);
        this.this$0 = lazyLayoutAnimation;
        this.$spec = interfaceC386160EyJ;
        this.$totalDelta = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LazyLayoutAnimation$animatePlacementDelta$1(this.this$0, this.$spec, this.$totalDelta, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC386000Ey3 interfaceC386000Ey3;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.LIZLLL.setValue(Boolean.FALSE);
                return Unit.INSTANCE;
            }
            interfaceC386000Ey3 = (InterfaceC386000Ey3) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) this.this$0.LJI.LIZLLL.getValue()).booleanValue()) {
                interfaceC386000Ey3 = this.$spec;
                if (!(interfaceC386000Ey3 instanceof C386310EyY)) {
                    interfaceC386000Ey3 = LazyLayoutAnimationKt.LIZ;
                }
            } else {
                interfaceC386000Ey3 = this.$spec;
            }
            if (!((Boolean) this.this$0.LJI.LIZLLL.getValue()).booleanValue()) {
                Animatable<C387380F0r, C386500Eyr> animatable = this.this$0.LJI;
                C387380F0r c387380F0r = new C387380F0r(this.$totalDelta);
                this.L$0 = interfaceC386000Ey3;
                this.label = 1;
                if (animatable.LJ(c387380F0r, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        long j = this.this$0.LJI.LIZLLL().LIZ;
        long j2 = this.$totalDelta;
        long jLIZ = C371070EZy.LIZ(((int) (j >> 32)) - ((int) (j2 >> 32)), C387380F0r.LIZJ(j) - C387380F0r.LIZJ(j2));
        Animatable<C387380F0r, C386500Eyr> animatable2 = this.this$0.LJI;
        C387380F0r c387380F0r2 = new C387380F0r(jLIZ);
        ALambdaS37S0100100_8 aLambdaS37S0100100_8 = new ALambdaS37S0100100_8(this.this$0, jLIZ, 4);
        this.L$0 = null;
        this.label = 2;
        if (Animatable.LIZ(animatable2, c387380F0r2, interfaceC386000Ey3, aLambdaS37S0100100_8, this, 4) == coroutine_suspended) {
            return coroutine_suspended;
        }
        this.this$0.LIZLLL.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }
}
