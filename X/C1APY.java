package X;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import com.ss.android.ugc.aweme.profile.ui.widget.PinchImageView;

/* renamed from: X.1APY, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1APY extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
    public final float[] a;
    public final float[] b;
    public final float[] c = new float[9];
    public final /* synthetic */ PinchImageView d;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int i = 0;
        do {
            float[] fArr = this.c;
            float f = this.a[i];
            fArr[i] = f + ((this.b[i] - f) * fFloatValue);
            i++;
        } while (i < 9);
        this.d.f11919m.setValues(this.c);
        this.d.LJ();
        this.d.invalidate();
    }

    public C1APY(PinchImageView pinchImageView, Matrix matrix, Matrix matrix2, int i) {
        this.d = pinchImageView;
        float[] fArr = new float[9];
        this.a = fArr;
        float[] fArr2 = new float[9];
        this.b = fArr2;
        setFloatValues(0.0f, 1.0f);
        setDuration(200L);
        addUpdateListener(this);
        matrix.getValues(fArr);
        matrix2.getValues(fArr2);
    }
}
