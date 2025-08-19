package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0e4n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class ViewOnTouchListenerC1079020e4n implements View.OnTouchListener, ScaleGestureDetector.OnScaleGestureListener {
    public static long i;
    public static final Keva j = Keva.getRepo("double_column_guide_keva");
    public final Activity a;
    public final Function0<Unit> b;
    public final ViewGroup c;
    public View d;
    public SimpleDraweeView e;
    public boolean f;
    public final ScaleGestureDetector g;
    public final Lazy h;

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
    }

    public final void LIZ() {
        View view;
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            if (this.f && (view = this.d) != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat.setInterpolator(new InterpolatorC699100RNp(0.455f, 0.03f, 0.515f, 0.955f));
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0e4m
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        View view2;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ViewOnTouchListenerC1079020e4n viewOnTouchListenerC1079020e4n = this.a;
                        if (viewOnTouchListenerC1079020e4n.f && (view2 = viewOnTouchListenerC1079020e4n.d) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewOnTouchListenerC1079020e4n.c, view2);
                            viewOnTouchListenerC1079020e4n.f = false;
                        }
                    }
                });
                objectAnimatorOfFloat.setDuration(260L).start();
                return;
            }
            return;
        }
        throw new IllegalStateException("call in main thread. ");
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        if (detector.getScaleFactor() < 1.0f) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - i >= 500) {
                i = jCurrentTimeMillis;
                LIZ();
                this.b.invoke();
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent != null) {
            if (motionEvent.getPointerCount() == 2) {
                this.g.onTouchEvent(motionEvent);
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 1 || actionMasked == 3) {
                LIZ();
                return true;
            }
        }
        return true;
    }

    public ViewOnTouchListenerC1079020e4n(FragmentActivity activity, Function0 pinchAction) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pinchAction, "pinchAction");
        this.a = activity;
        this.b = pinchAction;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
        this.c = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        this.g = new ScaleGestureDetector(activity, this);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 464));
    }
}
