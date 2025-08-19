package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dbj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061000dbj {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final int LJIIL;
    public final String LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1061000dbj)) {
            return false;
        }
        C1061000dbj c1061000dbj = (C1061000dbj) obj;
        return Intrinsics.areEqual(this.LIZ, c1061000dbj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1061000dbj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1061000dbj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1061000dbj.LIZLLL) && this.LJ == c1061000dbj.LJ && this.LJFF == c1061000dbj.LJFF && this.LJI == c1061000dbj.LJI && this.LJII == c1061000dbj.LJII && this.LJIIIIZZ == c1061000dbj.LJIIIIZZ && this.LJIIIZ == c1061000dbj.LJIIIZ && this.LJIIJ == c1061000dbj.LJIIJ && this.LJIIJJI == c1061000dbj.LJIIJJI && this.LJIIL == c1061000dbj.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c1061000dbj.LJIILIIL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (((((((((((((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJ) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + this.LJIIL) * 31;
        String str3 = this.LJIILIIL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "CommentEditImageReplaceEvent(originImagePath=" + this.LIZ + ", newImagePath=" + this.LIZIZ + ", originLiveVideoPath=" + this.LIZJ + ", newLiveVideoPath=" + this.LIZLLL + ", newWidth=" + this.LJ + ", newHeight=" + this.LJFF + ", hasEnterEditPage=" + this.LJI + ", hasEdited=" + this.LJII + ", hasCrop=" + this.LJIIIIZZ + ", hasErased=" + this.LJIIIZ + ", hasBrush=" + this.LJIIJ + ", forceEdit=" + this.LJIIJJI + ", position=" + this.LJIIL + ", enterSceneId=" + this.LJIILIIL + ')';
    }

    public C1061000dbj(String originImagePath, String newImagePath, String str, String str2, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str3) {
        Intrinsics.checkNotNullParameter(originImagePath, "originImagePath");
        Intrinsics.checkNotNullParameter(newImagePath, "newImagePath");
        this.LIZ = originImagePath;
        this.LIZIZ = newImagePath;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = z4;
        this.LJIIJ = z5;
        this.LJIIJJI = z6;
        this.LJIIL = 0;
        this.LJIILIIL = str3;
    }
}
