package X;

import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.tools.infini.imageadjust.InfiniPinchImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AOq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2182931AOq extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
    public final float[] a;
    public final /* synthetic */ InfiniPinchImageView b;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        InfiniPinchImageView infiniPinchImageView = this.b;
        float[] fArr = this.a;
        boolean zLJIILLIIL = infiniPinchImageView.LJIILLIIL(fArr[0], fArr[1]);
        float[] fArr2 = this.a;
        float f = fArr2[0] * 0.9f;
        fArr2[0] = f;
        float f2 = fArr2[1] * 0.9f;
        fArr2[1] = f2;
        if (zLJIILLIIL) {
            float f3 = 0.0f - f;
            float f4 = 0.0f - f2;
            if (((float) Math.sqrt((f3 * f3) + (f4 * f4))) >= 1.0f) {
                return;
            }
        }
        animation.cancel();
        this.b.LJIILIIL(false);
    }

    public C2182931AOq(InfiniPinchImageView infiniPinchImageView, float f, float f2) {
        this.b = infiniPinchImageView;
        setFloatValues(0.0f, 1.0f);
        setDuration(1000000L);
        addUpdateListener(this);
        this.a = new float[]{f, f2};
    }
}
