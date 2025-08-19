package Y;

import android.animation.ValueAnimator;
import android.graphics.Point;
import android.graphics.PointF;
import android.view.View;
import android.view.WindowManager;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.view.SimpleDraweeView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class AUListenerS60S0400000_6 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static final void onAnimationUpdate$0(AUListenerS60S0400000_6 aUListenerS60S0400000_6, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Object animatedValue = ((ValueAnimator) aUListenerS60S0400000_6.l0).getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.Point");
            Point point = (Point) animatedValue;
            float animatedFraction = 1 - ((ValueAnimator) aUListenerS60S0400000_6.l0).getAnimatedFraction();
            WindowManager windowManager = (WindowManager) aUListenerS60S0400000_6.l1;
            if (windowManager != null) {
                ECDraweeView eCDraweeView = (ECDraweeView) aUListenerS60S0400000_6.l2;
                WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) aUListenerS60S0400000_6.l3;
                layoutParams.x = point.x;
                layoutParams.y = point.y;
                windowManager.updateViewLayout(eCDraweeView, layoutParams);
            }
            ((ECDraweeView) aUListenerS60S0400000_6.l2).setAlpha(animatedFraction);
            ((ECDraweeView) aUListenerS60S0400000_6.l2).setScaleX(0.3f - (((ValueAnimator) aUListenerS60S0400000_6.l0).getAnimatedFraction() * 0.25f));
            ((ECDraweeView) aUListenerS60S0400000_6.l2).setScaleY(0.3f - (((ValueAnimator) aUListenerS60S0400000_6.l0).getAnimatedFraction() * 0.25f));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.bot.BottomButtonComponent$doScaleAnimationV1$1$throwAnimator$1$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            ((ECDraweeView) aUListenerS60S0400000_6.l2).setVisibility(4);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS60S0400000_6 aUListenerS60S0400000_6, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Object animatedValue = ((ValueAnimator) aUListenerS60S0400000_6.l0).getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.Point");
            Point point = (Point) animatedValue;
            float animatedFraction = 1 - ((ValueAnimator) aUListenerS60S0400000_6.l0).getAnimatedFraction();
            WindowManager windowManager = (WindowManager) aUListenerS60S0400000_6.l1;
            if (windowManager != null) {
                ECDraweeView eCDraweeView = (ECDraweeView) aUListenerS60S0400000_6.l2;
                WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) aUListenerS60S0400000_6.l3;
                layoutParams.x = point.x;
                layoutParams.y = point.y;
                windowManager.updateViewLayout(eCDraweeView, layoutParams);
            }
            ((ECDraweeView) aUListenerS60S0400000_6.l2).setAlpha(animatedFraction);
            ((ECDraweeView) aUListenerS60S0400000_6.l2).setScaleX(0.3f - (((ValueAnimator) aUListenerS60S0400000_6.l0).getAnimatedFraction() * 0.25f));
            ((ECDraweeView) aUListenerS60S0400000_6.l2).setScaleY(0.3f - (((ValueAnimator) aUListenerS60S0400000_6.l0).getAnimatedFraction() * 0.25f));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.bot28.CartAnimationManager$doAddCartThrowAnimationOld$1$throwAnimator$1$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            ((ECDraweeView) aUListenerS60S0400000_6.l2).setVisibility(4);
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS60S0400000_6 aUListenerS60S0400000_6, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Object animatedValue = ((ValueAnimator) aUListenerS60S0400000_6.l0).getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.Point");
            Point point = (Point) animatedValue;
            float animatedFraction = 1 - ((ValueAnimator) aUListenerS60S0400000_6.l0).getAnimatedFraction();
            WindowManager windowManager = (WindowManager) aUListenerS60S0400000_6.l1;
            if (windowManager != null) {
                View view = (View) aUListenerS60S0400000_6.l2;
                WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) aUListenerS60S0400000_6.l3;
                layoutParams.x = point.x;
                layoutParams.y = point.y;
                windowManager.updateViewLayout(view, layoutParams);
            }
            if (animatedFraction <= 0.4d) {
                float f = animatedFraction + 0.4f;
                ((View) aUListenerS60S0400000_6.l2).setScaleX(f);
                ((View) aUListenerS60S0400000_6.l2).setScaleY(f);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.act1.PDPInstantHomeJumpBallActionHandler$doScaleAnimation$throwAnimator$1$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(th);
            View view2 = (View) aUListenerS60S0400000_6.l2;
            Intrinsics.checkNotNull(view2);
            view2.setVisibility(4);
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS60S0400000_6 aUListenerS60S0400000_6, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Object animatedValue = ((ValueAnimator) aUListenerS60S0400000_6.l0).getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.PointF");
            PointF pointF = (PointF) animatedValue;
            float animatedFraction = 1 - ((ValueAnimator) aUListenerS60S0400000_6.l0).getAnimatedFraction();
            WindowManager windowManager = (WindowManager) aUListenerS60S0400000_6.l1;
            if (windowManager != null) {
                ECDraweeView eCDraweeView = (ECDraweeView) aUListenerS60S0400000_6.l2;
                WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) aUListenerS60S0400000_6.l3;
                layoutParams.x = (int) pointF.x;
                layoutParams.y = (int) pointF.y;
                windowManager.updateViewLayout(eCDraweeView, layoutParams);
            }
            ((ECDraweeView) aUListenerS60S0400000_6.l2).setAlpha(animatedFraction);
            ((ECDraweeView) aUListenerS60S0400000_6.l2).setScaleX(0.3f - (((ValueAnimator) aUListenerS60S0400000_6.l0).getAnimatedFraction() * 0.25f));
            ((ECDraweeView) aUListenerS60S0400000_6.l2).setScaleY(0.3f - (((ValueAnimator) aUListenerS60S0400000_6.l0).getAnimatedFraction() * 0.25f));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ut.NewAddCartMotionHelper$newAddCartMotion$throwAnimator$1$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            ((ECDraweeView) aUListenerS60S0400000_6.l2).setVisibility(4);
            ECExceptionMonitor.ensureNotReachHere(th);
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS60S0400000_6 aUListenerS60S0400000_6, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Object animatedValue = ((ValueAnimator) aUListenerS60S0400000_6.l0).getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.Point");
            Point point = (Point) animatedValue;
            float animatedFraction = 1 - (((ValueAnimator) aUListenerS60S0400000_6.l0).getAnimatedFraction() * 0.8f);
            WindowManager windowManager = (WindowManager) aUListenerS60S0400000_6.l1;
            if (windowManager != null) {
                SimpleDraweeView simpleDraweeView = (SimpleDraweeView) aUListenerS60S0400000_6.l2;
                WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) aUListenerS60S0400000_6.l3;
                layoutParams.x = point.x;
                layoutParams.y = point.y;
                windowManager.updateViewLayout(simpleDraweeView, layoutParams);
            }
            ((SimpleDraweeView) aUListenerS60S0400000_6.l2).setAlpha(animatedFraction);
            ((SimpleDraweeView) aUListenerS60S0400000_6.l2).setScaleX(0.18f - (((ValueAnimator) aUListenerS60S0400000_6.l0).getAnimatedFraction() * 0.13f));
            ((SimpleDraweeView) aUListenerS60S0400000_6.l2).setScaleY(0.18f - (((ValueAnimator) aUListenerS60S0400000_6.l0).getAnimatedFraction() * 0.13f));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.SearchGridCommodityFragment$addCartSuccessAnim$1$throwAnimator$1$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            ((SimpleDraweeView) aUListenerS60S0400000_6.l2).setVisibility(4);
            EnsureManager.ensureNotReachHere(th);
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS60S0400000_6 aUListenerS60S0400000_6, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Object animatedValue = ((ValueAnimator) aUListenerS60S0400000_6.l0).getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.Point");
            Point point = (Point) animatedValue;
            float animatedFraction = 1 - (((ValueAnimator) aUListenerS60S0400000_6.l0).getAnimatedFraction() * 0.8f);
            WindowManager windowManager = (WindowManager) aUListenerS60S0400000_6.l1;
            if (windowManager != null) {
                SimpleDraweeView simpleDraweeView = (SimpleDraweeView) aUListenerS60S0400000_6.l2;
                WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) aUListenerS60S0400000_6.l3;
                layoutParams.x = point.x;
                layoutParams.y = point.y;
                windowManager.updateViewLayout(simpleDraweeView, layoutParams);
            }
            ((SimpleDraweeView) aUListenerS60S0400000_6.l2).setAlpha(animatedFraction);
            ((SimpleDraweeView) aUListenerS60S0400000_6.l2).setScaleX(0.18f - (((ValueAnimator) aUListenerS60S0400000_6.l0).getAnimatedFraction() * 0.13f));
            ((SimpleDraweeView) aUListenerS60S0400000_6.l2).setScaleY(0.18f - (((ValueAnimator) aUListenerS60S0400000_6.l0).getAnimatedFraction() * 0.13f));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.res.rib.ECSearchShoppingCartPresenter$addCartSuccessAnim$1$throwAnimator$1$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            ((SimpleDraweeView) aUListenerS60S0400000_6.l2).setVisibility(4);
            EnsureManager.ensureNotReachHere(th);
        }
    }

    public AUListenerS60S0400000_6(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
