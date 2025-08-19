package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fqu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147290fqu {

    @SerializedName("task_key")
    public final String LIZ;

    @SerializedName("show_red_pack")
    public final boolean LIZIZ;

    @SerializedName("toast")
    public final String LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZLLL;

    @SerializedName("desc")
    public final String LJ;

    @SerializedName("reward_desc")
    public final String LJFF;

    @SerializedName("award_num")
    public final int LJI;

    @SerializedName("award_type")
    public final String LJII;

    @SerializedName("button_desc")
    public final String LJIIIIZZ;

    @SerializedName("red_pack_num")
    public final int LJIIIZ;

    @SerializedName("sub_button_desc")
    public final String LJIIJ;

    @SerializedName("schema")
    public final String LJIIJJI;

    @SerializedName("desc_text")
    public final String LJIIL;

    @SerializedName("reward_map")
    public final C412560Fzn LJIILIIL;

    @SerializedName("popup_data")
    public final PopupStruct LJIILJJIL;

    @SerializedName("notice_type")
    public final int LJIILL;

    @SerializedName("red_pack_toast")
    public final C319260CWr LJIILLIIL;

    @SerializedName("model_type")
    public final int LJIIZILJ;

    @SerializedName("award_tag")
    public final String LJIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1147290fqu)) {
            return false;
        }
        C1147290fqu c1147290fqu = (C1147290fqu) obj;
        return Intrinsics.areEqual(this.LIZ, c1147290fqu.LIZ) && this.LIZIZ == c1147290fqu.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1147290fqu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1147290fqu.LIZLLL) && Intrinsics.areEqual(this.LJ, c1147290fqu.LJ) && Intrinsics.areEqual(this.LJFF, c1147290fqu.LJFF) && this.LJI == c1147290fqu.LJI && Intrinsics.areEqual(this.LJII, c1147290fqu.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1147290fqu.LJIIIIZZ) && this.LJIIIZ == c1147290fqu.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1147290fqu.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1147290fqu.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1147290fqu.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1147290fqu.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1147290fqu.LJIILJJIL) && this.LJIILL == c1147290fqu.LJIILL && Intrinsics.areEqual(this.LJIILLIIL, c1147290fqu.LJIILLIIL) && this.LJIIZILJ == c1147290fqu.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c1147290fqu.LJIJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LJI) * 31;
        String str6 = this.LJII;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        int iHashCode7 = (((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.LJIIIZ) * 31;
        String str8 = this.LJIIJ;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIJJI;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIL;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        C412560Fzn c412560Fzn = this.LJIILIIL;
        int iHashCode11 = (iHashCode10 + (c412560Fzn == null ? 0 : c412560Fzn.hashCode())) * 31;
        PopupStruct popupStruct = this.LJIILJJIL;
        int iHashCode12 = (((iHashCode11 + (popupStruct == null ? 0 : popupStruct.hashCode())) * 31) + this.LJIILL) * 31;
        C319260CWr c319260CWr = this.LJIILLIIL;
        int iHashCode13 = (((iHashCode12 + (c319260CWr == null ? 0 : c319260CWr.hashCode())) * 31) + this.LJIIZILJ) * 31;
        String str11 = this.LJIJ;
        return iHashCode13 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        return "RedPacketVideoTaskData(taskKey=" + this.LIZ + ", showRedPack=" + this.LIZIZ + ", toast=" + this.LIZJ + ", title=" + this.LIZLLL + ", desc=" + this.LJ + ", rewardDesc=" + this.LJFF + ", awardNum=" + this.LJI + ", awardType=" + this.LJII + ", buttonDesc=" + this.LJIIIIZZ + ", redPackNum=" + this.LJIIIZ + ", subButtonDesc=" + this.LJIIJ + ", schema=" + this.LJIIJJI + ", descText=" + this.LJIIL + ", rewardMap=" + this.LJIILIIL + ", popupData=" + this.LJIILJJIL + ", noticeType=" + this.LJIILL + ", redPackToast=" + this.LJIILLIIL + ", modelType=" + this.LJIIZILJ + ", awardTag=" + this.LJIJ + ')';
    }

    public final int LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LJIJ;
    }

    public final String LIZJ() {
        return this.LJII;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LJIIL;
    }

    public final PopupStruct LJI() {
        return this.LJIILJJIL;
    }

    public final int LJII() {
        return this.LJIIIZ;
    }

    public final C412560Fzn LJIIIIZZ() {
        return this.LJIILIIL;
    }

    public final String LJIIIZ() {
        return this.LJIIJJI;
    }

    public final String LJIIJ() {
        return this.LJIIJ;
    }

    public final String LJIIJJI() {
        return this.LIZ;
    }

    public final String LJIIL() {
        return this.LIZLLL;
    }

    public C1147290fqu(String str, boolean z, String str2, String str3, String str4, String str5, int i, String str6, String str7, int i2, String str8, String str9, String str10, C412560Fzn c412560Fzn, PopupStruct popupStruct, int i3, C319260CWr c319260CWr, int i4, String str11) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = i;
        this.LJII = str6;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = i2;
        this.LJIIJ = str8;
        this.LJIIJJI = str9;
        this.LJIIL = str10;
        this.LJIILIIL = c412560Fzn;
        this.LJIILJJIL = popupStruct;
        this.LJIILL = i3;
        this.LJIILLIIL = c319260CWr;
        this.LJIIZILJ = i4;
        this.LJIJ = str11;
    }
}
