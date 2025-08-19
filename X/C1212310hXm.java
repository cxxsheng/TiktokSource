package X;

import com.ss.android.ugc.aweme.discover.commodity.api.KiwiStruct;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hXm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1212310hXm {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ = true;
    public final KiwiStruct LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final LogPbBean LJIIIZ;
    public final Boolean LJIIJ;
    public final Boolean LJIIJJI;
    public final Boolean LJIIL;
    public final Boolean LJIILIIL;
    public final boolean LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1212310hXm)) {
            return false;
        }
        C1212310hXm c1212310hXm = (C1212310hXm) obj;
        return Intrinsics.areEqual(this.LIZ, c1212310hXm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1212310hXm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1212310hXm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1212310hXm.LIZLLL) && this.LJ == c1212310hXm.LJ && Intrinsics.areEqual(this.LJFF, c1212310hXm.LJFF) && Intrinsics.areEqual(this.LJI, c1212310hXm.LJI) && Intrinsics.areEqual(this.LJII, c1212310hXm.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1212310hXm.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1212310hXm.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1212310hXm.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1212310hXm.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1212310hXm.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1212310hXm.LJIILIIL) && this.LJIILJJIL == c1212310hXm.LJIILJJIL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        KiwiStruct kiwiStruct = this.LJFF;
        int iHashCode5 = (iHashCode4 + (kiwiStruct == null ? 0 : kiwiStruct.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        LogPbBean logPbBean = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (logPbBean == null ? 0 : logPbBean.hashCode())) * 31;
        Boolean bool = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJIIJJI;
        int iHashCode11 = (iHashCode10 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJIIL;
        int iHashCode12 = (iHashCode11 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LJIILIIL;
        return ((iHashCode12 + (bool4 != null ? bool4.hashCode() : 0)) * 31) + (this.LJIILJJIL ? 1231 : 1237);
    }

    public final String toString() {
        return "KiwiState(searchId=" + this.LIZ + ", keyword=" + this.LIZIZ + ", imprId=" + this.LIZJ + ", searchResultId=" + this.LIZLLL + ", isKiwiMode=" + this.LJ + ", kiwiData=" + this.LJFF + ", enterFrom=" + this.LJI + ", tokenType=" + this.LJII + ", labelName=" + this.LJIIIIZZ + ", logPb=" + this.LJIIIZ + ", isAutoPlay=" + this.LJIIJ + ", needPlayFinish=" + this.LJIIJJI + ", isWrapHeight=" + this.LJIIL + ", isNativeReportShow=" + this.LJIILIIL + ", isAladdin=" + this.LJIILJJIL + ')';
    }

    public C1212310hXm(String str, String str2, String str3, String str4, KiwiStruct kiwiStruct, String str5, String str6, String str7, LogPbBean logPbBean, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJFF = kiwiStruct;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = logPbBean;
        this.LJIIJ = bool;
        this.LJIIJJI = bool2;
        this.LJIIL = bool3;
        this.LJIILIIL = bool4;
        this.LJIILJJIL = z;
    }
}
