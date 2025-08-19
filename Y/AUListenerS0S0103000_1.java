package Y;

import android.animation.ValueAnimator;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class AUListenerS0S0103000_1 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i1;
    public int i2;
    public int i3;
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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS0S0103000_1 aUListenerS0S0103000_1, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            int i = (int) (aUListenerS0S0103000_1.i1 * fFloatValue);
            int i2 = (int) (aUListenerS0S0103000_1.i2 * fFloatValue);
            int i3 = (int) (fFloatValue * aUListenerS0S0103000_1.i3);
            View view = (View) aUListenerS0S0103000_1.l0;
            view.setPadding(i, i3, i2, view.getPaddingBottom());
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0103000_1 aUListenerS0S0103000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS0S0103000_1.l0).setTranslationX(fFloatValue);
        float f = -fFloatValue;
        if (aUListenerS0S0103000_1.i1 - f <= aUListenerS0S0103000_1.i2 && ((View) aUListenerS0S0103000_1.l0).getVisibility() == 4) {
            ((View) aUListenerS0S0103000_1.l0).setVisibility(0);
        } else {
            if ((aUListenerS0S0103000_1.i1 - f) + aUListenerS0S0103000_1.i3 > 0.0f || ((View) aUListenerS0S0103000_1.l0).getVisibility() != 0) {
                return;
            }
            ((View) aUListenerS0S0103000_1.l0).setVisibility(4);
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS0S0103000_1 aUListenerS0S0103000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS0S0103000_1.l0).setTranslationY(fFloatValue);
        float f = -fFloatValue;
        if (aUListenerS0S0103000_1.i1 - f <= aUListenerS0S0103000_1.i2 && ((View) aUListenerS0S0103000_1.l0).getVisibility() == 4) {
            ((View) aUListenerS0S0103000_1.l0).setVisibility(0);
        } else {
            if ((aUListenerS0S0103000_1.i1 - f) + aUListenerS0S0103000_1.i3 > 0.0f || ((View) aUListenerS0S0103000_1.l0).getVisibility() != 0) {
                return;
            }
            ((View) aUListenerS0S0103000_1.l0).setVisibility(4);
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AUListenerS0S0103000_1(int r2, int r3, int r4, android.view.View r5, int r6) {
        /*
            r1 = this;
            r1.$t = r6
            if (r6 == 0) goto L11
            r0 = r1
            r0.l0 = r5
            r0.i1 = r2
            r0.i2 = r3
            r0.i3 = r4
        Ld:
            r0.<init>()
            return
        L11:
            r0 = r1
            r0.i1 = r2
            r0.i2 = r3
            r0.i3 = r4
            r0.l0 = r5
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AUListenerS0S0103000_1.<init>(int, int, int, android.view.View, int):void");
    }
}
