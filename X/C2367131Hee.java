package X;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.bytedance.lottie.LottieComposition;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2367131Hee<T> {
    public final LottieComposition LIZ;
    public final T LIZIZ;
    public final T LIZJ;
    public final Interpolator LIZLLL;
    public final float LJ;
    public Float LJFF;
    public float LJI;
    public float LJII;
    public PointF LJIIIIZZ;
    public PointF LJIIIZ;

    public final float LIZIZ() {
        LottieComposition lottieComposition = this.LIZ;
        if (lottieComposition == null) {
            return 0.0f;
        }
        if (this.LJI == Float.MIN_VALUE) {
            float f = this.LJ;
            float f2 = lottieComposition.LJIIIZ;
            this.LJI = (f - f2) / (lottieComposition.LJIIJ - f2);
        }
        return this.LJI;
    }

    public final float LIZ() {
        if (this.LIZ == null) {
            return 1.0f;
        }
        if (this.LJII == Float.MIN_VALUE) {
            if (this.LJFF == null) {
                this.LJII = 1.0f;
            } else {
                float fLIZIZ = LIZIZ();
                float fFloatValue = this.LJFF.floatValue() - this.LJ;
                LottieComposition lottieComposition = this.LIZ;
                this.LJII = fLIZIZ + (fFloatValue / (lottieComposition.LJIIJ - lottieComposition.LJIIIZ));
            }
        }
        return this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Keyframe{startValue=");
        sb.append(this.LIZIZ);
        sb.append(", endValue=");
        sb.append(this.LIZJ);
        sb.append(", startFrame=");
        sb.append(this.LJ);
        sb.append(", endFrame=");
        sb.append(this.LJFF);
        sb.append(", interpolator=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2367131Hee(T t2) {
        this.LJI = Float.MIN_VALUE;
        this.LJII = Float.MIN_VALUE;
        this.LIZIZ = t2;
        this.LIZJ = t2;
        this.LJ = Float.MIN_VALUE;
        this.LJFF = Float.valueOf(Float.MAX_VALUE);
    }

    public C2367131Hee(LottieComposition lottieComposition, T t2, T t3, Interpolator interpolator, float f, Float f2) {
        this.LJI = Float.MIN_VALUE;
        this.LJII = Float.MIN_VALUE;
        this.LIZ = lottieComposition;
        this.LIZIZ = t2;
        this.LIZJ = t3;
        this.LIZLLL = interpolator;
        this.LJ = f;
        this.LJFF = f2;
    }
}
