package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.03bD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C915603bD {
    public static int LIZ;
    public static int LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static int LJFF;

    public static void LIZ(final View view, boolean z) {
        ObjectAnimator objectAnimatorOfFloat;
        if (view == null) {
            return;
        }
        if (z) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(targetView, \"alpha\", 0f, 1f)");
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03aK
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    if (view.getVisibility() == 8) {
                        view.setVisibility(0);
                    }
                }
            });
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(targetView, \"alpha\", 1f, 0f)");
        }
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.setStartDelay(0);
        objectAnimatorOfFloat.start();
    }

    public static void LIZIZ(final View view, int i, boolean z) {
        ObjectAnimator objectAnimatorOfFloat;
        if (view == null) {
            return;
        }
        if (z) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", -i);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(targetView, \"tra…ionY\", -height.toFloat())");
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03aL
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    if (view.getVisibility() == 8) {
                        view.setVisibility(0);
                    }
                }
            });
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", i);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(targetView, \"tra…tionY\", height.toFloat())");
        }
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.setStartDelay(0);
        objectAnimatorOfFloat.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.animation.AnimatorSet LIZJ(android.view.View r8, int r9, boolean r10, boolean r11) {
        /*
            android.animation.AnimatorSet r2 = new android.animation.AnimatorSet
            r2.<init>()
            java.lang.String r6 = "translationY"
            java.lang.String r1 = "alpha"
            r7 = 0
            r4 = 1
            r5 = 2
            if (r10 == 0) goto L43
            float[] r0 = new float[r5]
            r0 = {x0066: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofFloat(r8, r1, r0)
            java.lang.String r0 = "ofFloat(targetView, \"alpha\", 0f, 1f)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            if (r11 != 0) goto L5d
            float[] r1 = new float[r5]
            float r0 = (float) r9
            r1[r7] = r0
            r0 = 0
            r1[r4] = r0
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofFloat(r8, r6, r1)
        L2a:
            if (r1 == 0) goto L5d
            android.animation.Animator[] r0 = new android.animation.Animator[r5]
            r0[r7] = r3
            r0[r4] = r1
            r2.playTogether(r0)
        L35:
            android.view.animation.AccelerateDecelerateInterpolator r0 = new android.view.animation.AccelerateDecelerateInterpolator
            r0.<init>()
            r2.setInterpolator(r0)
            r0 = 300(0x12c, double:1.48E-321)
            r2.setDuration(r0)
            return r2
        L43:
            float[] r0 = new float[r5]
            r0 = {x006e: FILL_ARRAY_DATA , data: [1065353216, 0} // fill-array
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofFloat(r8, r1, r0)
            java.lang.String r0 = "ofFloat(targetView, \"alpha\", 1f, 0f)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            if (r11 != 0) goto L5d
            float[] r1 = new float[r4]
            float r0 = (float) r9
            r1[r7] = r0
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofFloat(r8, r6, r1)
            goto L2a
        L5d:
            android.animation.Animator[] r0 = new android.animation.Animator[r4]
            r0[r7] = r3
            r2.playTogether(r0)
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C915603bD.LIZJ(android.view.View, int, boolean, boolean):android.animation.AnimatorSet");
    }
}
