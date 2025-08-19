package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1I2I, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I2I {
    public final double LIZ;
    public final double LIZIZ;
    public final double LIZJ;
    public final double LIZLLL;
    public final double LJ;
    public final double LJFF;
    public final double LJI;

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ), Double.valueOf(this.LIZLLL), Double.valueOf(this.LJ), Double.valueOf(this.LJFF), Double.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1I2I) {
            return CheckNpe.checkEqual(((C1I2I) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TransferParameters:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1I2I(double d, double d2, double d3, double d4, double d5) {
        this(d, d2, d3, d4, d5, 0.0d, 0.0d);
    }

    public C1I2I(double d, double d2, double d3, double d4, double d5, double d6, double d7) {
        this.LIZ = d;
        this.LIZIZ = d2;
        this.LIZJ = d3;
        this.LIZLLL = d4;
        this.LJ = d5;
        this.LJFF = d6;
        this.LJI = d7;
        if (!Double.isNaN(d2) && !Double.isNaN(d3) && !Double.isNaN(d4) && !Double.isNaN(d5) && !Double.isNaN(d6) && !Double.isNaN(d7) && !Double.isNaN(d)) {
            if (d5 >= 0.0d && d5 <= 1.0d) {
                if (d5 == 0.0d && (d2 == 0.0d || d == 0.0d)) {
                    throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
                }
                if (d5 >= 1.0d && d4 == 0.0d) {
                    throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
                }
                if ((d2 == 0.0d || d == 0.0d) && d4 == 0.0d) {
                    throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
                }
                if (d4 >= 0.0d) {
                    if (d2 >= 0.0d && d >= 0.0d) {
                        return;
                    } else {
                        throw new IllegalArgumentException("The transfer function must be positive or increasing");
                    }
                }
                throw new IllegalArgumentException("The transfer function must be increasing");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Parameter d must be in the range [0..1], was ");
            sb.append(d5);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        throw new IllegalArgumentException("Parameters cannot be NaN");
    }
}
