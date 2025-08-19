package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BjQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2217211BjQ {

    @SerializedName("author")
    public final String LIZ;

    @SerializedName("bookInfo")
    public final C2217221BjR LIZIZ;

    @SerializedName("bookName")
    public final String LIZJ;

    @SerializedName("chapterList")
    public final List<C2217181BjN> LIZLLL;

    @SerializedName("chapterList_selector")
    public final List<C02TU> LJ;

    @SerializedName("coverUrl")
    public final String LJFF;

    @SerializedName("lastUrl")
    public final String LJI;

    @SerializedName("nextUrl")
    public final String LJII;

    @SerializedName("preUrl")
    public final String LJIIIIZZ;

    @SerializedName("realUrl")
    public final String LJIIIZ;

    @SerializedName("url")
    public String LJIIJ;

    @SerializedName("catalogInfo")
    public final C2217201BjP LJIIJJI;

    @SerializedName("chapterNumber")
    public Integer LJIIL;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LJIILIIL;

    @SerializedName("favicon")
    public final String LJIILJJIL;

    @SerializedName("iframe")
    public final String LJIILL;

    @SerializedName("isPCPage")
    public final Boolean LJIILLIIL;

    @SerializedName("length")
    public final Integer LJIIZILJ;

    @SerializedName("raw_title")
    public final String LJIJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LJIJI;

    @SerializedName("windowWidth")
    public final Integer LJIJJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2217211BjQ)) {
            return false;
        }
        C2217211BjQ c2217211BjQ = (C2217211BjQ) obj;
        return Intrinsics.areEqual(this.LIZ, c2217211BjQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2217211BjQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2217211BjQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2217211BjQ.LIZLLL) && Intrinsics.areEqual(this.LJ, c2217211BjQ.LJ) && Intrinsics.areEqual(this.LJFF, c2217211BjQ.LJFF) && Intrinsics.areEqual(this.LJI, c2217211BjQ.LJI) && Intrinsics.areEqual(this.LJII, c2217211BjQ.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2217211BjQ.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2217211BjQ.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2217211BjQ.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2217211BjQ.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c2217211BjQ.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c2217211BjQ.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c2217211BjQ.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c2217211BjQ.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c2217211BjQ.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c2217211BjQ.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c2217211BjQ.LJIJ) && Intrinsics.areEqual(this.LJIJI, c2217211BjQ.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c2217211BjQ.LJIJJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C2217221BjR c2217221BjR = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c2217221BjR == null ? 0 : c2217221BjR.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C2217181BjN> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<C02TU> list2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        C2217201BjP c2217201BjP = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (c2217201BjP == null ? 0 : c2217201BjP.hashCode())) * 31;
        Integer num = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (num == null ? 0 : num.hashCode())) * 31;
        String str9 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Boolean bool = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.LJIIZILJ;
        int iHashCode18 = (iHashCode17 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str12 = this.LJIJ;
        int iHashCode19 = (iHashCode18 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.LJIJI;
        int iHashCode20 = (iHashCode19 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Integer num3 = this.LJIJJ;
        return iHashCode20 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final C2217221BjR LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final C2217201BjP LIZLLL() {
        return this.LJIIJJI;
    }

    public final List<C2217181BjN> LJ() {
        return this.LIZLLL;
    }

    public final List<C02TU> LJFF() {
        return this.LJ;
    }

    public final Integer LJI() {
        return this.LJIIL;
    }

    public final String LJII() {
        return this.LJIILIIL;
    }

    public final String LJIIIIZZ() {
        return this.LJFF;
    }

    public final String LJIIIZ() {
        return this.LJIJ;
    }

    public final String LJIIJ() {
        return this.LJIIIZ;
    }

    public final String LJIIJJI() {
        return this.LJIJI;
    }

    public final String LJIIL() {
        return this.LJIIJ;
    }

    public final String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public C2217211BjQ() {
        this("", new C2217221BjR("", "", "", "", "", "", "", "", "", "", ""), "", null, null, "", "", "", "", "", "", new C2217201BjP("", "", ""), null, "", "", "", Boolean.FALSE, 0, "", "", 0);
    }

    public final void LJIILIIL(Integer num) {
        this.LJIIL = num;
    }

    public final void LJIILJJIL(String str) {
        this.LJIJI = str;
    }

    public final void LJIILL(String str) {
        this.LJIIJ = str;
    }

    public C2217211BjQ(String str, C2217221BjR c2217221BjR, String str2, List<C2217181BjN> list, List<C02TU> list2, String str3, String str4, String str5, String str6, String str7, String str8, C2217201BjP c2217201BjP, Integer num, String str9, String str10, String str11, Boolean bool, Integer num2, String str12, String str13, Integer num3) {
        this.LIZ = str;
        this.LIZIZ = c2217221BjR;
        this.LIZJ = str2;
        this.LIZLLL = list;
        this.LJ = list2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
        this.LJIIJ = str8;
        this.LJIIJJI = c2217201BjP;
        this.LJIIL = num;
        this.LJIILIIL = str9;
        this.LJIILJJIL = str10;
        this.LJIILL = str11;
        this.LJIILLIIL = bool;
        this.LJIIZILJ = num2;
        this.LJIJ = str12;
        this.LJIJI = str13;
        this.LJIJJ = num3;
    }
}
