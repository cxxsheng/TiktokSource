package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X2P, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X2P {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.animation.Animator LIZ(android.view.View r8, com.bytedance.locallife.aweme.groupon.struct.AnimationConfig r9) {
        /*
            java.lang.String r0 = "targetView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r7 = 1
            r6 = 0
            if (r9 == 0) goto L54
            float r0 = r9.getTargetScale()
            java.lang.Float r2 = java.lang.Float.valueOf(r0)
            float r1 = r2.floatValue()
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L54
            float r5 = r2.floatValue()
        L1e:
            android.view.animation.PathInterpolator r4 = new android.view.animation.PathInterpolator
            r1 = 1043207291(0x3e2e147b, float:0.17)
            r0 = 1059816735(0x3f2b851f, float:0.67)
            r2 = 1065353216(0x3f800000, float:1.0)
            r4.<init>(r1, r1, r0, r2)
            android.animation.AnimatorSet r3 = LIZIZ(r2, r5, r8)
            r3.setInterpolator(r4)
            r0 = 200(0xc8, double:9.9E-322)
            r3.setDuration(r0)
            android.animation.AnimatorSet r2 = LIZIZ(r5, r2, r8)
            r2.setInterpolator(r4)
            r2.setDuration(r0)
            r2.setStartDelay(r0)
            android.animation.AnimatorSet r1 = new android.animation.AnimatorSet
            r1.<init>()
            r0 = 2
            android.animation.Animator[] r0 = new android.animation.Animator[r0]
            r0[r6] = r3
            r0[r7] = r2
            r1.playSequentially(r0)
            return r1
        L54:
            r5 = 1067450368(0x3fa00000, float:1.25)
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0X2P.LIZ(android.view.View, com.bytedance.locallife.aweme.groupon.struct.AnimationConfig):android.animation.Animator");
    }

    public static AnimatorSet LIZIZ(float f, float f2, View targetView) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(targetView, "scaleX", f, f2);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(targetView, "scaleY", f, f2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return animatorSet;
    }

    public static AnimatorSet LIZJ(View targetView, Pair paramX, Pair paramY) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(paramX, "paramX");
        Intrinsics.checkNotNullParameter(paramY, "paramY");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(targetView, "translationX", ((Number) paramX.getFirst()).floatValue(), ((Number) paramX.getSecond()).floatValue());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(targetView, "translationY", ((Number) paramY.getFirst()).floatValue(), ((Number) paramY.getSecond()).floatValue());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return animatorSet;
    }
}
