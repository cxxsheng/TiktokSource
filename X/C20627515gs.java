package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15gs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20627515gs {
    public final Integer LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final Boolean LIZLLL;
    public final String LJ = null;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final Integer LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20627515gs)) {
            return false;
        }
        C20627515gs c20627515gs = (C20627515gs) obj;
        return Intrinsics.areEqual(this.LIZ, c20627515gs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20627515gs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20627515gs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20627515gs.LIZLLL) && Intrinsics.areEqual(this.LJ, c20627515gs.LJ) && Intrinsics.areEqual(this.LJFF, c20627515gs.LJFF) && Intrinsics.areEqual(this.LJI, c20627515gs.LJI) && Intrinsics.areEqual(this.LJII, c20627515gs.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c20627515gs.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c20627515gs.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c20627515gs.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c20627515gs.LJIIJJI);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num3 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str6 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIJJI;
        return iHashCode11 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        return "CollectCancelParam(itemType=" + this.LIZ + ", itemId=" + this.LIZIZ + ", itemStatus=" + this.LIZJ + ", onSale=" + this.LIZLLL + ", awemeId=" + this.LJ + ", promotionId=" + this.LJFF + ", authorId=" + this.LJI + ", secAuthorId=" + this.LJII + ", type=" + this.LJIIIIZZ + ", metaParam=" + this.LJIIIZ + ", productId=" + this.LJIIJ + ", previousPage=" + this.LJIIJJI + ')';
    }

    public C20627515gs(Integer num, String str, Integer num2, Boolean bool, String str2, String str3, String str4, Integer num3, String str5, String str6, String str7) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = num2;
        this.LIZLLL = bool;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = num3;
        this.LJIIIZ = str5;
        this.LJIIJ = str6;
        this.LJIIJJI = str7;
    }
}
