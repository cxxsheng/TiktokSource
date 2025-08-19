package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.05XI, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05XI {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(AnimatorSet animatorSet, Animator.AnimatorListener animatorListener, Animator... items) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (animatorSet == null) {
            return;
        }
        animatorSet.cancel();
        animatorSet.removeAllListeners();
        if (animatorListener != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet, animatorListener);
        }
        animatorSet.playTogether((Animator[]) Arrays.copyOf(items, items.length));
        animatorSet.start();
    }
}
