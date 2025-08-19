package X;

import android.animation.ValueAnimator;

/* renamed from: X.183V, reason: invalid class name */
/* loaded from: classes39.dex */
public class C183V extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
    public final float[] a;
    public final /* synthetic */ C2183041APb b;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        C2183041APb c2183041APb = this.b;
        float[] fArr = this.a;
        boolean zLJIILIIL = c2183041APb.LJIILIIL(fArr[0], fArr[1]);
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
        valueAnimator.cancel();
    }

    public C183V(C2183041APb c2183041APb, float f, float f2) {
        this.b = c2183041APb;
        setFloatValues(0.0f, 1.0f);
        setDuration(1000000L);
        addUpdateListener(this);
        this.a = new float[]{f, f2};
    }
}
