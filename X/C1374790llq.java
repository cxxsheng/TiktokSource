package X;

import Y.AUListenerS213S0100000_29;
import android.animation.ValueAnimator;
import android.widget.ProgressBar;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0llq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374790llq {
    public final ProgressBar LIZ;
    public final TextView LIZIZ;
    public final TextView LIZJ;
    public final ValueAnimator LIZLLL;
    public int LJ;

    public C1374790llq(ProgressBar progressBar, TextView loadingLeftText, TextView textView) {
        Intrinsics.checkNotNullParameter(loadingLeftText, "loadingLeftText");
        this.LIZ = progressBar;
        this.LIZIZ = loadingLeftText;
        this.LIZJ = textView;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(5, 99);
        valueAnimatorOfInt.setDuration(12000L);
        valueAnimatorOfInt.setRepeatCount(0);
        valueAnimatorOfInt.setInterpolator(new InterpolatorC699070RNm(0.46d, 0.0d, 0.18d));
        this.LIZLLL = valueAnimatorOfInt;
        valueAnimatorOfInt.addUpdateListener(new AUListenerS213S0100000_29(this, 109));
    }
}
