package Y;

import X.C2354921H0d;
import X.C975510bNq;
import X.InterfaceC2354961H0h;
import android.animation.ValueAnimator;
import com.bytedance.android.horizon.progress.view.dotline.DotLineIndicatorViewImpl;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class AUListenerS10S0100001_51 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS10S0100001_51 aUListenerS10S0100001_51, ValueAnimator it) {
        DotLineIndicatorViewImpl dotLineIndicatorViewImpl = (DotLineIndicatorViewImpl) aUListenerS10S0100001_51.l0;
        C975510bNq c975510bNq = DotLineIndicatorViewImpl.LJIIJ;
        float f = aUListenerS10S0100001_51.f1;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        c975510bNq.getClass();
        dotLineIndicatorViewImpl.LIZLLL = C975510bNq.LIZIZ(f, 0.0f, animatedFraction);
        dotLineIndicatorViewImpl.LIZ.invalidate();
    }

    public static final void onAnimationUpdate$1(AUListenerS10S0100001_51 aUListenerS10S0100001_51, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = aUListenerS10S0100001_51.f1 + (it.getAnimatedFraction() * (1 - aUListenerS10S0100001_51.f1));
        List<InterfaceC2354961H0h> dragCallbacks = ((C2354921H0d) aUListenerS10S0100001_51.l0).LIZ.getDragCallbacks();
        C2354921H0d c2354921H0d = (C2354921H0d) aUListenerS10S0100001_51.l0;
        Iterator<T> it2 = dragCallbacks.iterator();
        while (it2.hasNext()) {
            ((InterfaceC2354961H0h) it2.next()).LIZJ(c2354921H0d.LIZ, animatedFraction);
        }
        C2354921H0d c2354921H0d2 = (C2354921H0d) aUListenerS10S0100001_51.l0;
        if (!c2354921H0d2.LJIJJ) {
            c2354921H0d2.LJIJJ = true;
            List<InterfaceC2354961H0h> dragCallbacks2 = c2354921H0d2.LIZ.getDragCallbacks();
            C2354921H0d c2354921H0d3 = (C2354921H0d) aUListenerS10S0100001_51.l0;
            Iterator<T> it3 = dragCallbacks2.iterator();
            while (it3.hasNext()) {
                ((InterfaceC2354961H0h) it3.next()).LJ(c2354921H0d3.LIZ, false);
            }
        }
    }

    public AUListenerS10S0100001_51(Object obj, float f, int i) {
        this.$t = i;
        this.l0 = obj;
        this.f1 = f;
    }
}
