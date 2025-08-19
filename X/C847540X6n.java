package X;

import Y.ARunnableS356S0100000_20;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0X6n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C847540X6n extends FrameLayout {
    public TextView a;
    public TextView b;
    public ImageView c;
    public final List<AnimatorSet> d;
    public C21342218Xh e;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Iterator<AnimatorSet> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
        ((ArrayList) this.d).clear();
    }

    public final void LIZIZ() {
        TextView textView = this.a;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        final TextView textView3 = this.a;
        if (textView3 != null) {
            textView3.animate().translationYBy(-C0X7D.LIZIZ(144.5f, this)).setDuration(733L).setInterpolator(PathInterpolatorCompat.create(0.36f, 0.09f, 0.67f, 0.68f)).setListener(new AnimatorListenerAdapter() { // from class: X.0X6o
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    C847540X6n c847540X6n = this.a;
                    TextView textView4 = textView3;
                    float fLIZIZ = C0X7D.LIZIZ(22.5f, c847540X6n);
                    Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.33f, 0.0f, 0.46f, 0.92f);
                    Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(0.33f, 0f, 0.46f, 0.92f)");
                    Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.2f, 0.0f, 0.77f, 1.0f);
                    Intrinsics.checkNotNullExpressionValue(interpolatorCreate2, "create(0.2f, 0f, 0.77f, 1f)");
                    AnimatorSet animatorSetLIZ = C847540X6n.LIZ(textView4, fLIZIZ, interpolatorCreate, interpolatorCreate2);
                    animatorSetLIZ.start();
                    ((ArrayList) this.a.d).add(animatorSetLIZ);
                }
            }).start();
        }
        final TextView textView4 = this.b;
        if (textView4 != null) {
            textView4.animate().translationYBy(-C0X7D.LIZIZ(138.5f, this)).setDuration(800L).setInterpolator(PathInterpolatorCompat.create(0.36f, 0.07f, 0.73f, 1.0f)).setListener(new AnimatorListenerAdapter() { // from class: X.0X6p
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    C847540X6n c847540X6n = this.a;
                    TextView textView5 = textView4;
                    float fLIZIZ = C0X7D.LIZIZ(13.5f, c847540X6n);
                    Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.33f, 0.0f, 0.46f, 0.92f);
                    Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(0.33f, 0f, 0.46f, 0.92f)");
                    Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.2f, 0.0f, 0.77f, 1.0f);
                    Intrinsics.checkNotNullExpressionValue(interpolatorCreate2, "create(0.2f, 0f, 0.77f, 1f)");
                    AnimatorSet animatorSetLIZ = C847540X6n.LIZ(textView5, fLIZIZ, interpolatorCreate, interpolatorCreate2);
                    animatorSetLIZ.start();
                    ((ArrayList) this.a.d).add(animatorSetLIZ);
                }
            }).start();
        }
        final ImageView imageView2 = this.c;
        if (imageView2 != null) {
            imageView2.animate().translationYBy(-C0X7D.LIZIZ(190.5f, this)).setDuration(800L).setInterpolator(PathInterpolatorCompat.create(0.35f, 0.0f, 0.21f, 1.0f)).setListener(new AnimatorListenerAdapter() { // from class: X.0X6q
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    C847540X6n c847540X6n = this.a;
                    ImageView imageView3 = imageView2;
                    float fLIZIZ = C0X7D.LIZIZ(16.0f, c847540X6n);
                    Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f);
                    Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(0.33f, 0f, 0.67f, 1f)");
                    Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.2f, 0.0f, 0.77f, 1.0f);
                    Intrinsics.checkNotNullExpressionValue(interpolatorCreate2, "create(0.2f, 0f, 0.77f, 1f)");
                    AnimatorSet animatorSetLIZ = C847540X6n.LIZ(imageView3, fLIZIZ, interpolatorCreate, interpolatorCreate2);
                    animatorSetLIZ.start();
                    ((ArrayList) this.a.d).add(animatorSetLIZ);
                }
            }).start();
        }
        TimonTransmit.android_view_View_postDelayed(this, new ARunnableS356S0100000_20(this, 13), 800L);
    }

    public C847540X6n(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        this.d = new ArrayList();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.sli9.enh1.SplashEnhanceSlideView", "com_ss_android_ad_splash_slide_enhance_SplashEnhanceSlideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static AnimatorSet LIZ(View view, float f, Interpolator interpolator, Interpolator interpolator2) {
        float translationY = view.getTranslationY();
        float f2 = f + translationY;
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "translationY", translationY, f2).setDuration(666L);
        Intrinsics.checkNotNullExpressionValue(duration, "ofFloat(\n            tar…0 * 1000 / FPS).toLong())");
        duration.setInterpolator(interpolator);
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "translationY", f2, translationY).setDuration(666L);
        Intrinsics.checkNotNullExpressionValue(duration2, "ofFloat(\n            tar…0 * 1000 / FPS).toLong())");
        duration2.setInterpolator(interpolator2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(duration, duration2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03km
            public DelegateAnimatorListener _d_p;
            public boolean a;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                this.a = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                this.a = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (!this.a && animator != null) {
                    animator.start();
                }
            }
        });
        return animatorSet;
    }
}
