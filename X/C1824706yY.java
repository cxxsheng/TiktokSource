package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06yY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1824706yY {
    public static final /* synthetic */ int LIZ = 0;

    public static AnimatorSet LIZ(float f, float f2, View targetView) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(targetView, "scaleX", f, f2);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(targetView, "scaleY", f, f2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return animatorSet;
    }
}
