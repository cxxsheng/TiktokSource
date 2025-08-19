package Y;

import X.C0RDH;
import X.C0RDL;
import X.C0VDI;
import X.C0VDJ;
import X.C0VDK;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AUListenerS216S0200000_16 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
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
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS216S0200000_16 aUListenerS216S0200000_16, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C0VDI) aUListenerS216S0200000_16.l0).itemView;
        Object animatedValue = ((ValueAnimator) aUListenerS216S0200000_16.l1).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$1(AUListenerS216S0200000_16 aUListenerS216S0200000_16, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C0VDJ) aUListenerS216S0200000_16.l0).itemView;
        Object animatedValue = ((ValueAnimator) aUListenerS216S0200000_16.l1).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$2(AUListenerS216S0200000_16 aUListenerS216S0200000_16, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C0VDK) aUListenerS216S0200000_16.l0).itemView;
        Object animatedValue = ((ValueAnimator) aUListenerS216S0200000_16.l1).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$3(AUListenerS216S0200000_16 aUListenerS216S0200000_16, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        List<C0RDL> list = (List) aUListenerS216S0200000_16.l0;
        C0RDH c0rdh = (C0RDH) aUListenerS216S0200000_16.l1;
        for (C0RDL c0rdl : list) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            c0rdh.LJIIIZ(c0rdl, ((Float) animatedValue).floatValue());
        }
    }

    public AUListenerS216S0200000_16(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
