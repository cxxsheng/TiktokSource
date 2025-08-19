package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gX6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1173450gX6 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final boolean LJI;
    public final Integer LJII;
    public final Integer LJIIIIZZ;
    public final Integer LJIIIZ;
    public final Integer LJIIJ;
    public final Integer LJIIJJI;

    public C1173450gX6() {
        this(false, null, null, null, null, null, false, null, null, null, null, 4095);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1173450gX6)) {
            return false;
        }
        C1173450gX6 c1173450gX6 = (C1173450gX6) obj;
        return this.LIZ == c1173450gX6.LIZ && Intrinsics.areEqual(this.LIZIZ, c1173450gX6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1173450gX6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1173450gX6.LIZLLL) && Intrinsics.areEqual(this.LJ, c1173450gX6.LJ) && Intrinsics.areEqual(this.LJFF, c1173450gX6.LJFF) && this.LJI == c1173450gX6.LJI && Intrinsics.areEqual(this.LJII, c1173450gX6.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1173450gX6.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1173450gX6.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1173450gX6.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1173450gX6.LJIIJJI);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJFF;
        int iHashCode5 = (((iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        Integer num4 = this.LJII;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.LJIIJJI;
        return iHashCode9 + (num8 != null ? num8.hashCode() : 0);
    }

    public final String toString() {
        return "ConfigData(useImageTxt=" + this.LIZ + ", titleString=" + this.LIZIZ + ", iconUrl=" + this.LIZJ + ", title=" + this.LIZLLL + ", staticIconId=" + this.LJ + ", lottieFileId=" + this.LJFF + ", needTint=" + this.LJI + ", imageSize=" + this.LJII + ", lottieSize=" + this.LJIIIIZZ + ", lottieRepeatCount=" + this.LJIIIZ + ", imgTxtSpace=" + this.LJIIJ + ", imgTxtSize=" + this.LJIIJJI + ')';
    }

    public C1173450gX6(boolean z, String str, String str2, Integer num, Integer num2, Integer num3, boolean z2, Integer num4, Integer num5, Integer num6, Integer num7, int i) {
        z = (i & 1) != 0 ? false : z;
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        num = (i & 8) != 0 ? null : num;
        num2 = (i & 16) != 0 ? null : num2;
        num3 = (i & 32) != 0 ? null : num3;
        z2 = (i & 64) != 0 ? false : z2;
        num4 = (i & 128) != 0 ? null : num4;
        num5 = (i & 256) != 0 ? null : num5;
        num6 = (i & 1024) != 0 ? null : num6;
        num7 = (i & 2048) != 0 ? null : num7;
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = num;
        this.LJ = num2;
        this.LJFF = num3;
        this.LJI = z2;
        this.LJII = num4;
        this.LJIIIIZZ = num5;
        this.LJIIIZ = null;
        this.LJIIJ = num6;
        this.LJIIJJI = num7;
    }
}
