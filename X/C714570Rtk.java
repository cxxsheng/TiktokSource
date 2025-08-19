package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rtk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714570Rtk {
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

    public C714570Rtk() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C714570Rtk)) {
            return false;
        }
        C714570Rtk c714570Rtk = (C714570Rtk) obj;
        return Intrinsics.areEqual(this.LIZ, c714570Rtk.LIZ) && this.LIZIZ == c714570Rtk.LIZIZ && this.LIZJ == c714570Rtk.LIZJ && this.LIZLLL == c714570Rtk.LIZLLL && this.LJ == c714570Rtk.LJ && this.LJFF == c714570Rtk.LJFF && Intrinsics.areEqual(this.LJI, c714570Rtk.LJI) && this.LJII == c714570Rtk.LJII && this.LJIIIIZZ == c714570Rtk.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c714570Rtk.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c714570Rtk.LJIIJ) && this.LJIIJJI == c714570Rtk.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c714570Rtk.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c714570Rtk.LJIILIIL);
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

    public C714570Rtk(int i) {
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
