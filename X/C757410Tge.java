package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tge, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757410Tge {
    public String LIZ;
    public String LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;

    public C757410Tge() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C757410Tge)) {
            return false;
        }
        C757410Tge c757410Tge = (C757410Tge) obj;
        return Intrinsics.areEqual(this.LIZ, c757410Tge.LIZ) && Intrinsics.areEqual(this.LIZIZ, c757410Tge.LIZIZ) && Float.compare(this.LIZJ, c757410Tge.LIZJ) == 0 && Float.compare(this.LIZLLL, c757410Tge.LIZLLL) == 0 && this.LJ == c757410Tge.LJ && this.LJFF == c757410Tge.LJFF && this.LJI == c757410Tge.LJI && this.LJII == c757410Tge.LJII && this.LJIIIIZZ == c757410Tge.LJIIIIZZ && this.LJIIIZ == c757410Tge.LJIIIZ && this.LJIIJ == c757410Tge.LJIIJ && this.LJIIJJI == c757410Tge.LJIIJJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((((((((((((((((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31) + this.LJIIJJI;
    }

    public final String toString() {
        return "VideoMetaInfo(mimeType=" + this.LIZ + ", createTime=" + this.LIZIZ + ", lng=" + this.LIZJ + ", lat=" + this.LIZLLL + ", width=" + this.LJ + ", height=" + this.LJFF + ", duration=" + this.LJI + ", fps=" + this.LJII + ", bitrate=" + this.LJIIIIZZ + ", rotateDegree=" + this.LJIIIZ + ", maxDuration=" + this.LJIIJ + ", codec=" + this.LJIIJJI + ')';
    }

    public C757410Tge(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = 0.0f;
        this.LIZLLL = 0.0f;
        this.LJ = 0;
        this.LJFF = 0;
        this.LJI = 0;
        this.LJII = 0;
        this.LJIIIIZZ = 0;
        this.LJIIIZ = 0;
        this.LJIIJ = 0;
        this.LJIIJJI = 0;
    }
}
