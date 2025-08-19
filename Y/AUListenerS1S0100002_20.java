package Y;

import android.animation.ValueAnimator;
import com.bytedance.android.gamecp.common.ui.CircularProgressView;
import com.ss.android.ugc.aweme.plugin.common.ui.PluginCircularProgressView;

/* loaded from: classes14.dex */
public class AUListenerS1S0100002_20 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f1;
    public float f2;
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
            case 5:
                onAnimationUpdate$5(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS1S0100002_20 aUListenerS1S0100002_20, ValueAnimator valueAnimator) {
        ((CircularProgressView) aUListenerS1S0100002_20.l0).p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        CircularProgressView circularProgressView = (CircularProgressView) aUListenerS1S0100002_20.l0;
        circularProgressView.j = (aUListenerS1S0100002_20.f1 - circularProgressView.p) + aUListenerS1S0100002_20.f2;
        circularProgressView.invalidate();
    }

    public static final void onAnimationUpdate$1(AUListenerS1S0100002_20 aUListenerS1S0100002_20, ValueAnimator valueAnimator) {
        ((com.ss.android.ugc.aweme.base.widget.CircularProgressView) aUListenerS1S0100002_20.l0).q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        com.ss.android.ugc.aweme.base.widget.CircularProgressView circularProgressView = (com.ss.android.ugc.aweme.base.widget.CircularProgressView) aUListenerS1S0100002_20.l0;
        circularProgressView.j = (aUListenerS1S0100002_20.f1 - circularProgressView.q) + aUListenerS1S0100002_20.f2;
        circularProgressView.invalidate();
    }

    public static final void onAnimationUpdate$2(AUListenerS1S0100002_20 aUListenerS1S0100002_20, ValueAnimator valueAnimator) {
        ((PluginCircularProgressView) aUListenerS1S0100002_20.l0).o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        PluginCircularProgressView pluginCircularProgressView = (PluginCircularProgressView) aUListenerS1S0100002_20.l0;
        pluginCircularProgressView.h = (aUListenerS1S0100002_20.f1 - pluginCircularProgressView.o) + aUListenerS1S0100002_20.f2;
        pluginCircularProgressView.invalidate();
    }

    public static final void onAnimationUpdate$3(AUListenerS1S0100002_20 aUListenerS1S0100002_20, ValueAnimator valueAnimator) {
        ((com.ss.android.ugc.tools.view.widget.CircularProgressView) aUListenerS1S0100002_20.l0).q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        com.ss.android.ugc.tools.view.widget.CircularProgressView circularProgressView = (com.ss.android.ugc.tools.view.widget.CircularProgressView) aUListenerS1S0100002_20.l0;
        circularProgressView.j = (aUListenerS1S0100002_20.f1 - circularProgressView.q) + aUListenerS1S0100002_20.f2;
        circularProgressView.invalidate();
    }

    public static final void onAnimationUpdate$4(AUListenerS1S0100002_20 aUListenerS1S0100002_20, ValueAnimator valueAnimator) {
        ((com.bytedance.android.uicomponent.loading.CircularProgressView) aUListenerS1S0100002_20.l0).p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        com.bytedance.android.uicomponent.loading.CircularProgressView circularProgressView = (com.bytedance.android.uicomponent.loading.CircularProgressView) aUListenerS1S0100002_20.l0;
        circularProgressView.j = (aUListenerS1S0100002_20.f1 - circularProgressView.p) + aUListenerS1S0100002_20.f2;
        circularProgressView.invalidate();
    }

    public static final void onAnimationUpdate$5(AUListenerS1S0100002_20 aUListenerS1S0100002_20, ValueAnimator valueAnimator) {
        ((com.github.rahatarmanahmed.cpv.CircularProgressView) aUListenerS1S0100002_20.l0).q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        com.github.rahatarmanahmed.cpv.CircularProgressView circularProgressView = (com.github.rahatarmanahmed.cpv.CircularProgressView) aUListenerS1S0100002_20.l0;
        circularProgressView.h = (aUListenerS1S0100002_20.f1 - circularProgressView.q) + aUListenerS1S0100002_20.f2;
        circularProgressView.invalidate();
    }

    public AUListenerS1S0100002_20(Object obj, float f, float f2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.f1 = f;
        this.f2 = f2;
    }
}
