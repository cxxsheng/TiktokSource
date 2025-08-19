package X;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import java.lang.ref.WeakReference;

/* renamed from: X.03uJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1034003uJ {
    public WeakReference<AnimatorSet> LIZ;
    public WeakReference<ValueAnimator> LIZIZ;

    public final void LIZ() {
        ValueAnimator valueAnimator;
        AnimatorSet animatorSet;
        WeakReference<AnimatorSet> weakReference = this.LIZ;
        this.LIZ = null;
        if (weakReference != null && (animatorSet = weakReference.get()) != null && animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        WeakReference<ValueAnimator> weakReference2 = this.LIZIZ;
        this.LIZIZ = null;
        if (weakReference2 != null && (valueAnimator = weakReference2.get()) != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
    }
}
