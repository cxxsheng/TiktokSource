package Y;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableControllerImp;

/* loaded from: classes48.dex */
public class AUListenerS236S0200000_51 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void onAnimationUpdate$1(AUListenerS236S0200000_51 aUListenerS236S0200000_51, ValueAnimator valueAnimator) {
        ((ZoomableControllerImp) aUListenerS236S0200000_51.l0).lambda$setTransformAnimated$2((ValueAnimator.AnimatorUpdateListener) aUListenerS236S0200000_51.l1, valueAnimator);
    }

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

    public static final void onAnimationUpdate$0(AUListenerS236S0200000_51 aUListenerS236S0200000_51, ValueAnimator valueAnimator) {
        com.bytedance.photodraweeview.ZoomableControllerImp zoomableControllerImp = (com.bytedance.photodraweeview.ZoomableControllerImp) aUListenerS236S0200000_51.l0;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = (ValueAnimator.AnimatorUpdateListener) aUListenerS236S0200000_51.l1;
        Matrix matrix = zoomableControllerImp.q;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int i = 0;
        do {
            zoomableControllerImp.o[i] = ((1.0f - fFloatValue) * zoomableControllerImp.f8098m[i]) + (zoomableControllerImp.n[i] * fFloatValue);
            i++;
        } while (i < 9);
        matrix.setValues(zoomableControllerImp.o);
        zoomableControllerImp.setTransform(zoomableControllerImp.q);
        if (animatorUpdateListener != null) {
            animatorUpdateListener.onAnimationUpdate(valueAnimator);
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS236S0200000_51 aUListenerS236S0200000_51, ValueAnimator valueAnimator) {
        com.bytedance.android.livesdk.interactivity.publicscreen.preview.ZoomableControllerImp zoomableControllerImp = (com.bytedance.android.livesdk.interactivity.publicscreen.preview.ZoomableControllerImp) aUListenerS236S0200000_51.l0;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = (ValueAnimator.AnimatorUpdateListener) aUListenerS236S0200000_51.l1;
        Matrix matrix = zoomableControllerImp.LJIILJJIL;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int i = 0;
        do {
            zoomableControllerImp.LJIIL[i] = ((1.0f - fFloatValue) * zoomableControllerImp.LJIIJ[i]) + (zoomableControllerImp.LJIIJJI[i] * fFloatValue);
            i++;
        } while (i < 9);
        matrix.setValues(zoomableControllerImp.LJIIL);
        zoomableControllerImp.LJII.set(zoomableControllerImp.LJIILJJIL);
        zoomableControllerImp.LIZIZ();
        if (animatorUpdateListener != null) {
            animatorUpdateListener.onAnimationUpdate(valueAnimator);
        }
    }

    public AUListenerS236S0200000_51(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
