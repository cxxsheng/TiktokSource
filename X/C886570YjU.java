package X;

import com.ss.android.ugc.aweme.discover.model.suggest.AwemeVideoType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YjU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886570YjU {
    public static final /* synthetic */ int LJIJJ = 0;
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final Integer LJIIL;
    public final String LJIILIIL;
    public final Integer LJIILJJIL;
    public final AwemeVideoType LJIILL;
    public final boolean LJIILLIIL;
    public final String LJIIZILJ;
    public final boolean LJIJ;
    public final boolean LJIJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C886570YjU)) {
            return false;
        }
        C886570YjU c886570YjU = (C886570YjU) obj;
        return this.LIZ == c886570YjU.LIZ && Intrinsics.areEqual(this.LIZIZ, c886570YjU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c886570YjU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c886570YjU.LIZLLL) && Intrinsics.areEqual(this.LJ, c886570YjU.LJ) && Intrinsics.areEqual(this.LJFF, c886570YjU.LJFF) && Intrinsics.areEqual(this.LJI, c886570YjU.LJI) && Intrinsics.areEqual(this.LJII, c886570YjU.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c886570YjU.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c886570YjU.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c886570YjU.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c886570YjU.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c886570YjU.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c886570YjU.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c886570YjU.LJIILJJIL) && this.LJIILL == c886570YjU.LJIILL && this.LJIILLIIL == c886570YjU.LJIILLIIL && Intrinsics.areEqual(this.LJIIZILJ, c886570YjU.LJIIZILJ) && this.LJIJ == c886570YjU.LJIJ && this.LJIJI == c886570YjU.LJIJI;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (((((((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        String str2 = this.LJI;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJII;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJIIIZ.hashCode()) * 31;
        String str5 = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIJJI;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.LJIIL;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str7 = this.LJIILIIL;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num2 = this.LJIILJJIL;
        int iHashCode9 = (((((iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31) + this.LJIILL.hashCode()) * 31) + (this.LJIILLIIL ? 1231 : 1237)) * 31;
        String str8 = this.LJIIZILJ;
        return ((((iHashCode9 + (str8 != null ? str8.hashCode() : 0)) * 31) + (this.LJIJ ? 1231 : 1237)) * 31) + (this.LJIJI ? 1231 : 1237);
    }

    public final String toString() {
        return "PopularRecommendCardData(position=" + this.LIZ + ", fromGroupId=" + this.LIZIZ + ", query=" + this.LIZJ + ", pd=" + this.LIZLLL + ", categoryName=" + this.LJ + ", businessId=" + this.LJFF + ", adId=" + this.LJI + ", srcTitle=" + this.LJII + ", feedGid=" + this.LJIIIIZZ + ", searchPosition=" + this.LJIIIZ + ", columnType=" + this.LJIIJ + ", cardId=" + this.LJIIJJI + ", docType=" + this.LJIIL + ", alaSrc=" + this.LJIILIIL + ", adStyleType=" + this.LJIILJJIL + ", videoType=" + this.LJIILL + ", isAd=" + this.LJIILLIIL + ", fusionCardId=" + this.LJIIZILJ + ", isLastFusionCard=" + this.LJIJ + ", isFusionCard=" + this.LJIJI + ')';
    }

    public C886570YjU(int i, String str, String query, String pd, String categoryName, String businessId, String str2, String str3, String str4, String searchPosition, String str5, String str6, Integer num, String str7, Integer num2, AwemeVideoType videoType, boolean z, String str8, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(pd, "pd");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(searchPosition, "searchPosition");
        Intrinsics.checkNotNullParameter(videoType, "videoType");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = query;
        this.LIZLLL = pd;
        this.LJ = categoryName;
        this.LJFF = businessId;
        this.LJI = str2;
        this.LJII = str3;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = searchPosition;
        this.LJIIJ = str5;
        this.LJIIJJI = str6;
        this.LJIIL = num;
        this.LJIILIIL = str7;
        this.LJIILJJIL = num2;
        this.LJIILL = videoType;
        this.LJIILLIIL = z;
        this.LJIIZILJ = str8;
        this.LJIJ = z2;
        this.LJIJI = z3;
    }
}
