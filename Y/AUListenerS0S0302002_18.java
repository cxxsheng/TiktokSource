package Y;

import X.C0U2K;
import X.C767190TwQ;
import android.animation.ValueAnimator;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class AUListenerS0S0302002_18 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f5;
    public float f6;
    public int i3;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS0S0302002_18 aUListenerS0S0302002_18, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = aUListenerS0S0302002_18.f5 + (aUListenerS0S0302002_18.f6 * fFloatValue);
        int i = (int) (aUListenerS0S0302002_18.i3 + (aUListenerS0S0302002_18.i4 * fFloatValue));
        INLEMediaRuntime iNLEMediaRuntime = (INLEMediaRuntime) aUListenerS0S0302002_18.l0;
        if (iNLEMediaRuntime != null) {
            iNLEMediaRuntime.LJJIIZ(f, f, 0.0f, 0, i);
        }
        Function1 function1 = (Function1) aUListenerS0S0302002_18.l1;
        C767190TwQ c767190TwQ = (C767190TwQ) aUListenerS0S0302002_18.l2;
        function1.invoke(new C0U2K(c767190TwQ.LIZ, fFloatValue, f, c767190TwQ.LJIILLIIL));
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0302002_18 aUListenerS0S0302002_18, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = aUListenerS0S0302002_18.f5 + (aUListenerS0S0302002_18.f6 * fFloatValue);
        int i = (int) (aUListenerS0S0302002_18.i3 + (aUListenerS0S0302002_18.i4 * fFloatValue));
        INLEMediaRuntime iNLEMediaRuntime = (INLEMediaRuntime) aUListenerS0S0302002_18.l0;
        if (iNLEMediaRuntime != null) {
            iNLEMediaRuntime.LJJIIZ(f, f, 0.0f, 0, i);
        }
        Function1 function1 = (Function1) aUListenerS0S0302002_18.l1;
        C767190TwQ c767190TwQ = (C767190TwQ) aUListenerS0S0302002_18.l2;
        function1.invoke(new C0U2K(c767190TwQ.LIZ, fFloatValue, f, c767190TwQ.LJIILLIIL));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AUListenerS0S0302002_18(float f, float f2, float f3, int i, int i2, INLEMediaRuntime iNLEMediaRuntime, Function1<? super C0U2K, Unit> function1, C767190TwQ c767190TwQ) {
        this.$t = c767190TwQ;
        this.f5 = f;
        this.f6 = f2;
        this.i3 = f3;
        this.i4 = i;
        this.l0 = i2;
        this.l1 = iNLEMediaRuntime;
        this.l2 = function1;
    }
}
