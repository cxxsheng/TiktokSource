package Y;

import X.C1FID;
import X.C1FIH;
import X.C1FIL;
import X.C1FTV;
import X.C2311471FTa;
import X.C2311521FTf;
import X.C2311601FTn;
import X.C2311641FTr;
import X.C2311721FTz;
import X.InterfaceC696820REv;
import android.animation.ValueAnimator;
import android.view.View;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.transition.DefaultViewTransition;
import com.ss.android.ugc.aweme.transition.ITransition;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class AUListenerS28S0201000_50 implements ValueAnimator.AnimatorUpdateListener {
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
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
            case 5:
                onAnimationUpdate$5(this, valueAnimator);
                break;
            case 6:
                onAnimationUpdate$6(this, valueAnimator);
                break;
            case 7:
                onAnimationUpdate$7(this, valueAnimator);
                break;
            case 8:
                onAnimationUpdate$8(this, valueAnimator);
                break;
            case 9:
                onAnimationUpdate$9(this, valueAnimator);
                break;
            case 10:
                onAnimationUpdate$10(this, valueAnimator);
                break;
            case 11:
                onAnimationUpdate$11(this, valueAnimator);
                break;
            case 12:
                onAnimationUpdate$12(this, valueAnimator);
                break;
            case 13:
                onAnimationUpdate$13(this, valueAnimator);
                break;
            case 14:
                onAnimationUpdate$14(this, valueAnimator);
                break;
            case 15:
                onAnimationUpdate$15(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS28S0201000_50 aUListenerS28S0201000_50, ValueAnimator it) {
        float f;
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        int i = aUListenerS28S0201000_50.i2;
        InterfaceC696820REv interfaceC696820REv = ((C2311641FTr) aUListenerS28S0201000_50.l0).LJI;
        if (interfaceC696820REv != null) {
            interfaceC696820REv.LJ(animatedFraction, 0, i);
        }
        float f2 = i;
        C2311641FTr c2311641FTr = (C2311641FTr) aUListenerS28S0201000_50.l0;
        if (c2311641FTr.LIZIZ) {
            f = animatedFraction;
        } else {
            f = -animatedFraction;
        }
        c2311641FTr.LIZ.setTranslationY(f2 * f);
        ITransition iTransition = (ITransition) aUListenerS28S0201000_50.l1;
        if (iTransition != null) {
            iTransition.LJ(animatedFraction, 0, i);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS28S0201000_50 aUListenerS28S0201000_50, ValueAnimator it) {
        float f;
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        int i = aUListenerS28S0201000_50.i2;
        InterfaceC696820REv interfaceC696820REv = ((C2311641FTr) aUListenerS28S0201000_50.l0).LJI;
        if (interfaceC696820REv != null) {
            interfaceC696820REv.LIZLLL(animatedFraction, 0, i);
        }
        float f2 = i;
        C2311641FTr c2311641FTr = (C2311641FTr) aUListenerS28S0201000_50.l0;
        if (c2311641FTr.LIZIZ) {
            f = 1 - animatedFraction;
        } else {
            f = (-1.0f) + animatedFraction;
        }
        c2311641FTr.LIZ.setTranslationY(f2 * f);
        ITransition iTransition = (ITransition) aUListenerS28S0201000_50.l1;
        if (iTransition != null) {
            iTransition.LIZLLL(animatedFraction, 0, i);
        }
    }

    public static final void onAnimationUpdate$11(AUListenerS28S0201000_50 aUListenerS28S0201000_50, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ((C1FID) aUListenerS28S0201000_50.l0).LIZLLL.LJ(animation.getAnimatedFraction(), 0, aUListenerS28S0201000_50.i2);
        ((C1FID) aUListenerS28S0201000_50.l0).LJ(animation.getAnimatedFraction(), 0, aUListenerS28S0201000_50.i2);
        ITransition iTransition = (ITransition) aUListenerS28S0201000_50.l1;
        if (iTransition != null) {
            iTransition.LJ(animation.getAnimatedFraction(), 0, aUListenerS28S0201000_50.i2);
        }
    }

    public static final void onAnimationUpdate$12(AUListenerS28S0201000_50 aUListenerS28S0201000_50, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ((C1FID) aUListenerS28S0201000_50.l0).LIZLLL.LIZLLL(animation.getAnimatedFraction(), 0, aUListenerS28S0201000_50.i2);
        ((C1FID) aUListenerS28S0201000_50.l0).LIZLLL(animation.getAnimatedFraction(), 0, aUListenerS28S0201000_50.i2);
        ITransition iTransition = (ITransition) aUListenerS28S0201000_50.l1;
        if (iTransition != null) {
            iTransition.LIZLLL(animation.getAnimatedFraction(), 0, aUListenerS28S0201000_50.i2);
        }
    }

    public static final void onAnimationUpdate$13(AUListenerS28S0201000_50 aUListenerS28S0201000_50, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        int i = aUListenerS28S0201000_50.i2;
        InterfaceC696820REv interfaceC696820REv = ((C2311471FTa) aUListenerS28S0201000_50.l0).LJ;
        if (interfaceC696820REv != null) {
            interfaceC696820REv.LJ(animatedFraction, 0, i);
        }
        ((C2311471FTa) aUListenerS28S0201000_50.l0).LIZ.setTranslationY(i * animatedFraction);
        ((C2311471FTa) aUListenerS28S0201000_50.l0).LIZ.setAlpha(1 - animatedFraction);
        ITransition iTransition = (ITransition) aUListenerS28S0201000_50.l1;
        if (iTransition != null) {
            iTransition.LJ(animatedFraction, 0, i);
        }
    }

    public static final void onAnimationUpdate$14(AUListenerS28S0201000_50 aUListenerS28S0201000_50, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        int i = aUListenerS28S0201000_50.i2;
        InterfaceC696820REv interfaceC696820REv = ((C2311471FTa) aUListenerS28S0201000_50.l0).LJ;
        if (interfaceC696820REv != null) {
            interfaceC696820REv.LIZLLL(animatedFraction, 0, i);
        }
        ((C2311471FTa) aUListenerS28S0201000_50.l0).LIZ.setTranslationY(i + ((-i) * animatedFraction));
        ((C2311471FTa) aUListenerS28S0201000_50.l0).LIZ.setAlpha(animatedFraction);
        ITransition iTransition = (ITransition) aUListenerS28S0201000_50.l1;
        if (iTransition != null) {
            iTransition.LIZLLL(animatedFraction, 0, i);
        }
    }

    public static final void onAnimationUpdate$15(AUListenerS28S0201000_50 aUListenerS28S0201000_50, ValueAnimator valueAnimator) {
        ((C1FIH) aUListenerS28S0201000_50.l1).LIZ.LJ(valueAnimator.getAnimatedFraction(), 0, aUListenerS28S0201000_50.i2);
        ((C1FIH) aUListenerS28S0201000_50.l1).LJ(valueAnimator.getAnimatedFraction(), 0, aUListenerS28S0201000_50.i2);
        ((ITransition) aUListenerS28S0201000_50.l0).LJ(valueAnimator.getAnimatedFraction(), 0, aUListenerS28S0201000_50.i2);
    }

    public static final void onAnimationUpdate$2(AUListenerS28S0201000_50 aUListenerS28S0201000_50, ValueAnimator it) {
        float f;
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        int i = aUListenerS28S0201000_50.i2;
        InterfaceC696820REv interfaceC696820REv = ((C2311721FTz) aUListenerS28S0201000_50.l0).LJI;
        if (interfaceC696820REv != null) {
            interfaceC696820REv.LJ(animatedFraction, 0, i);
        }
        float f2 = i;
        C2311721FTz c2311721FTz = (C2311721FTz) aUListenerS28S0201000_50.l0;
        if (c2311721FTz.LIZIZ) {
            f = animatedFraction;
        } else {
            f = -animatedFraction;
        }
        c2311721FTz.LIZ.setTranslationX(f2 * f);
        ITransition iTransition = (ITransition) aUListenerS28S0201000_50.l1;
        if (iTransition != null) {
            iTransition.LJ(animatedFraction, 0, i);
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS28S0201000_50 aUListenerS28S0201000_50, ValueAnimator it) {
        float f;
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        int i = aUListenerS28S0201000_50.i2;
        InterfaceC696820REv interfaceC696820REv = ((C2311721FTz) aUListenerS28S0201000_50.l0).LJI;
        if (interfaceC696820REv != null) {
            interfaceC696820REv.LIZLLL(animatedFraction, 0, i);
        }
        float f2 = i;
        C2311721FTz c2311721FTz = (C2311721FTz) aUListenerS28S0201000_50.l0;
        if (c2311721FTz.LIZIZ) {
            f = 1 - animatedFraction;
        } else {
            f = (-1.0f) + animatedFraction;
        }
        c2311721FTz.LIZ.setTranslationX(f2 * f);
        ITransition iTransition = (ITransition) aUListenerS28S0201000_50.l1;
        if (iTransition != null) {
            iTransition.LIZLLL(animatedFraction, 0, i);
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS28S0201000_50 aUListenerS28S0201000_50, ValueAnimator valueAnimator) {
        ((C2311601FTn) aUListenerS28S0201000_50.l1).LIZ.LJ(valueAnimator.getAnimatedFraction(), 0, aUListenerS28S0201000_50.i2);
        ((C2311601FTn) aUListenerS28S0201000_50.l1).LJ(valueAnimator.getAnimatedFraction(), 0, aUListenerS28S0201000_50.i2);
        ((ITransition) aUListenerS28S0201000_50.l0).LJ(valueAnimator.getAnimatedFraction(), 0, aUListenerS28S0201000_50.i2);
    }

    public static final void onAnimationUpdate$7(AUListenerS28S0201000_50 aUListenerS28S0201000_50, ValueAnimator valueAnimator) {
        ((C1FIL) aUListenerS28S0201000_50.l1).LIZ.LJ(valueAnimator.getAnimatedFraction(), 0, aUListenerS28S0201000_50.i2);
        ((C1FIL) aUListenerS28S0201000_50.l1).LJ(valueAnimator.getAnimatedFraction(), 0, aUListenerS28S0201000_50.i2);
        ((ITransition) aUListenerS28S0201000_50.l0).LJ(valueAnimator.getAnimatedFraction(), 0, aUListenerS28S0201000_50.i2);
    }

    public static final void onAnimationUpdate$8(AUListenerS28S0201000_50 aUListenerS28S0201000_50, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        float animatedFraction = animation.getAnimatedFraction();
        InterfaceC696820REv listener = ((C1FTV) aUListenerS28S0201000_50.l0).getListener();
        if (listener != null) {
            listener.LJ(animatedFraction, 0, aUListenerS28S0201000_50.i2);
        }
        ((C1FTV) aUListenerS28S0201000_50.l0).LJ(animatedFraction, 0, aUListenerS28S0201000_50.i2);
        ITransition iTransition = (ITransition) aUListenerS28S0201000_50.l1;
        if (iTransition != null) {
            iTransition.LJ(animatedFraction, 0, aUListenerS28S0201000_50.i2);
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS28S0201000_50 aUListenerS28S0201000_50, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        float animatedFraction = animation.getAnimatedFraction();
        InterfaceC696820REv listener = ((DefaultViewTransition) aUListenerS28S0201000_50.l0).getListener();
        if (listener != null) {
            listener.LJ(animatedFraction, 0, aUListenerS28S0201000_50.i2);
        }
        ((DefaultViewTransition) aUListenerS28S0201000_50.l0).LJ(animatedFraction, 0, aUListenerS28S0201000_50.i2);
        ITransition iTransition = (ITransition) aUListenerS28S0201000_50.l1;
        if (iTransition != null) {
            iTransition.LJ(animatedFraction, 0, aUListenerS28S0201000_50.i2);
        }
    }

    public static final void onAnimationUpdate$10(AUListenerS28S0201000_50 aUListenerS28S0201000_50, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        float animatedFraction = animation.getAnimatedFraction();
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fraction: ");
        sb.append(animatedFraction);
        log.d("lizxx", StringBuilderCache.release(sb));
        InterfaceC696820REv listener = ((DefaultViewTransition) aUListenerS28S0201000_50.l0).getListener();
        if (listener != null) {
            listener.LIZLLL(animatedFraction, 0, aUListenerS28S0201000_50.i2);
        }
        ((DefaultViewTransition) aUListenerS28S0201000_50.l0).LIZLLL(animatedFraction, 0, aUListenerS28S0201000_50.i2);
        ITransition iTransition = (ITransition) aUListenerS28S0201000_50.l1;
        if (iTransition != null) {
            iTransition.LIZLLL(animatedFraction, 0, aUListenerS28S0201000_50.i2);
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS28S0201000_50 aUListenerS28S0201000_50, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        int i = aUListenerS28S0201000_50.i2;
        InterfaceC696820REv interfaceC696820REv = ((C2311521FTf) aUListenerS28S0201000_50.l0).LIZLLL;
        if (interfaceC696820REv != null) {
            interfaceC696820REv.LJ(animatedFraction, 0, i);
        }
        float f = i * animatedFraction;
        ((C2311521FTf) aUListenerS28S0201000_50.l0).LIZ.setTranslationY(f);
        View view = ((C2311521FTf) aUListenerS28S0201000_50.l0).LIZJ;
        if (view != null) {
            view.setTranslationY(-f);
        }
        ((C2311521FTf) aUListenerS28S0201000_50.l0).LIZ.setAlpha(1 - animatedFraction);
        ITransition iTransition = (ITransition) aUListenerS28S0201000_50.l1;
        if (iTransition != null) {
            iTransition.LJ(animatedFraction, 0, i);
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS28S0201000_50 aUListenerS28S0201000_50, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        int i = aUListenerS28S0201000_50.i2;
        InterfaceC696820REv interfaceC696820REv = ((C2311521FTf) aUListenerS28S0201000_50.l0).LIZLLL;
        if (interfaceC696820REv != null) {
            interfaceC696820REv.LIZLLL(animatedFraction, 0, i);
        }
        float f = i + ((-i) * animatedFraction);
        ((C2311521FTf) aUListenerS28S0201000_50.l0).LIZ.setTranslationY(f);
        View view = ((C2311521FTf) aUListenerS28S0201000_50.l0).LIZJ;
        if (view != null) {
            view.setTranslationY(-f);
        }
        ((C2311521FTf) aUListenerS28S0201000_50.l0).LIZ.setAlpha(animatedFraction);
        ITransition iTransition = (ITransition) aUListenerS28S0201000_50.l1;
        if (iTransition != null) {
            iTransition.LIZLLL(animatedFraction, 0, i);
        }
    }

    public AUListenerS28S0201000_50(int i, Object obj, Object obj2, int i2) {
        this.$t = i2;
        this.i2 = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
