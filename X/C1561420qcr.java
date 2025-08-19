package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0qcr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561420qcr {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1561420qcr) {
            return CheckNpe.checkEqual(((C1561420qcr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdPreloadConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1561420qcr(int i, int i2, boolean z, boolean z2, int i3) {
        long j;
        if ((i3 & 8) != 0) {
            j = -1;
        } else {
            j = 0;
        }
        z2 = (i3 & 32) != 0 ? true : z2;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = j;
        this.LJ = false;
        this.LJFF = z2;
    }
}
