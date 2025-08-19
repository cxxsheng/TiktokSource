package Y;

import X.C542540L9l;
import X.C696280RCt;
import X.C718540S0j;
import X.C719410S3s;
import X.C719420S3t;
import X.C719480S3z;
import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AUListenerS0S0114001_17 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f6;
    public int i2;
    public int i3;
    public int i4;
    public int i5;
    public Object l0;
    public boolean z1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS0S0114001_17 aUListenerS0S0114001_17, ValueAnimator animation) {
        float[] fArr;
        Intrinsics.checkNotNullParameter(animation, "animation");
        C719410S3s c719410S3s = (C719410S3s) aUListenerS0S0114001_17.l0;
        float animatedFraction = animation.getAnimatedFraction();
        boolean z = aUListenerS0S0114001_17.z1;
        c719410S3s.getClass();
        if (z) {
            animatedFraction = 1 - animatedFraction;
        }
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        C719410S3s c719410S3s2 = (C719410S3s) aUListenerS0S0114001_17.l0;
        int i = aUListenerS0S0114001_17.i2;
        int i2 = aUListenerS0S0114001_17.i3;
        c719410S3s2.getClass();
        if (C542540L9l.LIZIZ(i2, i)) {
            float f = aUListenerS0S0114001_17.f6 * fFloatValue;
            fArr = new float[]{f, (aUListenerS0S0114001_17.i4 - f) / 2, (aUListenerS0S0114001_17.i5 - AVScreenAdaptPresenter.LIZ.LIZLLL()) * animatedFraction};
        } else {
            float f2 = aUListenerS0S0114001_17.f6 * fFloatValue;
            fArr = new float[]{f2, (aUListenerS0S0114001_17.i4 - f2) / 2, 0.0f};
        }
        float f3 = fArr[0];
        int i3 = (int) fArr[1];
        int i4 = (int) fArr[2];
        int i5 = (int) f3;
        int i6 = (int) fFloatValue;
        ((C719410S3s) aUListenerS0S0114001_17.l0).LIZIZ.LJLLJ(i3, i4, i5, i6);
        ((C719410S3s) aUListenerS0S0114001_17.l0).LJ.invoke(Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6));
        C719410S3s c719410S3s3 = (C719410S3s) aUListenerS0S0114001_17.l0;
        float f4 = (fFloatValue * 1.0f) / aUListenerS0S0114001_17.i2;
        if (c719410S3s3.LJIIIIZZ == Integer.MAX_VALUE && f4 == 1.0f) {
            c719410S3s3.LJIIIIZZ = i4;
        }
        c719410S3s3.LIZJ.invoke(Float.valueOf(f4), Float.valueOf(i3), Float.valueOf((i4 - c719410S3s3.LJIIIIZZ) + c719410S3s3.LJI));
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0114001_17 aUListenerS0S0114001_17, ValueAnimator animation) {
        float[] fArr;
        Intrinsics.checkNotNullParameter(animation, "animation");
        C719420S3t c719420S3t = (C719420S3t) aUListenerS0S0114001_17.l0;
        float animatedFraction = animation.getAnimatedFraction();
        boolean z = aUListenerS0S0114001_17.z1;
        c719420S3t.getClass();
        if (z) {
            animatedFraction = 1 - animatedFraction;
        }
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        C719420S3t c719420S3t2 = (C719420S3t) aUListenerS0S0114001_17.l0;
        int i = aUListenerS0S0114001_17.i2;
        int i2 = aUListenerS0S0114001_17.i3;
        c719420S3t2.getClass();
        if (C542540L9l.LIZIZ(i2, i)) {
            float f = aUListenerS0S0114001_17.f6 * fFloatValue;
            fArr = new float[]{f, (aUListenerS0S0114001_17.i4 - f) / 2, (aUListenerS0S0114001_17.i5 - AVScreenAdaptPresenter.LIZ.LIZLLL()) * animatedFraction};
        } else {
            float f2 = aUListenerS0S0114001_17.f6 * fFloatValue;
            fArr = new float[]{f2, (aUListenerS0S0114001_17.i4 - f2) / 2, 0.0f};
        }
        float f3 = fArr[0];
        int i3 = (int) fArr[1];
        int i4 = (int) fArr[2];
        int i5 = (int) f3;
        int i6 = (int) fFloatValue;
        ((C719420S3t) aUListenerS0S0114001_17.l0).LIZIZ.LJLLJ(i3, i4, i5, i6);
        ((C719420S3t) aUListenerS0S0114001_17.l0).LJ.invoke(Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6));
        C719420S3t c719420S3t3 = (C719420S3t) aUListenerS0S0114001_17.l0;
        float f4 = (fFloatValue * 1.0f) / aUListenerS0S0114001_17.i2;
        if (c719420S3t3.LJIIIIZZ == Integer.MAX_VALUE && f4 == 1.0f) {
            c719420S3t3.LJIIIIZZ = i4;
        }
        c719420S3t3.LIZJ.invoke(Float.valueOf(f4), Float.valueOf(i3), Float.valueOf((i4 - c719420S3t3.LJIIIIZZ) + c719420S3t3.LJI));
    }

    public static final void onAnimationUpdate$2(AUListenerS0S0114001_17 aUListenerS0S0114001_17, ValueAnimator valueAnimator) {
        float[] fArr;
        C719480S3z c719480S3z = (C719480S3z) aUListenerS0S0114001_17.l0;
        boolean z = aUListenerS0S0114001_17.z1;
        int i = aUListenerS0S0114001_17.i2;
        int i2 = aUListenerS0S0114001_17.i3;
        float f = aUListenerS0S0114001_17.f6;
        int i3 = aUListenerS0S0114001_17.i4;
        int i4 = aUListenerS0S0114001_17.i5;
        c719480S3z.getClass();
        float animatedFraction = valueAnimator.getAnimatedFraction();
        if (z) {
            animatedFraction = 1.0f - animatedFraction;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (C542540L9l.LIZIZ(i2, i)) {
            float f2 = f * fFloatValue;
            fArr = new float[]{f2, (i3 - f2) / 2.0f, (i4 - AVScreenAdaptPresenter.LIZ.LIZLLL()) * animatedFraction};
        } else {
            float f3 = f * fFloatValue;
            fArr = new float[]{f3, (i3 - f3) / 2.0f, 0.0f};
        }
        float f4 = fArr[0];
        int i5 = (int) fArr[1];
        int i6 = (int) fArr[2];
        int i7 = (int) f4;
        int i8 = (int) fFloatValue;
        c719480S3z.d.LJIJJ.LJLLJ(i5, i6, i7, i8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) c719480S3z.g.getLayoutParams();
        layoutParams.leftMargin = i5;
        layoutParams.topMargin = i6;
        layoutParams.width = i7;
        layoutParams.height = i8;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c719480S3z.g, layoutParams);
        float f5 = (fFloatValue * 1.0f) / i;
        if (c719480S3z.f2134m == Integer.MAX_VALUE && C696280RCt.LIZ(f5, 1.0f, 1.0E-5f)) {
            c719480S3z.f2134m = i6;
        }
        c719480S3z.l.Zk1(f5, i5, (i6 - c719480S3z.f2134m) + c719480S3z.n);
        C718540S0j.LIZ = i5;
        C718540S0j.LIZIZ = i6;
        C718540S0j.LIZJ = i7;
        C718540S0j.LIZLLL = i8;
    }

    public AUListenerS0S0114001_17(Object obj, boolean z, int i, int i2, float f, int i3, int i4, int i5) {
        this.$t = i5;
        this.l0 = obj;
        this.z1 = z;
        this.i2 = i;
        this.i3 = i2;
        this.f6 = f;
        this.i4 = i3;
        this.i5 = i4;
    }
}
