package X;

import android.animation.TimeInterpolator;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt__RangesKt;

/* renamed from: X.0rsG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609410rsG {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final ClosedFloatingPointRange<Float> LJ;

    public final float LIZ(float f, TimeInterpolator timeInterpolator) {
        float f2 = this.LIZJ;
        float f3 = (f - f2) / (this.LIZLLL - f2);
        if (timeInterpolator != null) {
            timeInterpolator.getInterpolation(f3);
        }
        float f4 = this.LIZ;
        return f4 + ((this.LIZIZ - f4) * f3);
    }

    public C1609410rsG(float f, float f2, float f3, float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = RangesKt__RangesKt.rangeTo(f3, f4);
    }
}
