package X;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import com.ss.android.ugc.aweme.adjust.ui.PinchImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AOs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2182951AOs extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
    public final boolean a;
    public final float[] b;
    public final float[] c;
    public final float[] d;
    public final /* synthetic */ PinchImageView e;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        boolean z = false;
        int i = 0;
        do {
            float[] fArr = this.d;
            float f = this.b[i];
            fArr[i] = f + ((this.c[i] - f) * fFloatValue);
            i++;
        } while (i < 9);
        this.e.f8528m.setValues(this.d);
        if (fFloatValue == 1.0f) {
            if (this.e.getFirstInit()) {
                PinchImageView pinchImageView = this.e;
                InterfaceC2182781AOb interfaceC2182781AOb = pinchImageView.h;
                if (interfaceC2182781AOb != null) {
                    interfaceC2182781AOb.LIZ(pinchImageView.f8528m);
                }
                this.e.setFirstInit(false);
            }
            if (fFloatValue == 1.0f && this.a) {
                float f2 = C2182981AOv.LIZ(this.e.f8528m)[0];
                PinchImageView pinchImageView2 = this.e;
                InterfaceC2182851AOi interfaceC2182851AOi = pinchImageView2.f;
                if (interfaceC2182851AOi != null) {
                    if (pinchImageView2.e > f2) {
                        z = true;
                    }
                    interfaceC2182851AOi.LIZ(z);
                }
                this.e.e = f2;
            }
        }
        this.e.invalidate();
    }

    public C2182951AOs(PinchImageView pinchImageView, Matrix start, Matrix end, boolean z) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        this.e = pinchImageView;
        this.a = z;
        float[] fArr = new float[9];
        this.b = fArr;
        float[] fArr2 = new float[9];
        this.c = fArr2;
        this.d = new float[9];
        setFloatValues(0.0f, 1.0f);
        setDuration(200L);
        addUpdateListener(this);
        start.getValues(fArr);
        end.getValues(fArr2);
    }
}
