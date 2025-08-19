package X;

import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.dsp.playlist.edit.PinchImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wxA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1804650wxA extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
    public final float[] a;
    public final /* synthetic */ PinchImageView b;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        PinchImageView pinchImageView = this.b;
        float[] fArr = this.a;
        boolean zLJIJ = pinchImageView.LJIJ(fArr[0], fArr[1]);
        float[] fArr2 = this.a;
        float f = fArr2[0] * 0.9f;
        fArr2[0] = f;
        float f2 = fArr2[1] * 0.9f;
        fArr2[1] = f2;
        if (zLJIJ) {
            float f3 = 0.0f - f;
            float f4 = 0.0f - f2;
            if (((float) Math.sqrt((f3 * f3) + (f4 * f4))) >= 1.0f) {
                return;
            }
        }
        animation.cancel();
    }

    public C1804650wxA(PinchImageView pinchImageView, float f, float f2) {
        this.b = pinchImageView;
        setFloatValues(0.0f, 1.0f);
        setDuration(1000000L);
        addUpdateListener(this);
        this.a = new float[]{f, f2};
    }
}
