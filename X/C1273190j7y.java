package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0j7y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273190j7y {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final double LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final long LJIIL;

    public C1273190j7y() {
        this(false, false, false, false, 0.0d, false, false, false, false, false, 0L, 8191);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Double.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ), Boolean.valueOf(this.LJIIJ), Boolean.valueOf(this.LJIIJJI), Long.valueOf(this.LJIIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1273190j7y) {
            return CheckNpe.checkEqual(((C1273190j7y) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScalpelPerfConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1273190j7y(boolean z, boolean z2, boolean z3, boolean z4, double d, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, long j, int i) {
        boolean z10 = z5;
        boolean z11 = z6;
        boolean z12 = z7;
        boolean z13 = z8;
        long jCurrentTimeMillis = j;
        z = (i & 1) != 0 ? true : z;
        z2 = (i & 2) != 0 ? true : z2;
        z3 = (i & 4) != 0 ? true : z3;
        z4 = (i & 8) != 0 ? true : z4;
        d = (i & 16) != 0 ? 0.6d : d;
        z10 = (i & 32) != 0 ? true : z10;
        z11 = (i & 64) != 0 ? true : z11;
        z12 = (i & 512) != 0 ? true : z12;
        z13 = (i & 1024) != 0 ? false : z13;
        boolean z14 = (i & 2048) == 0 ? z9 : true;
        jCurrentTimeMillis = (i & 4096) != 0 ? System.currentTimeMillis() - 1800000 : jCurrentTimeMillis;
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = d;
        this.LJFF = z10;
        this.LJI = z11;
        this.LJII = false;
        this.LJIIIIZZ = false;
        this.LJIIIZ = z12;
        this.LJIIJ = z13;
        this.LJIIJJI = z14;
        this.LJIIL = jCurrentTimeMillis;
    }
}
