package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vli, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759110vli {
    public final float LIZ;
    public float LIZIZ;
    public float LIZJ;
    public final float LIZLLL;
    public final float LJ;

    public C1759110vli() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1759110vli) {
            return CheckNpe.checkEqual(((C1759110vli) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Corners:%s,%s,%s,%s,%s", LIZ());
    }

    public C1759110vli(int i) {
        this.LIZ = 0.0f;
        this.LIZIZ = Float.NaN;
        this.LIZJ = Float.NaN;
        this.LIZLLL = Float.NaN;
        this.LJ = Float.NaN;
    }

    public final float LIZIZ(float f) {
        Float fValueOf = Float.valueOf(f);
        if (fValueOf.floatValue() >= 0.0f) {
            return fValueOf.floatValue();
        }
        return this.LIZ;
    }
}
