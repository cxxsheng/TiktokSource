package Y;

import X.C0R1I;
import android.animation.ValueAnimator;
import android.widget.TextView;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AUListenerS1S0112000_16 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public boolean z1;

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

    public static final void onAnimationUpdate$0(AUListenerS1S0112000_16 aUListenerS1S0112000_16, ValueAnimator it) {
        float animatedFraction;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aUListenerS1S0112000_16.z1) {
            animatedFraction = it.getAnimatedFraction();
        } else {
            animatedFraction = 1 - it.getAnimatedFraction();
        }
        TextView textView = (TextView) aUListenerS1S0112000_16.l0;
        if (textView != null) {
            textView.setShadowLayer(8.0f, 0.0f, 1.0f, C0R1I.LIZIZ(animatedFraction, aUListenerS1S0112000_16.i2, aUListenerS1S0112000_16.i3));
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS1S0112000_16 aUListenerS1S0112000_16, ValueAnimator it) {
        float animatedFraction;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aUListenerS1S0112000_16.z1) {
            animatedFraction = it.getAnimatedFraction();
        } else {
            animatedFraction = 1 - it.getAnimatedFraction();
        }
        TextView textView = (TextView) aUListenerS1S0112000_16.l0;
        if (textView != null) {
            textView.setShadowLayer(2.0f, 0.0f, 2.0f, C0R1I.LIZIZ(animatedFraction, aUListenerS1S0112000_16.i2, aUListenerS1S0112000_16.i3));
        }
    }

    public AUListenerS1S0112000_16(int i, int i2, StyleTextView styleTextView, int i3) {
        this.$t = i3;
        this.z1 = true;
        this.l0 = styleTextView;
        this.i2 = i;
        this.i3 = i2;
    }

    public AUListenerS1S0112000_16(int i, int i2, StyleTextView styleTextView, boolean z, int i3) {
        this.$t = i3;
        this.z1 = z;
        this.l0 = styleTextView;
        this.i2 = i;
        this.i3 = i2;
    }
}
