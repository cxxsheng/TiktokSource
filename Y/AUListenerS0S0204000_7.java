package Y;

import android.animation.ValueAnimator;
import android.view.WindowManager;
import com.bytedance.scx.engine.sc.floating.FloatLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class AUListenerS0S0204000_7 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i2;
    public int i3;
    public int i4;
    public int i5;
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

    public static final void onAnimationUpdate$0(AUListenerS0S0204000_7 aUListenerS0S0204000_7, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) aUListenerS0S0204000_7.l0;
        float animatedFraction = it.getAnimatedFraction();
        int i = aUListenerS0S0204000_7.i2;
        layoutParams.x = (int) ((animatedFraction * (i - r1)) + aUListenerS0S0204000_7.i3);
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) aUListenerS0S0204000_7.l0;
        float animatedFraction2 = it.getAnimatedFraction();
        int i2 = aUListenerS0S0204000_7.i4;
        layoutParams2.y = (int) ((animatedFraction2 * (i2 - r1)) + aUListenerS0S0204000_7.i5);
        ((FloatLayout) aUListenerS0S0204000_7.l1).getWindowManager().updateViewLayout((FloatLayout) aUListenerS0S0204000_7.l1, (WindowManager.LayoutParams) aUListenerS0S0204000_7.l0);
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0204000_7 aUListenerS0S0204000_7, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) aUListenerS0S0204000_7.l0;
        float animatedFraction = it.getAnimatedFraction();
        int i = aUListenerS0S0204000_7.i2;
        layoutParams.x = (int) ((animatedFraction * (i - r1)) + aUListenerS0S0204000_7.i3);
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) aUListenerS0S0204000_7.l0;
        float animatedFraction2 = it.getAnimatedFraction();
        int i2 = aUListenerS0S0204000_7.i4;
        layoutParams2.y = (int) ((animatedFraction2 * (i2 - r1)) + aUListenerS0S0204000_7.i5);
        ((com.ss.android.ugc.aweme.hamlet.impl.debugBall.FloatLayout) aUListenerS0S0204000_7.l1).getWindowManager().updateViewLayout((com.ss.android.ugc.aweme.hamlet.impl.debugBall.FloatLayout) aUListenerS0S0204000_7.l1, (WindowManager.LayoutParams) aUListenerS0S0204000_7.l0);
    }

    public AUListenerS0S0204000_7(Object obj, int i, int i2, int i3, int i4, Object obj2, int i5) {
        this.$t = i5;
        this.l0 = obj;
        this.i2 = i;
        this.i3 = i2;
        this.i4 = i3;
        this.i5 = i4;
        this.l1 = obj2;
    }
}
