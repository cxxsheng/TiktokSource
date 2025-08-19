package X;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.PinchImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1804470wws extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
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
        int i = 0;
        do {
            float[] fArr = this.d;
            float f = this.b[i];
            fArr[i] = f + ((this.c[i] - f) * fFloatValue);
            i++;
        } while (i < 9);
        this.e.k.setValues(this.d);
        if (fFloatValue == 1.0f) {
            if (this.e.getFirstInit()) {
                this.e.getClass();
                this.e.setFirstInit(false);
            }
            if (fFloatValue == 1.0f && this.a) {
                C1804480wwt.LIZ(this.e.k);
                InterfaceC1804520wwx interfaceC1804520wwx = this.e.e;
                if (interfaceC1804520wwx != null) {
                    interfaceC1804520wwx.LLILIL();
                }
                this.e.getClass();
            }
        }
        this.e.invalidate();
    }

    public C1804470wws(PinchImageView pinchImageView, Matrix start, Matrix end, boolean z) {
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
