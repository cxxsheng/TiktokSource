package X;

import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;

/* renamed from: X.0Wlc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C836930Wlc {
    public static Animation LIZ() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.85f, 1.0f, 0.85f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(80L);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.85f, 1.0f, 0.85f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation2.setStartOffset(40L);
        scaleAnimation2.setDuration(120L);
        AnimationSet animationSet = new AnimationSet(false);
        animationSet.setInterpolator(new InterpolatorC836940Wld(0.33f, 1.0f, 0.68f, 1.0f));
        animationSet.addAnimation(scaleAnimation);
        animationSet.addAnimation(scaleAnimation2);
        return animationSet;
    }
}
