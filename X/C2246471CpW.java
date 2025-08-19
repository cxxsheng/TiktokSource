package X;

import O.O;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CpW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246471CpW {

    @SerializedName("icon_gecko_channel")
    public final String LIZ;

    @SerializedName("icon_image")
    public final String LIZIZ;

    @SerializedName("icon_lottie")
    public final String LIZJ;

    @SerializedName("background_color_begin")
    public final String LIZLLL;

    @SerializedName("background_color_end")
    public final String LJ;

    @SerializedName("border_color")
    public final String LJFF;

    @SerializedName("hint_text")
    public final String LJI;

    @SerializedName("hint_text_color")
    public final String LJII;

    @SerializedName("action_btn_text")
    public final String LJIIIIZZ;

    @SerializedName("action_btn_text_color")
    public final String LJIIIZ;

    @SerializedName("action_btn_schema")
    public final String LJIIJ;

    @SerializedName("time_manager_btn_text_color")
    public final String LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2246471CpW)) {
            return false;
        }
        C2246471CpW c2246471CpW = (C2246471CpW) obj;
        return Intrinsics.areEqual(this.LIZ, c2246471CpW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2246471CpW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2246471CpW.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2246471CpW.LIZLLL) && Intrinsics.areEqual(this.LJ, c2246471CpW.LJ) && Intrinsics.areEqual(this.LJFF, c2246471CpW.LJFF) && Intrinsics.areEqual(this.LJI, c2246471CpW.LJI) && Intrinsics.areEqual(this.LJII, c2246471CpW.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2246471CpW.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2246471CpW.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2246471CpW.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2246471CpW.LJIIJJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.LJIIJJI;
        return iHashCode11 + (str12 != null ? str12.hashCode() : 0);
    }

    public final String toString() {
        return O.C("AntiAddictionPushConfig(iconChannel=", this.LIZ, ", iconImage=", this.LIZIZ, ", iconLottie=", this.LIZJ, ", bgColorBegin=", this.LIZLLL, ", bgColorEnd=", this.LJ, ", borderColor=", this.LJFF, ", hintText=", this.LJI, ", hintTextColor=", this.LJII, ", actionButtonText=", this.LJIIIIZZ, ", actionButtonTextColor=", this.LJIIIZ, ", actionButtonSchema=", this.LJIIJ, ", timeTimeManagerBtnTextColor=", this.LJIIJJI, ')');
    }

    public final String LIZ() {
        return this.LJIIJ;
    }

    public final String LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZJ() {
        return this.LJIIIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LJI;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public final String LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final String LJIIIZ() {
        return this.LIZJ;
    }

    public final String LJIIJ() {
        return this.LJIIJJI;
    }

    public C2246471CpW() {
        this("", "", "", "#FAFDFF", "#F3F9FF", "0x99FFFFFF", "休息一下吧", "#161823", "设置提醒", "#FE2C55", "", "");
    }

    public C2246471CpW(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = str9;
        this.LJIIIZ = str10;
        this.LJIIJ = str11;
        this.LJIIJJI = str12;
    }
}
