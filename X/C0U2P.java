package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0U2P, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U2P {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0U2P) {
            return CheckNpe.checkEqual(((C0U2P) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoverEditOperateState:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public static C0U2P LIZ(C0U2P c0u2p, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i) {
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10 = z;
        boolean z11 = z5;
        boolean z12 = z3;
        boolean z13 = z2;
        boolean z14 = z4;
        boolean z15 = false;
        if ((i & 1) != 0) {
            z6 = c0u2p.LIZ;
        } else {
            z6 = false;
        }
        if ((i & 2) != 0) {
            z10 = c0u2p.LIZIZ;
        }
        if ((i & 4) != 0) {
            z7 = c0u2p.LIZJ;
        } else {
            z7 = false;
        }
        if ((i & 8) != 0) {
            z13 = c0u2p.LIZLLL;
        }
        if ((i & 16) != 0) {
            z8 = c0u2p.LJ;
        } else {
            z8 = false;
        }
        if ((i & 32) != 0) {
            z12 = c0u2p.LJFF;
        }
        if ((i & 64) != 0) {
            z14 = c0u2p.LJI;
        }
        if ((i & 128) != 0) {
            z9 = c0u2p.LJII;
        } else {
            z9 = false;
        }
        if ((i & 256) != 0) {
            z15 = c0u2p.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            z11 = c0u2p.LJIIIZ;
        }
        c0u2p.getClass();
        return new C0U2P(z6, z10, z7, z13, z8, z12, z14, z9, z15, z11);
    }

    public C0U2P(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = z7;
        this.LJII = z8;
        this.LJIIIIZZ = z9;
        this.LJIIIZ = z10;
    }
}
