package Y;

import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.android.livesdk.chatroom.replay.element.ReplayBaseGestureWidget;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class AUListenerS2S0100001_3 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f1;
    public Object l0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS2S0100001_3 aUListenerS2S0100001_3, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        View view = (View) aUListenerS2S0100001_3.l0;
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setX(((Float) animatedValue).floatValue() + aUListenerS2S0100001_3.f1);
    }

    public static final void onAnimationUpdate$2(AUListenerS2S0100001_3 aUListenerS2S0100001_3, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        View view = (View) aUListenerS2S0100001_3.l0;
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setY(((Float) animatedValue).floatValue() + aUListenerS2S0100001_3.f1);
    }

    public static final void onAnimationUpdate$3(AUListenerS2S0100001_3 aUListenerS2S0100001_3, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        View view = (View) aUListenerS2S0100001_3.l0;
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setX(((Float) animatedValue).floatValue() + aUListenerS2S0100001_3.f1);
    }

    public static final void onAnimationUpdate$4(AUListenerS2S0100001_3 aUListenerS2S0100001_3, ValueAnimator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        View view = (View) aUListenerS2S0100001_3.l0;
        Object animatedValue = v.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setY(((Float) animatedValue).floatValue() + aUListenerS2S0100001_3.f1);
    }

    public static final void onAnimationUpdate$0(AUListenerS2S0100001_3 aUListenerS2S0100001_3, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ReplayBaseGestureWidget replayBaseGestureWidget = (ReplayBaseGestureWidget) aUListenerS2S0100001_3.l0;
        float f = aUListenerS2S0100001_3.f1;
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = replayBaseGestureWidget.a;
        if (view != null) {
            view.setScaleX(f - ((f - 1.0f) * fFloatValue));
        }
        View view2 = replayBaseGestureWidget.a;
        if (view2 != null) {
            view2.setScaleY(f - ((f - 1.0f) * fFloatValue));
        }
    }

    public AUListenerS2S0100001_3(Object obj, float f, int i) {
        this.$t = i;
        this.l0 = obj;
        this.f1 = f;
    }
}
