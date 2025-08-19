package X;

import Y.AUListenerS229S0100000_47;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FlingAnimation;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.1CT7, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CT7 {
    public final C1CTK LIZ = new Object() { // from class: X.1CTK
    };

    public final C1CT8 LIZ() {
        C1CT8 c1ct8 = new C1CT8(1);
        c1ct8.LIZIZ = new C1CTJ() { // from class: X.1CTC
            @Override // X.C1CTJ
            public final void LIZ(C1CT8 c1ct82) {
                this.LIZ.getClass();
                c1ct82.LIZIZ(0.0f, 1);
            }
        };
        c1ct8.LIZJ = new C1CTG(this);
        C1CTB c1ctb = new C1CTB();
        c1ctb.LIZ = new C1CTF(this);
        c1ctb.LIZJ = new C1CT2() { // from class: X.1CT3
            @Override // X.C1CT2
            public final void LIZ(final C1CT8 c1ct82, View view, int i, int i2) {
                String str;
                if ((c1ct82.LIZ & 12) != 0) {
                    str = "translationY";
                } else {
                    str = "translationX";
                }
                this.LIZ.getClass();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, str, view.getTranslationX(), 0.0f);
                objectAnimatorOfFloat.addUpdateListener(new AUListenerS229S0100000_47(c1ct82, 5));
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1CT4
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        super.onAnimationCancel(animator);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        C1CT8 c1ct83 = c1ct82;
                        c1ct83.LJII = true;
                        c1ct83.LIZIZ(0.0f, 6);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        super.onAnimationStart(animator);
                        c1ct82.LJII = false;
                    }
                });
                objectAnimatorOfFloat.setDuration(200L);
                objectAnimatorOfFloat.start();
            }
        };
        c1ctb.LIZIZ = new C1CT2() { // from class: X.1CSf
            @Override // X.C1CT2
            public final void LIZ(final C1CT8 c1ct82, View view, int i, int i2) {
                DynamicAnimation.ViewProperty viewProperty;
                int iMin;
                int i3 = c1ct82.LIZ;
                boolean z = false;
                c1ct82.LJII = false;
                this.LIZ.getClass();
                float translationX = view.getTranslationX();
                int iLIZIZ = C1CT7.LIZIZ(c1ct82.LIZ, c1ct82.LJFF);
                if ((i3 & 12) != 0) {
                    z = true;
                    i = i2;
                }
                int i4 = i3 & 5;
                int iAbs = Math.abs(i);
                if (i4 == 0) {
                    iAbs = -iAbs;
                }
                if (z) {
                    viewProperty = DynamicAnimation.TRANSLATION_Y;
                } else {
                    viewProperty = DynamicAnimation.TRANSLATION_X;
                }
                FlingAnimation flingAnimation = new FlingAnimation(view, viewProperty);
                float f = iLIZIZ;
                flingAnimation.setMinValue(Math.min(translationX, f));
                flingAnimation.setMaxValue(Math.max(translationX, f));
                flingAnimation.setFriction(0.1f);
                if (iAbs > 0) {
                    iMin = Math.max(iAbs, 7000);
                } else {
                    iMin = Math.min(iAbs, -7000);
                }
                flingAnimation.setStartVelocity(iMin);
                flingAnimation.addUpdateListener(new DynamicAnimation.OnAnimationUpdateListener() { // from class: X.1CSh
                    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
                    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f2, float f3) {
                        c1ct82.LIZIZ((f2 * 1.0f) / C1CT7.LIZIZ(r2.LIZ, r2.LJFF), 4);
                    }
                });
                flingAnimation.addEndListener(new DynamicAnimation.OnAnimationEndListener() { // from class: X.1CSi
                    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
                    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z2, float f2, float f3) {
                        c1ct82.LJFF.getActivity().overridePendingTransition(R.anim.__res_0x7f010258, R.anim.__res_0x7f010258);
                        c1ct82.LJFF.setBackgroundDrawable(null);
                        C1CT8 c1ct83 = c1ct82;
                        c1ct83.LJII = true;
                        c1ct83.LIZIZ(1.0f, 5);
                        int childCount = c1ct82.LJFF.getChildCount();
                        if (childCount >= 2) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViews(c1ct82.LJFF, 1, childCount - 1);
                        }
                    }
                });
                flingAnimation.start();
            }
        };
        c1ct8.LIZLLL = c1ctb;
        return c1ct8;
    }

    public static int LIZIZ(int i, C1CT6 c1ct6) {
        int height;
        if ((i & 1) != 0) {
            return c1ct6.getWidth();
        }
        if ((i & 2) != 0) {
            height = c1ct6.getWidth();
        } else {
            if ((i & 4) != 0) {
                return c1ct6.getHeight();
            }
            if ((i & 8) != 0) {
                height = c1ct6.getHeight();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("illegal directFrom: ");
                sb.append(Integer.toBinaryString(i));
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        return -height;
    }
}
