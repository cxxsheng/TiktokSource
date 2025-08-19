package X;

import android.animation.ObjectAnimator;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06vs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1808106vs {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(float f, View view, boolean z) {
        float f2;
        if (view != null) {
            float[] fArr = new float[2];
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = f;
            }
            fArr[0] = f2;
            if (!z) {
                f = 1.0f;
            }
            fArr[1] = f;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", fArr);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            objectAnimatorOfFloat.setDuration(100L);
            objectAnimatorOfFloat.start();
        }
    }
}
