package Y;

import X.C0OVP;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class AUListenerS22S0201000_14 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static final void onAnimationUpdate$0(AUListenerS22S0201000_14 aUListenerS22S0201000_14, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS22S0201000_14.l0).setAlpha(fFloatValue);
        if (aUListenerS22S0201000_14.i2 == 0 && ((C0OVP) aUListenerS22S0201000_14.l1).LJIJJ) {
            ((View) aUListenerS22S0201000_14.l0).setTranslationY((1 - fFloatValue) * UtilityKotlinExtentionsKt.LIZIZ(40));
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS22S0201000_14 aUListenerS22S0201000_14, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS22S0201000_14.l0).setAlpha(1 - fFloatValue);
        if (aUListenerS22S0201000_14.i2 == 0 && ((C0OVP) aUListenerS22S0201000_14.l1).LJIJJ) {
            ((View) aUListenerS22S0201000_14.l0).setTranslationY(fFloatValue * (-UtilityKotlinExtentionsKt.LIZIZ(40)));
        }
    }

    public AUListenerS22S0201000_14(View view, int i, C0OVP c0ovp, int i2) {
        this.$t = i2;
        this.l0 = view;
        this.i2 = i;
        this.l1 = c0ovp;
    }
}
