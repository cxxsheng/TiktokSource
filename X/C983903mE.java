package X;

import android.animation.ObjectAnimator;
import android.view.animation.LinearInterpolator;
import com.ss.android.ugc.aweme.base.ui.TagLayout;

/* renamed from: X.03mE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C983903mE {
    public static void LIZ(TagLayout tagLayout, float f) {
        tagLayout.setAlpha(f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(tagLayout, "alpha", tagLayout.getAlpha(), 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.start();
    }
}
