package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1Cbb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237841Cbb {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final float LJFF;
    public final boolean LJI;
    public final int LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final int LJIIJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Float.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2237841Cbb) {
            return CheckNpe.checkEqual(((C2237841Cbb) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DetailAnchorUIState:%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public static C2237841Cbb LIZ(C2237841Cbb c2237841Cbb, boolean z, boolean z2, boolean z3, int i) {
        boolean z4;
        int i2;
        int i3;
        float f;
        boolean z5 = z3;
        boolean z6 = z2;
        boolean z7 = z;
        if ((i & 1) != 0) {
            z7 = c2237841Cbb.LIZ;
        }
        if ((i & 2) != 0) {
            z6 = c2237841Cbb.LIZIZ;
        }
        if ((i & 4) != 0) {
            z4 = c2237841Cbb.LIZJ;
        } else {
            z4 = false;
        }
        if ((i & 8) != 0) {
            i2 = c2237841Cbb.LIZLLL;
        } else {
            i2 = 0;
        }
        if ((i & 16) != 0) {
            i3 = c2237841Cbb.LJ;
        } else {
            i3 = 0;
        }
        if ((i & 32) != 0) {
            f = c2237841Cbb.LJFF;
        } else {
            f = 0.0f;
        }
        if ((i & 64) != 0) {
            z5 = c2237841Cbb.LJI;
        }
        c2237841Cbb.getClass();
        return new C2237841Cbb(z7, z6, z4, i2, i3, f, z5);
    }

    public C2237841Cbb(boolean z, boolean z2, boolean z3, int i, int i2, float f, boolean z4) {
        boolean z5;
        boolean z6;
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = f;
        this.LJI = z4;
        int i3 = i2 - i;
        this.LJII = i3;
        if (f == 1.0f) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.LJIIIIZZ = z5;
        if (z2 && z5 && !z3) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.LJIIIZ = z6;
        this.LJIIJ = f != 1.0f ? MathKt__MathJVMKt.roundToInt(i2 * f) : i3;
    }
}
