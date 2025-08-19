package Y;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.WindowManager;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class AUListenerS1S0501000_6 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static final void onAnimationUpdate$0(AUListenerS1S0501000_6 aUListenerS1S0501000_6, ValueAnimator it) {
        PointF pointF;
        int statusBarHeight;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if (!(animatedValue instanceof PointF) || (pointF = (PointF) animatedValue) == null) {
            pointF = new PointF();
        }
        try {
            WindowManager windowManager = (WindowManager) aUListenerS1S0501000_6.l0;
            if (windowManager != null) {
                View view = (View) aUListenerS1S0501000_6.l1;
                WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) aUListenerS1S0501000_6.l2;
                int i = aUListenerS1S0501000_6.i5;
                Boolean bool = (Boolean) aUListenerS1S0501000_6.l3;
                Context context = (Context) aUListenerS1S0501000_6.l4;
                layoutParams.x = ((int) pointF.x) - i;
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    statusBarHeight = ((int) pointF.y) - StatusBarUtils.getStatusBarHeight(context);
                } else {
                    statusBarHeight = (int) pointF.y;
                }
                layoutParams.y = statusBarHeight - i;
                windowManager.updateViewLayout(view, layoutParams);
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.motion.AddCartMotion$doMotionInner$positionAnimator$1$1", "onAnimationUpdate", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS1S0501000_6 aUListenerS1S0501000_6, ValueAnimator it) {
        PointF pointF;
        int statusBarHeight;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if (!(animatedValue instanceof PointF) || (pointF = (PointF) animatedValue) == null) {
            pointF = new PointF();
        }
        try {
            WindowManager windowManager = (WindowManager) aUListenerS1S0501000_6.l0;
            if (windowManager != null) {
                View view = (View) aUListenerS1S0501000_6.l1;
                WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) aUListenerS1S0501000_6.l2;
                int i = aUListenerS1S0501000_6.i5;
                Boolean bool = (Boolean) aUListenerS1S0501000_6.l3;
                View view2 = (View) aUListenerS1S0501000_6.l4;
                layoutParams.x = ((int) pointF.x) - i;
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    statusBarHeight = ((int) pointF.y) - StatusBarUtils.getStatusBarHeight(view2.getContext());
                } else {
                    statusBarHeight = (int) pointF.y;
                }
                layoutParams.y = statusBarHeight - i;
                windowManager.updateViewLayout(view, layoutParams);
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.ou.bu.car2.motion.SkuOuterAddCartMotion$doMotion$positionAnimator$1$1", "onAnimationUpdate", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
        }
    }

    public AUListenerS1S0501000_6(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.i5 = i;
        this.l3 = obj4;
        this.l4 = obj5;
    }
}
