package X;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import com.ss.android.ugc.aweme.dsp.playlist.edit.PinchImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wx9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1804640wx9 extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
    public final float[] a;
    public final float[] b;
    public final float[] c;
    public final /* synthetic */ PinchImageView d;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        int i = 0;
        do {
            float[] fArr = this.c;
            float f = this.a[i];
            fArr[i] = f + ((this.b[i] - f) * fFloatValue);
            i++;
        } while (i < 9);
        this.d.g.setValues(this.c);
        this.d.LJ();
        this.d.invalidate();
    }

    public C1804640wx9(PinchImageView pinchImageView, Matrix start, Matrix end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        this.d = pinchImageView;
        float[] fArr = new float[9];
        this.a = fArr;
        float[] fArr2 = new float[9];
        this.b = fArr2;
        this.c = new float[9];
        setFloatValues(0.0f, 1.0f);
        setDuration(200L);
        addUpdateListener(this);
        start.getValues(fArr);
        end.getValues(fArr2);
    }
}
