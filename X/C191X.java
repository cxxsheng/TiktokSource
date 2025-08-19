package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.191X, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C191X {
    public static final C191X LJIILIIL = new C191X(0);
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;

    public C191X() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C191X)) {
            return false;
        }
        C191X c191x = (C191X) obj;
        return this.LIZ == c191x.LIZ && this.LIZIZ == c191x.LIZIZ && this.LIZJ == c191x.LIZJ && this.LIZLLL == c191x.LIZLLL && this.LJ == c191x.LJ && this.LJFF == c191x.LJFF && this.LJI == c191x.LJI && this.LJII == c191x.LJII && this.LJIIIIZZ == c191x.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c191x.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c191x.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c191x.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c191x.LJIIL);
    }

    public final int hashCode() {
        int i = ((((((((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31;
        String str = this.LJIIIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIJJI;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return "minimumShowSeconds = " + this.LIZ + ", scrollBackMinimumShowSeconds = " + this.LIZIZ + ", existAdvanceComponents = " + this.LIZJ + ", mannorMinShowSeconds = " + this.LIZLLL + ", mannorScrollBackMinShowSeconds  = " + this.LJ + ", lokiMinShowSeconds = " + this.LJFF + ", mixCardMinShowSeconds = " + this.LJI + ", btnMinShowSeconds = " + this.LJII + ", componentSize = " + this.LJIIIIZZ + ", minSecondComponentType = " + this.LJIIIZ + ", minMannorComponentType = " + this.LJIIJ + ", minLokiComponentType = " + this.LJIIJJI + ", refer = " + this.LJIIL;
    }

    public /* synthetic */ C191X(int i) {
        this(-1, -1, false, -1, -1, -1, -1, -1, 0, null, null, null, null);
    }

    public C191X(int i, int i2, boolean z, int i3, int i4, int i5, int i6, int i7, int i8, String str, String str2, String str3, String str4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = i6;
        this.LJII = i7;
        this.LJIIIIZZ = i8;
        this.LJIIIZ = str;
        this.LJIIJ = str2;
        this.LJIIJJI = str3;
        this.LJIIL = str4;
    }
}
