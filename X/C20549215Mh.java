package X;

import O.O;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Mh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20549215Mh {

    @SerializedName("notice_top_k")
    public final int LIZ;

    @SerializedName("notice_count_single_chat_24hour")
    public final int LIZIZ;

    @SerializedName("notice_sum_count_24hour")
    public final int LIZJ;

    @SerializedName("notice_apply_content_text")
    public final String LIZLLL;

    @SerializedName("notice_apply_action_text")
    public final String LJ;

    @SerializedName("topbar_count_single_chat_24hour")
    public final int LJFF;

    @SerializedName("topbar_sum_count_24hour")
    public final int LJI;

    @SerializedName("topbar_close_exit_day")
    public final int LJII;

    @SerializedName("topbar_continuous_show_count")
    public final int LJIIIIZZ;

    @SerializedName("topbar_continuous_show_exit_day")
    public final int LJIIIZ;

    @SerializedName("send_message_card_hint")
    public final String LJIIJ;

    @SerializedName("receive_message_card_hint")
    public final String LJIIJJI;

    @SerializedName("receive_message_card_push")
    public final String LJIIL;

    @SerializedName("already_close_friend_tip")
    public final String LJIILIIL;

    @SerializedName("add_close_friend_tip")
    public final String LJIILJJIL;

    @SerializedName("wait_add_close_friend_tip")
    public final String LJIILL;

    @SerializedName("follow_close_friend_tip")
    public final String LJIILLIIL;

    @SerializedName("top_bar_guide_tip")
    public final String LJIIZILJ;

    @SerializedName("follow_close_friend_add_friends_tip")
    public final String LJIJ;

    @SerializedName("topbar_single_chat_click_close_count")
    public final int LJIJI;

    @SerializedName("topbar_single_chat_click_close_exit_days")
    public final int LJIJJ;

    @SerializedName("topbar_single_chat_click_close_forever_exit_count")
    public final int LJIJJLI;

    @SerializedName("notice_single_chat_show_count")
    public final int LJIL;

    @SerializedName("notice_single_chat_show_exit_days")
    public final int LJJ;

    @SerializedName("notice_single_chat_show_forever_exit_count")
    public final int LJJI;

    @SerializedName("notice_left_icon")
    public final String LJJIFFI;

    @SerializedName("notice_single_chat_show_max_count")
    public final int LJJII;

    @SerializedName("notice_apply_content_text_opt_v1")
    public final String LJJIII;

    @SerializedName("notice_apply_content_text_opt_v2")
    public final String LJJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20549215Mh)) {
            return false;
        }
        C20549215Mh c20549215Mh = (C20549215Mh) obj;
        return this.LIZ == c20549215Mh.LIZ && this.LIZIZ == c20549215Mh.LIZIZ && this.LIZJ == c20549215Mh.LIZJ && Intrinsics.areEqual(this.LIZLLL, c20549215Mh.LIZLLL) && Intrinsics.areEqual(this.LJ, c20549215Mh.LJ) && this.LJFF == c20549215Mh.LJFF && this.LJI == c20549215Mh.LJI && this.LJII == c20549215Mh.LJII && this.LJIIIIZZ == c20549215Mh.LJIIIIZZ && this.LJIIIZ == c20549215Mh.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c20549215Mh.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c20549215Mh.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c20549215Mh.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c20549215Mh.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c20549215Mh.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c20549215Mh.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c20549215Mh.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c20549215Mh.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c20549215Mh.LJIJ) && this.LJIJI == c20549215Mh.LJIJI && this.LJIJJ == c20549215Mh.LJIJJ && this.LJIJJLI == c20549215Mh.LJIJJLI && this.LJIL == c20549215Mh.LJIL && this.LJJ == c20549215Mh.LJJ && this.LJJI == c20549215Mh.LJJI && Intrinsics.areEqual(this.LJJIFFI, c20549215Mh.LJJIFFI) && this.LJJII == c20549215Mh.LJJII && Intrinsics.areEqual(this.LJJIII, c20549215Mh.LJJIII) && Intrinsics.areEqual(this.LJJIIJ, c20549215Mh.LJJIIJ);
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode2 = (((((((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31;
        String str3 = this.LJIIJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIJJI;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIL;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIILIIL;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIILJJIL;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIILL;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIILLIIL;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIZILJ;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIJ;
        int iHashCode11 = (((((((((((((iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31) + this.LJIJI) * 31) + this.LJIJJ) * 31) + this.LJIJJLI) * 31) + this.LJIL) * 31) + this.LJJ) * 31) + this.LJJI) * 31;
        String str12 = this.LJJIFFI;
        int iHashCode12 = (((iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31) + this.LJJII) * 31;
        String str13 = this.LJJIII;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.LJJIIJ;
        return iHashCode13 + (str14 != null ? str14.hashCode() : 0);
    }

    public final String toString() {
        return O.C("IMCFConfig(noticeTopK=", Integer.valueOf(this.LIZ), ", noticeCountSingleChat24Hour=", Integer.valueOf(this.LIZIZ), ", noticeSumCount24Hour=", Integer.valueOf(this.LIZJ), ", noticeApplyContentText=", this.LIZLLL, ", noticeApplyActionText=", this.LJ, ", topbarCountSingleChat24Hour=", Integer.valueOf(this.LJFF), ", topbarSumCount24Hour=", Integer.valueOf(this.LJI), ", topbarCloseExitDay=", Integer.valueOf(this.LJII), ", topbarContinusShowCount=", Integer.valueOf(this.LJIIIIZZ), ", topbarContinusShowExitDay=", Integer.valueOf(this.LJIIIZ), ", sendMessageCardHint=", this.LJIIJ, ", receiveMessageCardHint=", this.LJIIJJI, ", receiveMessageCardPush=", this.LJIIL, ", alreadyCloseFriendTip=", this.LJIILIIL, ", addCloseFriendTip=", this.LJIILJJIL, ", waitAddCloseFriendTip=", this.LJIILL, ", followCloseFriendTip=", this.LJIILLIIL, ", topBarGuideTip=", this.LJIIZILJ, ", followCloseFriendAddFriendsTip=", this.LJIJ, ", topbarSingleChatClickCloseCount=", Integer.valueOf(this.LJIJI), ", topbarSingleChatClickCloseExitDays=", Integer.valueOf(this.LJIJJ), ", topbarSingleChatClickCloseForeverExitCount=", Integer.valueOf(this.LJIJJLI), ", noticeSingleChatShowCount=", Integer.valueOf(this.LJIL), ", noticeSingleChatShowExitDays=", Integer.valueOf(this.LJJ), ", noticeSingleChatShowForeverExitCount=", Integer.valueOf(this.LJJI), ", noticeLeftIcon=", this.LJJIFFI, ", noticeSingleChatShowMaxCount=", Integer.valueOf(this.LJJII), ", noticeApplyContentTextOptV1=", this.LJJIII, ", noticeApplyContentTextOptV2=", this.LJJIIJ, ')');
    }

    public final String LIZ() {
        return this.LJJIFFI;
    }

    public final String LIZIZ() {
        return this.LJIIJJI;
    }

    public final String LIZJ() {
        return this.LJIIL;
    }

    public final String LIZLLL() {
        return this.LJIIJ;
    }

    public C20549215Mh() {
        this(10, 1, 3, null, null, 1, 3, 7, 3, 30, null, null, null, null, null, null, null, null, null, 1, 7, 2, 1, 7, 2, "https://p6.douyinpic.com/aweme-client-static-resource/cf_notice_icon.png~tplv-obj.image", 5, null, null);
    }

    public C20549215Mh(int i, int i2, int i3, String str, String str2, int i4, int i5, int i6, int i7, int i8, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i9, int i10, int i11, int i12, int i13, int i14, String str12, int i15, String str13, String str14) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = i4;
        this.LJI = i5;
        this.LJII = i6;
        this.LJIIIIZZ = i7;
        this.LJIIIZ = i8;
        this.LJIIJ = str3;
        this.LJIIJJI = str4;
        this.LJIIL = str5;
        this.LJIILIIL = str6;
        this.LJIILJJIL = str7;
        this.LJIILL = str8;
        this.LJIILLIIL = str9;
        this.LJIIZILJ = str10;
        this.LJIJ = str11;
        this.LJIJI = i9;
        this.LJIJJ = i10;
        this.LJIJJLI = i11;
        this.LJIL = i12;
        this.LJJ = i13;
        this.LJJI = i14;
        this.LJJIFFI = str12;
        this.LJJII = i15;
        this.LJJIII = str13;
        this.LJJIIJ = str14;
    }
}
