package X;

import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.adjust.ui.PinchImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AOr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2182941AOr extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
    public final float[] a;
    public final /* synthetic */ PinchImageView b;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        PinchImageView pinchImageView = this.b;
        float[] fArr = this.a;
        boolean zLJIILIIL = pinchImageView.LJIILIIL(fArr[0], fArr[1]);
        float[] fArr2 = this.a;
        float f = fArr2[0] * 0.9f;
        fArr2[0] = f;
        float f2 = fArr2[1] * 0.9f;
        fArr2[1] = f2;
        if (zLJIILIIL) {
            float f3 = 0.0f - f;
            float f4 = 0.0f - f2;
            if (((float) Math.sqrt((f3 * f3) + (f4 * f4))) >= 1.0f) {
                return;
            }
        }
        animation.cancel();
        PinchImageView.LJIIL(this.b, false, false, 3);
    }

    public C2182941AOr(PinchImageView pinchImageView, float f, float f2) {
        this.b = pinchImageView;
        setFloatValues(0.0f, 1.0f);
        setDuration(1000000L);
        addUpdateListener(this);
        this.a = new float[]{f, f2};
    }
}
