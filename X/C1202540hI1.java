package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0hI1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202540hI1 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final HashMap<String, Object> LIZLLL;
    public final String LJ;
    public final C1202580hI5 LJFF;
    public final Integer LJI;
    public final C1200360hEV LJII;
    public final C1202550hI2 LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final String LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1202540hI1)) {
            return false;
        }
        C1202540hI1 c1202540hI1 = (C1202540hI1) obj;
        return Intrinsics.areEqual(this.LIZ, c1202540hI1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1202540hI1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1202540hI1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1202540hI1.LIZLLL) && Intrinsics.areEqual(this.LJ, c1202540hI1.LJ) && Intrinsics.areEqual(this.LJFF, c1202540hI1.LJFF) && Intrinsics.areEqual(this.LJI, c1202540hI1.LJI) && Intrinsics.areEqual(this.LJII, c1202540hI1.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1202540hI1.LJIIIIZZ) && this.LJIIIZ == c1202540hI1.LJIIIZ && this.LJIIJ == c1202540hI1.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1202540hI1.LJIIJJI);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        HashMap<String, Object> map = this.LIZLLL;
        int iHashCode2 = (((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.LJ.hashCode()) * 31;
        C1202580hI5 c1202580hI5 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (c1202580hI5 == null ? 0 : c1202580hI5.hashCode())) * 31;
        Integer num = this.LJI;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        C1200360hEV c1200360hEV = this.LJII;
        int iHashCode5 = (iHashCode4 + (c1200360hEV == null ? 0 : c1200360hEV.hashCode())) * 31;
        C1202550hI2 c1202550hI2 = this.LJIIIIZZ;
        int iHashCode6 = (((((iHashCode5 + (c1202550hI2 == null ? 0 : c1202550hI2.hashCode())) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31;
        String str = this.LJIIJJI;
        return iHashCode6 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "EnterParams(searchKeyword=" + this.LIZ + ", searchDedupKey=" + this.LIZIZ + ", clientServerExtra=" + this.LIZJ + ", requestParamsExtra=" + this.LIZLLL + ", inputKeyword=" + this.LJ + ", historyExtra=" + this.LJFF + ", preRequestToken=" + this.LJI + ", queryImageInfo=" + this.LJII + ", queryVideoInfo=" + this.LJIIIIZZ + ", sevenSplitFromVideo=" + this.LJIIIZ + ", sevenSplitBackgroundGray=" + this.LJIIJ + ", externalContentId=" + this.LJIIJJI + ')';
    }

    public final boolean LIZ() {
        if (!StringsKt__StringsKt.isBlank(this.LIZ)) {
            return false;
        }
        String str = this.LJIIJJI;
        if (str != null && str.length() != 0) {
            return false;
        }
        return true;
    }

    public C1202540hI1(String searchKeyword, String searchDedupKey, String clientServerExtra, HashMap<String, Object> map, String inputKeyword, C1202580hI5 c1202580hI5, Integer num, C1200360hEV c1200360hEV, C1202550hI2 c1202550hI2, boolean z, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        Intrinsics.checkNotNullParameter(searchDedupKey, "searchDedupKey");
        Intrinsics.checkNotNullParameter(clientServerExtra, "clientServerExtra");
        Intrinsics.checkNotNullParameter(inputKeyword, "inputKeyword");
        this.LIZ = searchKeyword;
        this.LIZIZ = searchDedupKey;
        this.LIZJ = clientServerExtra;
        this.LIZLLL = map;
        this.LJ = inputKeyword;
        this.LJFF = c1202580hI5;
        this.LJI = num;
        this.LJII = c1200360hEV;
        this.LJIIIIZZ = c1202550hI2;
        this.LJIIIZ = z;
        this.LJIIJ = z2;
        this.LJIIJJI = str;
    }
}
