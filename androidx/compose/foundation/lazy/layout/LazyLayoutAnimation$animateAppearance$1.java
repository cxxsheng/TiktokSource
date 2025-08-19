package androidx.compose.foundation.lazy.layout;

import X.C373210EdQ;
import X.InterfaceC386160EyJ;
import androidx.compose.animation.core.Animatable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animateAppearance$1", f = "LazyLayoutAnimation.kt", i = {}, l = {155, 156}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LazyLayoutAnimation$animateAppearance$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC386160EyJ<Float> $spec;
    public int label;
    public final /* synthetic */ LazyLayoutAnimation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyLayoutAnimation$animateAppearance$1(LazyLayoutAnimation lazyLayoutAnimation, InterfaceC386160EyJ<Float> interfaceC386160EyJ, Continuation<? super LazyLayoutAnimation$animateAppearance$1> continuation) {
        super(2, continuation);
        this.this$0 = lazyLayoutAnimation;
        this.$spec = interfaceC386160EyJ;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LazyLayoutAnimation$animateAppearance$1(this.this$0, this.$spec, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        this.this$0.LJ.setValue(Boolean.FALSE);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                Animatable<Float, C373210EdQ> animatable = this.this$0.LJII;
                Float fBoxFloat = Boxing.boxFloat(0.0f);
                this.label = 1;
                if (animatable.LJ(fBoxFloat, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Animatable<Float, C373210EdQ> animatable2 = this.this$0.LJII;
            Float fBoxFloat2 = Boxing.boxFloat(1.0f);
            InterfaceC386160EyJ<Float> interfaceC386160EyJ = this.$spec;
            ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this.this$0, 25);
            this.label = 2;
            if (Animatable.LIZ(animatable2, fBoxFloat2, interfaceC386160EyJ, aLambdaS892S0100000_8, this, 4) == coroutine_suspended) {
                return coroutine_suspended;
            }
            this.this$0.LJ.setValue(Boolean.FALSE);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.this$0.LJ.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
