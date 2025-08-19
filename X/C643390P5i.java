package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P5i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C643390P5i {
    public final String LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final float LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C643390P5i)) {
            return false;
        }
        C643390P5i c643390P5i = (C643390P5i) obj;
        return Intrinsics.areEqual(this.LIZ, c643390P5i.LIZ) && this.LIZIZ == c643390P5i.LIZIZ && this.LIZJ == c643390P5i.LIZJ && this.LIZLLL == c643390P5i.LIZLLL && this.LJ == c643390P5i.LJ && this.LJFF == c643390P5i.LJFF && this.LJI == c643390P5i.LJI && Float.compare(this.LJII, c643390P5i.LJII) == 0 && this.LJIIIIZZ == c643390P5i.LJIIIIZZ && this.LJIIIZ == c643390P5i.LJIIIZ && this.LJIIJ == c643390P5i.LJIIJ && this.LJIIJJI == c643390P5i.LJIIJJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        return (((((((((((((((((((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + Float.floatToIntBits(this.LJII)) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31) + this.LJIIJJI;
    }

    public final String toString() {
        return "AdVideoFormatInfo(fileFormat=" + this.LIZ + ", bitrate=" + this.LIZIZ + ", videoCodecName=" + this.LIZJ + ", videoProfile=" + this.LIZLLL + ", width=" + this.LJ + ", height=" + this.LJFF + ", rotation=" + this.LJI + ", containerFps=" + this.LJII + ", audioCodecName=" + this.LJIIIIZZ + ", audioProfile=" + this.LJIIIZ + ", channels=" + this.LJIIJ + ", sampleRate=" + this.LJIIJJI + ')';
    }

    public C643390P5i() {
        this(null, 0L, 0, 0, 0, 0, 0, 0.0f, 0, 0, 0, 0);
    }

    public C643390P5i(String str, long j, int i, int i2, int i3, int i4, int i5, float f, int i6, int i7, int i8, int i9) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = i5;
        this.LJII = f;
        this.LJIIIIZZ = i6;
        this.LJIIIZ = i7;
        this.LJIIJ = i8;
        this.LJIIJJI = i9;
    }
}
