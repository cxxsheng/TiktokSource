package X;

import androidx.fragment.app.FragmentManager;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D0B, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D0B {
    public final FragmentManager LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final Integer LJII;
    public final Integer LJIIIIZZ;
    public final boolean LJIIIZ;
    public Integer LJIIJ;
    public final String LJIIJJI;
    public final Boolean LJIIL;
    public final Integer LJIILIIL;
    public final List<String> LJIILJJIL;
    public final int LJIILL;
    public final Integer LJIILLIIL;
    public final String LJIIZILJ;
    public final Map<String, Object> LJIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0D0B)) {
            return false;
        }
        C0D0B c0d0b = (C0D0B) obj;
        return Intrinsics.areEqual(this.LIZ, c0d0b.LIZ) && this.LIZIZ == c0d0b.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0d0b.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0d0b.LIZLLL) && this.LJ == c0d0b.LJ && this.LJFF == c0d0b.LJFF && this.LJI == c0d0b.LJI && Intrinsics.areEqual(this.LJII, c0d0b.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0d0b.LJIIIIZZ) && this.LJIIIZ == c0d0b.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c0d0b.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0d0b.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0d0b.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c0d0b.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c0d0b.LJIILJJIL) && this.LJIILL == c0d0b.LJIILL && Intrinsics.areEqual(this.LJIILLIIL, c0d0b.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c0d0b.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c0d0b.LJIJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        Integer num = this.LJII;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJIIIIZZ;
        int iHashCode5 = (((iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        Integer num3 = this.LJIIJ;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.LJIIJJI;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LJIIL;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num4 = this.LJIILIIL;
        int iHashCode9 = (iHashCode8 + (num4 == null ? 0 : num4.hashCode())) * 31;
        List<String> list = this.LJIILJJIL;
        int iHashCode10 = (((iHashCode9 + (list == null ? 0 : list.hashCode())) * 31) + this.LJIILL) * 31;
        Integer num5 = this.LJIILLIIL;
        int iHashCode11 = (iHashCode10 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str4 = this.LJIIZILJ;
        int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map<String, Object> map = this.LJIJ;
        return iHashCode12 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SkuNativeParam(fragmentManager=" + this.LIZ + ", pageResumeTime=" + this.LIZIZ + ", promotionLogId=" + this.LIZJ + ", pageType=" + this.LIZLLL + ", isFromFeedProductGuessULike=" + this.LJ + ", isGroupBuying=" + this.LJFF + ", addToCart=" + this.LJI + ", actionType=" + this.LJII + ", sceneType=" + this.LJIIIIZZ + ", isCustomBuying=" + this.LJIIIZ + ", heightPercent=" + this.LJIIJ + ", skuFrom=" + this.LJIIJJI + ", scrollToInstallment=" + this.LJIIL + ", termCount=" + this.LJIILIIL + ", defaultSpecIDs=" + this.LJIILJJIL + ", ultimateBuyType=" + this.LJIILL + ", forceYataSku=" + this.LJIILLIIL + ", bizIdentifier=" + this.LJIIZILJ + ", trackExtra=" + this.LJIJ + ')';
    }

    public C0D0B(FragmentManager fragmentManager, long j, String str, String str2, boolean z, boolean z2, boolean z3, Integer num, Integer num2, boolean z4, Integer num3, String str3, Boolean bool, Integer num4, List<String> list, int i, Integer num5, String str4, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.LIZ = fragmentManager;
        this.LIZIZ = j;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = z3;
        this.LJII = num;
        this.LJIIIIZZ = num2;
        this.LJIIIZ = z4;
        this.LJIIJ = num3;
        this.LJIIJJI = str3;
        this.LJIIL = bool;
        this.LJIILIIL = num4;
        this.LJIILJJIL = list;
        this.LJIILL = i;
        this.LJIILLIIL = num5;
        this.LJIIZILJ = str4;
        this.LJIJ = map;
    }

    public /* synthetic */ C0D0B(FragmentManager fragmentManager, long j, String str, String str2, boolean z, boolean z2, boolean z3, Integer num, Integer num2, boolean z4, Integer num3, String str3, Boolean bool, Integer num4, List list, int i, Integer num5, String str4, Map map, int i2) {
        this(fragmentManager, j, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? false : z2, (i2 & 64) != 0 ? false : z3, (i2 & 128) != 0 ? null : num, (i2 & 256) != 0 ? null : num2, (i2 & 512) != 0 ? false : z4, (i2 & 1024) != 0 ? 0 : num3, (i2 & 2048) != 0 ? null : str3, (i2 & 4096) != 0 ? Boolean.FALSE : bool, (i2 & 8192) != 0 ? 0 : num4, (i2 & 16384) != 0 ? null : list, (32768 & i2) != 0 ? 0 : i, (65536 & i2) != 0 ? 0 : num5, (131072 & i2) != 0 ? null : str4, (i2 & 262144) == 0 ? map : null);
    }
}
