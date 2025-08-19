package X;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import t.TimonTransmit;

/* renamed from: X.1Dut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2275281Dut {
    public final Animation LIZ;
    public final Animator LIZIZ;
    public C2275311Duw LIZJ;

    public final void LIZIZ() {
        Animation animation = this.LIZ;
        if (animation != null) {
            animation.cancel();
            this.LIZ.reset();
            C2275311Duw c2275311Duw = this.LIZJ;
            if (c2275311Duw != null && !c2275311Duw.LIZIZ) {
                c2275311Duw.LIZIZ = true;
                c2275311Duw.LIZ.run();
                return;
            }
            return;
        }
        Animator animator = this.LIZIZ;
        if (animator == null) {
            return;
        }
        animator.end();
    }

    public C2275281Dut(Animator animator) {
        this.LIZIZ = animator;
    }

    public C2275281Dut(Animation animation) {
        this.LIZ = animation;
    }

    public final void LJ(View view) {
        Animation animation = this.LIZ;
        if (animation != null) {
            view.startAnimation(animation);
            return;
        }
        Animator animator = this.LIZIZ;
        if (animator == null) {
            return;
        }
        animator.setTarget(view);
        this.LIZIZ.start();
    }

    public final void LIZ(Runnable runnable) {
        this.LIZJ = new C2275311Duw(runnable);
        Animation animation = this.LIZ;
        if (animation != null) {
            animation.setAnimationListener(new Animation.AnimationListener() { // from class: X.1Duv
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation2) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation2) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation2) {
                    C2275311Duw c2275311Duw = this.a.LIZJ;
                    if (!c2275311Duw.LIZIZ) {
                        c2275311Duw.LIZIZ = true;
                        c2275311Duw.LIZ.run();
                    }
                    animation2.setAnimationListener(null);
                }
            });
            return;
        }
        Animator animator = this.LIZIZ;
        if (animator == null) {
            return;
        }
        TimonTransmit.android_animation_Animator_addListener(animator, new AnimatorListenerAdapter() { // from class: X.1Duu
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                super.onAnimationEnd(animator2);
                C2275311Duw c2275311Duw = this.a.LIZJ;
                if (!c2275311Duw.LIZIZ) {
                    c2275311Duw.LIZIZ = true;
                    c2275311Duw.LIZ.run();
                }
                TimonTransmit.android_animation_Animator_removeListener(this.a.LIZIZ, this);
            }
        });
    }

    public static void LIZLLL(Animation animation) {
        Interpolator interpolator = animation.getInterpolator();
        if (interpolator != null) {
            if (interpolator instanceof InterpolatorC2275321Dux) {
                animation.setInterpolator(((InterpolatorC2275321Dux) interpolator).LIZ);
            } else {
                animation.setInterpolator(new InterpolatorC2275321Dux(interpolator));
            }
        } else {
            animation.setInterpolator(new InterpolatorC2275321Dux());
        }
        if (animation instanceof AnimationSet) {
            List<Animation> animations = ((AnimationSet) animation).getAnimations();
            for (int i = 0; i < animations.size(); i++) {
                LIZLLL(animations.get(i));
            }
        }
    }

    public static C2275281Dut LIZJ(int i, Activity activity) throws Resources.NotFoundException {
        boolean zEquals = "anim".equals(activity.getResources().getResourceTypeName(i));
        if (zEquals) {
            try {
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(activity, i);
                if (animationLoadAnimation != null) {
                    return new C2275281Dut(animationLoadAnimation);
                }
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.sce.ani1.AnimationOrAnimator", "loadAnimation", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                throw e;
            } catch (RuntimeException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sce.ani1.AnimationOrAnimator", "loadAnimation", "java/lang/RuntimeException", ProfileManager.VERSION);
            }
        } else {
            try {
                Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(activity, i);
                if (animatorLoadAnimator != null) {
                    return new C2275281Dut(animatorLoadAnimator);
                }
            } catch (RuntimeException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.sce.ani1.AnimationOrAnimator", "loadAnimation", "java/lang/RuntimeException", ProfileManager.VERSION);
                if (!zEquals) {
                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(activity, i);
                    if (animationLoadAnimation2 != null) {
                        return new C2275281Dut(animationLoadAnimation2);
                    }
                } else {
                    throw e3;
                }
            }
        }
        throw new IllegalArgumentException("resource is error");
    }
}
