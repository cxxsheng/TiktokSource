package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.0sYA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1635390sYA {
    public static Animator LIZ(final View view, C0IU1 c0iu1, int i, int i2, float f, float f2, float f3, float f4, TimeInterpolator timeInterpolator) {
        final float translationX = view.getTranslationX();
        final float translationY = view.getTranslationY();
        if (((int[]) c0iu1.LIZIZ.getTag(R.id._05r_res_0x7f0ab077)) != null) {
            f = (r1[0] - i) + translationX;
            f2 = (r1[1] - i2) + translationY;
        }
        final int iRound = i + Math.round(f - translationX);
        final int iRound2 = i2 + Math.round(f2 - translationY);
        view.setTranslationX(f);
        view.setTranslationY(f2);
        if (f == f3 && f2 == f4) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f, f3), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f2, f4));
        final View view2 = c0iu1.LIZIZ;
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter(translationX, translationY, iRound, iRound2, view, view2) { // from class: X.08Jb
            public DelegateAnimatorListener _d_p;
            public final View a;
            public final View b;
            public final int c;
            public final int d;
            public int[] e;
            public float f;
            public float g;
            public final float h;
            public final float i;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.b.setTranslationX(this.h);
                this.b.setTranslationY(this.i);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public final void onAnimationResume(Animator animator) {
                this.b.setTranslationX(this.f);
                this.b.setTranslationY(this.g);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public final void onAnimationPause(Animator animator) {
                this.f = this.b.getTranslationX();
                this.g = this.b.getTranslationY();
                this.b.setTranslationX(this.h);
                this.b.setTranslationY(this.i);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                if (this.e == null) {
                    this.e = new int[2];
                }
                this.e[0] = Math.round(this.c + this.b.getTranslationX());
                this.e[1] = Math.round(this.d + this.b.getTranslationY());
                this.a.setTag(R.id._05r_res_0x7f0ab077, this.e);
            }

            {
                this.b = view;
                this.a = view2;
                this.c = iRound - Math.round(view.getTranslationX());
                this.d = iRound2 - Math.round(view.getTranslationY());
                this.h = translationX;
                this.i = translationY;
                int[] iArr = (int[]) view2.getTag(R.id._05r_res_0x7f0ab077);
                this.e = iArr;
                if (iArr != null) {
                    view2.setTag(R.id._05r_res_0x7f0ab077, null);
                }
            }
        };
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfPropertyValuesHolder, animatorListenerAdapter);
        objectAnimatorOfPropertyValuesHolder.addPauseListener(animatorListenerAdapter);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }
}
