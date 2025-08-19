package X;

import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.profile.ui.widget.PinchImageView;

/* renamed from: X.1APZ, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1APZ extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
    public final float[] a;
    public final /* synthetic */ PinchImageView b;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        PinchImageView pinchImageView = this.b;
        float[] fArr = this.a;
        boolean zLJIIZILJ = pinchImageView.LJIIZILJ(fArr[0], fArr[1]);
        float[] fArr2 = this.a;
        float f = fArr2[0] * 0.9f;
        fArr2[0] = f;
        float f2 = fArr2[1] * 0.9f;
        fArr2[1] = f2;
        if (zLJIIZILJ) {
            float f3 = 0.0f - f;
            float f4 = 0.0f - f2;
            if (((float) Math.sqrt((f3 * f3) + (f4 * f4))) >= 1.0f) {
                return;
            }
        }
        PinchImageView pinchImageView2 = this.b;
        if (pinchImageView2.h) {
            pinchImageView2.LJIILLIIL();
        }
        valueAnimator.cancel();
    }

    public C1APZ(PinchImageView pinchImageView, float f, float f2) {
        this.b = pinchImageView;
        setFloatValues(0.0f, 1.0f);
        setDuration(1000000L);
        addUpdateListener(this);
        this.a = new float[]{f, f2};
    }
}
