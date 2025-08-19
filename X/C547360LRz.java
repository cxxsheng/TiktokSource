package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LRz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547360LRz extends C0LS2 {
    public final int LIZ;
    public final int LIZIZ;
    public int LIZJ;
    public final int LIZLLL;
    public final double LJ;
    public final int LJFF;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Double.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C547360LRz) {
            return CheckNpe.checkEqual(((C547360LRz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TypeConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C547360LRz(int i, int i2, int i3, int i4, double d, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = d;
        this.LJFF = i5;
    }
}
