package X;

import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.android.ec.hybrid.ui.ECMediaWrapperForLynx;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O5J, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O5J {
    public final String LIZ;
    public final View LIZIZ;
    public final Integer LIZJ;
    public final ValueAnimator LIZLLL;
    public final int LJ;

    public C0O5J(String baseColor, ECMediaWrapperForLynx targetView, Integer num, ValueAnimator valueAnimator, int i) {
        Intrinsics.checkNotNullParameter(baseColor, "baseColor");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        this.LIZ = baseColor;
        this.LIZIZ = targetView;
        this.LIZJ = num;
        this.LIZLLL = valueAnimator;
        this.LJ = i;
    }
}
