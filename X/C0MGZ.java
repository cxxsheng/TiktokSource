package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MGZ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MGZ {

    @SerializedName("disable_whole_func")
    public Boolean LIZ;

    @SerializedName("disable_whole_func_toast")
    public String LIZIZ;

    @SerializedName("disable_publish")
    public Boolean LIZJ;

    @SerializedName("disable_lora_publish")
    public Boolean LIZLLL;

    @SerializedName("disable_msg_share")
    public Boolean LJ;

    @SerializedName("disable_lora_group_photo_join")
    public Boolean LJFF;

    @SerializedName("disable_gan_group_photo_join")
    public Boolean LJI;

    @SerializedName("disable_group_photo_join_toast")
    public String LJII;

    @SerializedName("disable_lora_group_photo_reflow")
    public Boolean LJIIIIZZ;

    @SerializedName("disable_gan_group_photo_reflow")
    public Boolean LJIIIZ;

    @SerializedName("disable_group_photo_reflow_toast")
    public String LJIIJ;

    @SerializedName("finish_notice_sync_delay")
    public Long LJIIJJI;

    @SerializedName("expired_after_days")
    public Integer LJIIL;

    @SerializedName("feed_auto_play_interval_ms")
    public Long LJIILIIL;

    @SerializedName("history_card_subtitle_color")
    public final String LJIILJJIL;

    @SerializedName("message_card_title_color")
    public String LJIILL;

    @SerializedName("message_card_subtitle_color")
    public String LJIILLIIL;

    @SerializedName("message_card_btn_text")
    public String LJIIZILJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MGZ)) {
            return false;
        }
        C0MGZ c0mgz = (C0MGZ) obj;
        return Intrinsics.areEqual(this.LIZ, c0mgz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0mgz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0mgz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0mgz.LIZLLL) && Intrinsics.areEqual(this.LJ, c0mgz.LJ) && Intrinsics.areEqual(this.LJFF, c0mgz.LJFF) && Intrinsics.areEqual(this.LJI, c0mgz.LJI) && Intrinsics.areEqual(this.LJII, c0mgz.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0mgz.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0mgz.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0mgz.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0mgz.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0mgz.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c0mgz.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c0mgz.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c0mgz.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c0mgz.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c0mgz.LJIIZILJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        String str2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool7 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        String str3 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (num == null ? 0 : num.hashCode())) * 31;
        Long l2 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str4 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIZILJ;
        return iHashCode17 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        return "ShootOtherConfigs(disableWholeFunc=" + this.LIZ + ", disableWholeFuncToast=" + this.LIZIZ + ", disablePublish=" + this.LIZJ + ", disableLoraPublish=" + this.LIZLLL + ", disableMsgShare=" + this.LJ + ", disableLoraGroupPhotoJoin=" + this.LJFF + ", disableGanGroupPhotoJoin=" + this.LJI + ", disableGroupPhotoJoinToast=" + this.LJII + ", disableLoraGroupPhotoReflow=" + this.LJIIIIZZ + ", disableGanGroupPhotoReflow=" + this.LJIIIZ + ", disableGanGroupPhotoReflowToast=" + this.LJIIJ + ", syncDelay=" + this.LJIIJJI + ", expireAfterDays=" + this.LJIIL + ", feedAutoPlayInterval=" + this.LJIILIIL + ", historyDialogItemTextColor=" + this.LJIILJJIL + ", msgCradTitleColor=" + this.LJIILL + ", msgCradDescColor=" + this.LJIILLIIL + ", msgCradBtnText=" + this.LJIIZILJ + ')';
    }

    public final Boolean LIZ() {
        return this.LJI;
    }

    public final Boolean LIZIZ() {
        return this.LJIIIZ;
    }

    public final String LIZJ() {
        return this.LJIIJ;
    }

    public final String LIZLLL() {
        return this.LJII;
    }

    public final Boolean LJ() {
        return this.LJFF;
    }

    public final Boolean LJFF() {
        return this.LJIIIIZZ;
    }

    public final Boolean LJI() {
        return this.LIZLLL;
    }

    public final Boolean LJII() {
        return this.LJ;
    }

    public final Boolean LJIIIIZZ() {
        return this.LIZJ;
    }

    public final Boolean LJIIIZ() {
        return this.LIZ;
    }

    public final String LJIIJ() {
        return this.LIZIZ;
    }

    public final Integer LJIIJJI() {
        return this.LJIIL;
    }

    public final Long LJIIL() {
        return this.LJIILIIL;
    }

    public final String LJIILIIL() {
        return this.LJIIZILJ;
    }

    public final String LJIILJJIL() {
        return this.LJIILLIIL;
    }

    public final String LJIILL() {
        return this.LJIILL;
    }

    public final Long LJIILLIIL() {
        return this.LJIIJJI;
    }

    public C0MGZ() {
        this(Boolean.FALSE, "暂不支持", Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, "暂不支持", Boolean.FALSE, Boolean.FALSE, "暂不支持", 800L, 30, 1500L, "#57161823", "#E6FFFFFF", "#FFFFFFFF", "去合照");
    }

    public C0MGZ(Boolean bool, String str, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, String str2, Boolean bool7, Boolean bool8, String str3, Long l, Integer num, Long l2, String str4, String str5, String str6, String str7) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = bool2;
        this.LIZLLL = bool3;
        this.LJ = bool4;
        this.LJFF = bool5;
        this.LJI = bool6;
        this.LJII = str2;
        this.LJIIIIZZ = bool7;
        this.LJIIIZ = bool8;
        this.LJIIJ = str3;
        this.LJIIJJI = l;
        this.LJIIL = num;
        this.LJIILIIL = l2;
        this.LJIILJJIL = str4;
        this.LJIILL = str5;
        this.LJIILLIIL = str6;
        this.LJIIZILJ = str7;
    }
}
