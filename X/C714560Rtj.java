package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rtj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714560Rtj {
    public final String LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public final int LJFF;
    public String LJI;
    public int LJII;
    public final boolean LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final int LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;

    public C714560Rtj() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C714560Rtj)) {
            return false;
        }
        C714560Rtj c714560Rtj = (C714560Rtj) obj;
        return Intrinsics.areEqual(this.LIZ, c714560Rtj.LIZ) && this.LIZIZ == c714560Rtj.LIZIZ && this.LIZJ == c714560Rtj.LIZJ && this.LIZLLL == c714560Rtj.LIZLLL && this.LJ == c714560Rtj.LJ && this.LJFF == c714560Rtj.LJFF && Intrinsics.areEqual(this.LJI, c714560Rtj.LJI) && this.LJII == c714560Rtj.LJII && this.LJIIIIZZ == c714560Rtj.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c714560Rtj.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c714560Rtj.LJIIJ) && this.LJIIJJI == c714560Rtj.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c714560Rtj.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c714560Rtj.LJIILIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((((((((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI.hashCode()) * 31) + this.LJII) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        String str2 = this.LJIIIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIJ;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJIIJJI) * 31) + this.LJIIL.hashCode()) * 31;
        String str4 = this.LJIILIIL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return "NLEEffectPointModel(uuid=" + this.LIZ + ", startPoint=" + this.LIZIZ + ", endPoint=" + this.LIZJ + ", uiStartPoint=" + this.LIZLLL + ", uiEndPoint=" + this.LJ + ", selectedColor=" + this.LJFF + ", key=" + this.LJI + ", type=" + this.LJII + ", isFromEnd=" + this.LJIIIIZZ + ", resDir=" + this.LJIIIZ + ", name=" + this.LJIIJ + ", duration=" + this.LJIIJJI + ", category=" + this.LJIIL + ", extra=" + this.LJIILIIL + ')';
    }

    public C714560Rtj(int i) {
        this.LIZ = null;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = 0;
        this.LJFF = 0;
        this.LJI = "0";
        this.LJII = 0;
        this.LJIIIIZZ = false;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = 0;
        this.LJIIL = "filter";
        this.LJIILIIL = null;
    }
}
