package X;

import java.util.Objects;

/* renamed from: X.1GIk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334191GIk {
    public final long LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final long LJFF;
    public final int LJI;

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Long.valueOf(this.LJFF), Integer.valueOf(this.LJI));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2334191GIk)) {
            return false;
        }
        C2334191GIk c2334191GIk = (C2334191GIk) obj;
        if (this.LIZ == c2334191GIk.LIZ && this.LIZIZ == c2334191GIk.LIZIZ && this.LIZJ == c2334191GIk.LIZJ && this.LIZLLL == c2334191GIk.LIZLLL && this.LJ == c2334191GIk.LJ && this.LJFF == c2334191GIk.LJFF && this.LJI == c2334191GIk.LJI) {
            return true;
        }
        return false;
    }

    public C2334191GIk(int i, int i2, long j, long j2, long j3, int i3, int i4) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = j3;
        this.LJI = i4;
    }
}
