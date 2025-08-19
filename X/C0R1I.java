package X;

import Y.AUListenerS1S0112000_16;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0R1I, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R1I {
    public static final int LIZIZ(float f, int i, int i2) {
        float f2 = ((i >> 24) & 255) / 255.0f;
        float fPow = (float) Math.pow(((i >> 16) & 255) / 255.0f, 2.2d);
        float fPow2 = (float) Math.pow(((i >> 8) & 255) / 255.0f, 2.2d);
        float fPow3 = (float) Math.pow((i & 255) / 255.0f, 2.2d);
        float fPow4 = (float) Math.pow(((i2 >> 16) & 255) / 255.0f, 2.2d);
        float fPow5 = fPow2 + ((((float) Math.pow(((i2 >> 8) & 255) / 255.0f, 2.2d)) - fPow2) * f);
        float fPow6 = fPow3 + (f * (((float) Math.pow((i2 & 255) / 255.0f, 2.2d)) - fPow3));
        return (Math.round(((float) Math.pow(fPow + ((fPow4 - fPow) * f), 0.45454545454545453d)) * 255.0f) << 16) | (Math.round((f2 + (((((i2 >> 24) & 255) / 255.0f) - f2) * f)) * 255.0f) << 24) | (Math.round(((float) Math.pow(fPow5, 0.45454545454545453d)) * 255.0f) << 8) | Math.round(((float) Math.pow(fPow6, 0.45454545454545453d)) * 255.0f);
    }

    public static final ObjectAnimator LIZJ(StyleTextView styleTextView, int i, int i2, Animator.AnimatorListener animatorListener) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(styleTextView, "alpha", 0.0f, 1.0f).setDuration(200L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        duration.addUpdateListener(new AUListenerS1S0112000_16(i, i2, styleTextView, 1));
        TimonTransmit.android_animation_Animator_addListener(duration, animatorListener);
        duration.setStartDelay(0L);
        duration.start();
        return duration;
    }

    public static final ObjectAnimator LIZ(StyleTextView styleTextView, boolean z, int i, int i2, long j, Animator.AnimatorListener animatorListener) {
        float f;
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
            f2 = 1.0f;
        } else {
            f = 1.0f;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(styleTextView, "alpha", f, f2).setDuration(200L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        duration.addUpdateListener(new AUListenerS1S0112000_16(i, i2, styleTextView, z, 0));
        if (animatorListener != null) {
            TimonTransmit.android_animation_Animator_addListener(duration, animatorListener);
        }
        duration.setStartDelay(j);
        duration.start();
        return duration;
    }
}
