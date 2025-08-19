package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N6u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592810N6u {
    public final Integer LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final Integer LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final boolean LJIIZILJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C592810N6u)) {
            return false;
        }
        C592810N6u c592810N6u = (C592810N6u) obj;
        return Intrinsics.areEqual(this.LIZ, c592810N6u.LIZ) && this.LIZIZ == c592810N6u.LIZIZ && Intrinsics.areEqual(this.LIZJ, c592810N6u.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c592810N6u.LIZLLL) && Intrinsics.areEqual(this.LJ, c592810N6u.LJ) && Intrinsics.areEqual(this.LJFF, c592810N6u.LJFF) && this.LJI == c592810N6u.LJI && Intrinsics.areEqual(this.LJII, c592810N6u.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c592810N6u.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c592810N6u.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c592810N6u.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c592810N6u.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c592810N6u.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c592810N6u.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c592810N6u.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c592810N6u.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c592810N6u.LJIILLIIL) && this.LJIIZILJ == c592810N6u.LJIIZILJ;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (((num == null ? 0 : num.hashCode()) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJ.hashCode()) * 31;
        String str3 = this.LJFF;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJI) * 31) + this.LJII.hashCode()) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.LJIIJ;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str6 = this.LJIIJJI;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIL;
        int iHashCode9 = (((iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.LJIILIIL.hashCode()) * 31;
        String str8 = this.LJIILJJIL;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIILL;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIILLIIL;
        return ((iHashCode11 + (str10 != null ? str10.hashCode() : 0)) * 31) + (this.LJIIZILJ ? 1231 : 1237);
    }

    public final String toString() {
        return "FollowTabRequest(cursor=" + this.LIZ + ", count=" + this.LIZIZ + ", filters=" + this.LIZJ + ", followTabShopFilters=" + this.LIZLLL + ", pageName=" + this.LJ + ", pageNum=" + this.LJFF + ", tabId=" + this.LJI + ", ecomSceneId=" + this.LJII + ", postBack=" + this.LJIIIIZZ + ", wysiwygItems=" + this.LJIIIZ + ", wysiwygPosition=" + this.LJIIJ + ", wysiwygSceneId=" + this.LJIIJJI + ", wysiwygBlockName=" + this.LJIIL + ", enterFrom=" + this.LJIILIIL + ", followTabLoadModule=" + this.LJIILJJIL + ", followTabRefreshCards=" + this.LJIILL + ", mallCategoryFollowBeforeHasFollow=" + this.LJIILLIIL + ", isMallCategoryTab=" + this.LJIIZILJ + ')';
    }

    public C592810N6u(Integer num, int i, String str, String str2, String pageName, String str3, int i2, String ecomSceneId, String str4, String str5, Integer num2, String str6, String str7, String enterFrom, String str8, String str9, String str10) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(ecomSceneId, "ecomSceneId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = num;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = pageName;
        this.LJFF = str3;
        this.LJI = i2;
        this.LJII = ecomSceneId;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = str5;
        this.LJIIJ = num2;
        this.LJIIJJI = str6;
        this.LJIIL = str7;
        this.LJIILIIL = enterFrom;
        this.LJIILJJIL = str8;
        this.LJIILL = str9;
        this.LJIILLIIL = str10;
        this.LJIIZILJ = true;
    }
}
