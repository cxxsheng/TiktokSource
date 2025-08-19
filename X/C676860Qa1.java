package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qa1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C676860Qa1 {
    public static final /* synthetic */ int LIZ = 0;

    public static Animator LIZ(float f, View target) {
        Intrinsics.checkNotNullParameter(target, "target");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(target, "translationY", target.getTranslationY(), f);
        objectAnimatorOfFloat.setDuration(300L);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }
}
