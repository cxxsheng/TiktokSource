package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cmA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1029030cmA {

    @SerializedName("first_time")
    public final Integer LIZ;

    @SerializedName("tags")
    public final List<String> LIZIZ;

    @SerializedName("style_type")
    public final Integer LIZJ;

    @SerializedName("promotion_source")
    public final Long LIZLLL;

    @SerializedName("promotion_id")
    public final String LJ;

    @SerializedName("product_id")
    public final String LJFF;

    @SerializedName("sub_product_id")
    public final String LJI;

    @SerializedName("shop_id")
    public final String LJII;

    @SerializedName("comment_default_text")
    public final String LJIIIIZZ;

    @SerializedName("ab_test_version")
    public final Integer LJIIIZ;

    @SerializedName("pack_source")
    public final String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1029030cmA)) {
            return false;
        }
        C1029030cmA c1029030cmA = (C1029030cmA) obj;
        return Intrinsics.areEqual(this.LIZ, c1029030cmA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1029030cmA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1029030cmA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1029030cmA.LIZLLL) && Intrinsics.areEqual(this.LJ, c1029030cmA.LJ) && Intrinsics.areEqual(this.LJFF, c1029030cmA.LJFF) && Intrinsics.areEqual(this.LJI, c1029030cmA.LJI) && Intrinsics.areEqual(this.LJII, c1029030cmA.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1029030cmA.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1029030cmA.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1029030cmA.LJIIJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num3 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str6 = this.LJIIJ;
        return iHashCode10 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        return "ECInstantAnchorExtra(firstTime=" + this.LIZ + ", tags=" + this.LIZIZ + ", styleType=" + this.LIZJ + ", promotionSource=" + this.LIZLLL + ", promotionId=" + this.LJ + ", productId=" + this.LJFF + ", subProductId=" + this.LJI + ", shopId=" + this.LJII + ", commentDefaultText=" + this.LJIIIIZZ + ", abTestVersion=" + this.LJIIIZ + ", packSource=" + this.LJIIJ + ')';
    }

    public final Integer LIZ() {
        return this.LJIIIZ;
    }

    public final String LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LJIIJ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final Long LJI() {
        return this.LIZLLL;
    }

    public final String LJII() {
        return this.LJII;
    }

    public final String LJIIIIZZ() {
        return this.LJI;
    }

    public final List<String> LJIIIZ() {
        return this.LIZIZ;
    }

    public C1029030cmA() {
        this(null, null, -1, 0L, null, null, null, null, null, 0, null);
    }

    public C1029030cmA(Integer num, List<String> list, Integer num2, Long l, String str, String str2, String str3, String str4, String str5, Integer num3, String str6) {
        this.LIZ = num;
        this.LIZIZ = list;
        this.LIZJ = num2;
        this.LIZLLL = l;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = num3;
        this.LJIIJ = str6;
    }
}
