package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FtF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325221FtF {

    @SerializedName("bg_img")
    public final String LIZ;

    @SerializedName("brand_icon")
    public final String LIZIZ;

    @SerializedName("brand_name")
    public final String LIZJ;

    @SerializedName("activity_tag")
    public final String LIZLLL;

    @SerializedName("send_icon_unable_new")
    public final String LJ;

    @SerializedName("send_icon_enable_new")
    public final String LJFF;

    @SerializedName("quick_entry_card_type")
    public final int LJI;

    @SerializedName("hover_text")
    public final String LJII;

    @SerializedName("tool_bar")
    public final C964180b5Z LJIIIIZZ;

    @SerializedName("parse_icon")
    public final String LJIIIZ;

    @SerializedName("cart_entry")
    public final C1018870cVm LJIIJ;

    @SerializedName("ui_extra_params")
    public final String LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2325221FtF)) {
            return false;
        }
        C2325221FtF c2325221FtF = (C2325221FtF) obj;
        return Intrinsics.areEqual(this.LIZ, c2325221FtF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2325221FtF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2325221FtF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2325221FtF.LIZLLL) && Intrinsics.areEqual(this.LJ, c2325221FtF.LJ) && Intrinsics.areEqual(this.LJFF, c2325221FtF.LJFF) && this.LJI == c2325221FtF.LJI && Intrinsics.areEqual(this.LJII, c2325221FtF.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2325221FtF.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2325221FtF.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2325221FtF.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2325221FtF.LJIIJJI);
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
        int iHashCode6 = (((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.LJI) * 31;
        String str7 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        C964180b5Z c964180b5Z = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (c964180b5Z == null ? 0 : c964180b5Z.hashCode())) * 31;
        String str8 = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        C1018870cVm c1018870cVm = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (c1018870cVm == null ? 0 : c1018870cVm.hashCode())) * 31;
        String str9 = this.LJIIJJI;
        return iHashCode10 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        return "HomePageStaticRawConfig(bgImg=" + this.LIZ + ", brandIcon=" + this.LIZIZ + ", brandName=" + this.LIZJ + ", activityTag=" + this.LIZLLL + ", sendIconDefault=" + this.LJ + ", sendIconEnable=" + this.LJFF + ", quickEntryCardType=" + this.LJI + ", hoverText=" + this.LJII + ", toolbar=" + this.LJIIIIZZ + ", parseIcon=" + this.LJIIIZ + ", cartEntry=" + this.LJIIJ + ", uiExtraParams=" + this.LJIIJJI + ')';
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final C1018870cVm LJ() {
        return this.LJIIJ;
    }

    public final String LJFF() {
        return this.LJII;
    }

    public final String LJI() {
        return this.LJIIIZ;
    }

    public final int LJII() {
        return this.LJI;
    }

    public final String LJIIIIZZ() {
        return this.LJ;
    }

    public final String LJIIIZ() {
        return this.LJFF;
    }

    public final C964180b5Z LJIIJ() {
        return this.LJIIIIZZ;
    }

    public final String LJIIJJI() {
        return this.LJIIJJI;
    }

    public C2325221FtF() {
        this(null, null, null, null, null, null, -1, null, null, null, null, null);
    }

    public C2325221FtF(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7, C964180b5Z c964180b5Z, String str8, C1018870cVm c1018870cVm, String str9) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = i;
        this.LJII = str7;
        this.LJIIIIZZ = c964180b5Z;
        this.LJIIIZ = str8;
        this.LJIIJ = c1018870cVm;
        this.LJIIJJI = str9;
    }
}
