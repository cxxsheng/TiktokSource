package X;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2367121Hed<T> {
    public final LottieComposition LIZ;
    public final T LIZIZ;
    public T LIZJ;
    public final Interpolator LIZLLL;
    public final float LJ;
    public Float LJFF;
    public float LJI;
    public float LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public PointF LJIIL;
    public PointF LJIILIIL;

    public final float LIZJ() {
        LottieComposition lottieComposition = this.LIZ;
        if (lottieComposition == null) {
            return 0.0f;
        }
        if (this.LJIIJ == Float.MIN_VALUE) {
            this.LJIIJ = (this.LJ - lottieComposition.getStartFrame()) / this.LIZ.getDurationFrames();
        }
        return this.LJIIJ;
    }

    public final float LIZIZ() {
        if (this.LIZ == null) {
            return 1.0f;
        }
        if (this.LJIIJJI == Float.MIN_VALUE) {
            if (this.LJFF == null) {
                this.LJIIJJI = 1.0f;
            } else {
                this.LJIIJJI = LIZJ() + ((this.LJFF.floatValue() - this.LJ) / this.LIZ.getDurationFrames());
            }
        }
        return this.LJIIJJI;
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

    public final boolean LIZ(float f) {
        if (f >= LIZJ() && f < LIZIZ()) {
            return true;
        }
        return false;
    }

    public C2367121Hed(T t2) {
        this.LJI = -3987645.8f;
        this.LJII = -3987645.8f;
        this.LJIIIIZZ = 784923401;
        this.LJIIIZ = 784923401;
        this.LJIIJ = Float.MIN_VALUE;
        this.LJIIJJI = Float.MIN_VALUE;
        this.LIZIZ = t2;
        this.LIZJ = t2;
        this.LJ = Float.MIN_VALUE;
        this.LJFF = Float.valueOf(Float.MAX_VALUE);
    }

    public C2367121Hed(LottieComposition lottieComposition, T t2, T t3, Interpolator interpolator, float f, Float f2) {
        this.LJI = -3987645.8f;
        this.LJII = -3987645.8f;
        this.LJIIIIZZ = 784923401;
        this.LJIIIZ = 784923401;
        this.LJIIJ = Float.MIN_VALUE;
        this.LJIIJJI = Float.MIN_VALUE;
        this.LIZ = lottieComposition;
        this.LIZIZ = t2;
        this.LIZJ = t3;
        this.LIZLLL = interpolator;
        this.LJ = f;
        this.LJFF = f2;
    }
}
