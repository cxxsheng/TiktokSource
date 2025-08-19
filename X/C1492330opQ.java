package X;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0opQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1492330opQ {
    public final List<String> LIZ;
    public final List<String> LIZIZ;
    public final Map<String, Map<String, String>> LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final int LJI;
    public final boolean LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final Boolean LJIIJ;
    public final Boolean LJIIJJI;
    public final String LJIIL;
    public final int LJIILIIL;

    public C1492330opQ() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1492330opQ)) {
            return false;
        }
        C1492330opQ c1492330opQ = (C1492330opQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1492330opQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1492330opQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1492330opQ.LIZJ) && this.LIZLLL == c1492330opQ.LIZLLL && this.LJ == c1492330opQ.LJ && this.LJFF == c1492330opQ.LJFF && this.LJI == c1492330opQ.LJI && this.LJII == c1492330opQ.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1492330opQ.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1492330opQ.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1492330opQ.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1492330opQ.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1492330opQ.LJIIL) && this.LJIILIIL == c1492330opQ.LJIILIIL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, Map<String, String>> map = this.LIZJ;
        int iHashCode3 = (((((((((((iHashCode2 + (map == null ? 0 : map.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        String str = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIIZ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LJIIJ;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJIIJJI;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str3 = this.LJIIL;
        return ((iHashCode7 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJIILIIL;
    }

    public final String toString() {
        return "GalleryPreviewParams(sourceImageList=" + this.LIZ + ", titleList=" + this.LIZIZ + ", headerMap=" + this.LIZJ + ", enableDownload=" + this.LIZLLL + ", enableInfiniteLoop=" + this.LJ + ", enableDragDismiss=" + this.LJFF + ", position=" + this.LJI + ", showCloseButton=" + this.LJII + ", trackerData=" + this.LJIIIIZZ + ", uniqueId=" + this.LJIIIZ + ", useHighQuality=" + this.LJIIJ + ", enableShield=" + this.LJIIJJI + ", lynxUrl=" + this.LJIIL + ", lynxHeight=" + this.LJIILIIL + ')';
    }

    public C1492330opQ(List sourceImageList, List list, boolean z, boolean z2, boolean z3, int i, boolean z4, String str, String str2, Boolean bool, Boolean bool2, String str3, int i2) {
        Intrinsics.checkNotNullParameter(sourceImageList, "sourceImageList");
        this.LIZ = sourceImageList;
        this.LIZIZ = list;
        this.LIZJ = null;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = i;
        this.LJII = z4;
        this.LJIIIIZZ = str;
        this.LJIIIZ = str2;
        this.LJIIJ = bool;
        this.LJIIJJI = bool2;
        this.LJIIL = str3;
        this.LJIILIIL = i2;
    }
}
