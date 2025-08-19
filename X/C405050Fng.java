package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405050Fng {
    public final double LIZ;
    public final double LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C405050Fng) {
            return CheckNpe.checkEqual(((C405050Fng) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TouchEvent:%s,%s,%s,%s", LIZ());
    }

    public C405050Fng(int i, int i2, int i3, int i4) {
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
        double d = 2;
        this.LIZ = ((i / i3) - 0.5d) * d;
        this.LIZIZ = ((1 - (i2 / i4)) - 0.5d) * d;
    }
}
