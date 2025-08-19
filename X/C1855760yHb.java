package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yHb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855760yHb {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("lru_size")
    public final int LIZIZ;

    @SerializedName("message_tab_bar")
    public final Boolean LIZJ;

    @SerializedName("message_tab_cell")
    public final Boolean LIZLLL;

    @SerializedName("acb_entrance")
    public final Boolean LJ;

    @SerializedName("accept_banner")
    public final Boolean LJFF;

    @SerializedName("message_card")
    public final Boolean LJI;

    @SerializedName("message_tab_cell_icon")
    public final Boolean LJII;

    @SerializedName("con_top_pendant")
    public final Boolean LJIIIIZZ;

    @SerializedName("con_full_screen_animation")
    public final Boolean LJIIIZ;

    @SerializedName("group_con_full_screen_animation")
    public final Boolean LJIIJ;

    @SerializedName("message_follow_bar")
    public final Boolean LJIIJJI;

    @SerializedName("feed_fast_share")
    public final Boolean LJIIL;

    @SerializedName("im_share_subtitle_redpacket_icon")
    public final Boolean LJIILIIL;

    @SerializedName("im_share_insert")
    public final Boolean LJIILJJIL;

    @SerializedName("im_follow_back_title")
    public final String LJIILL;

    @SerializedName("change_feed_share_color")
    public final Boolean LJIILLIIL;

    @SerializedName("feed_fast_share_replace_user")
    public final Boolean LJIIZILJ;

    @SerializedName("enable_group_indicator_exit")
    public final boolean LJIJ;

    @SerializedName("group_indicator_exit_days")
    public final int LJIJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1855760yHb)) {
            return false;
        }
        C1855760yHb c1855760yHb = (C1855760yHb) obj;
        return Intrinsics.areEqual(this.LIZ, c1855760yHb.LIZ) && this.LIZIZ == c1855760yHb.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1855760yHb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1855760yHb.LIZLLL) && Intrinsics.areEqual(this.LJ, c1855760yHb.LJ) && Intrinsics.areEqual(this.LJFF, c1855760yHb.LJFF) && Intrinsics.areEqual(this.LJI, c1855760yHb.LJI) && Intrinsics.areEqual(this.LJII, c1855760yHb.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1855760yHb.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1855760yHb.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1855760yHb.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1855760yHb.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1855760yHb.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1855760yHb.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1855760yHb.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1855760yHb.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1855760yHb.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c1855760yHb.LJIIZILJ) && this.LJIJ == c1855760yHb.LJIJ && this.LJIJI == c1855760yHb.LJIJI;
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (((bool == null ? 0 : bool.hashCode()) * 31) + this.LIZIZ) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.LJI;
        int iHashCode6 = (iHashCode5 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.LJII;
        int iHashCode7 = (iHashCode6 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Boolean bool9 = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        Boolean bool10 = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (bool10 == null ? 0 : bool10.hashCode())) * 31;
        Boolean bool11 = this.LJIIJJI;
        int iHashCode11 = (iHashCode10 + (bool11 == null ? 0 : bool11.hashCode())) * 31;
        Boolean bool12 = this.LJIIL;
        int iHashCode12 = (iHashCode11 + (bool12 == null ? 0 : bool12.hashCode())) * 31;
        Boolean bool13 = this.LJIILIIL;
        int iHashCode13 = (iHashCode12 + (bool13 == null ? 0 : bool13.hashCode())) * 31;
        Boolean bool14 = this.LJIILJJIL;
        int iHashCode14 = (iHashCode13 + (bool14 == null ? 0 : bool14.hashCode())) * 31;
        String str = this.LJIILL;
        int iHashCode15 = (iHashCode14 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool15 = this.LJIILLIIL;
        int iHashCode16 = (iHashCode15 + (bool15 == null ? 0 : bool15.hashCode())) * 31;
        Boolean bool16 = this.LJIIZILJ;
        return ((((iHashCode16 + (bool16 != null ? bool16.hashCode() : 0)) * 31) + (this.LJIJ ? 1231 : 1237)) * 31) + this.LJIJI;
    }

    public final String toString() {
        return "IncentiveChatEntranceConfig(globalEnable=" + this.LIZ + ", memCacheLruSize=" + this.LIZIZ + ", messageTabBar=" + this.LIZJ + ", messageTabCell=" + this.LIZLLL + ", acbEntrance=" + this.LJ + ", acceptBanner=" + this.LJFF + ", messageCard=" + this.LJI + ", messageTabCellIcon=" + this.LJII + ", conTopPendant=" + this.LJIIIIZZ + ", conFullScreenAnimation=" + this.LJIIIZ + ", groupConFullScreenAnimation=" + this.LJIIJ + ", messageFollowBar=" + this.LJIIJJI + ", feedFastShare=" + this.LJIIL + ", imShareRedpacketIcon=" + this.LJIILIIL + ", imShareInsert=" + this.LJIILJJIL + ", imFollowBackTitle=" + this.LJIILL + ", changeFeedShareColor=" + this.LJIILLIIL + ", feedFastShareReplaceUser=" + this.LJIIZILJ + ", enableGroupIndicatorExit=" + this.LJIJ + ", groupIndicatorExitDays=" + this.LJIJI + ')';
    }

    public final Boolean LIZ() {
        return this.LJ;
    }

    public final Boolean LIZIZ() {
        return this.LJFF;
    }

    public final Boolean LIZJ() {
        return this.LJIILLIIL;
    }

    public final Boolean LIZLLL() {
        return this.LJIIIZ;
    }

    public final boolean LJ() {
        return this.LJIJ;
    }

    public final Boolean LJFF() {
        return this.LJIIL;
    }

    public final Boolean LJI() {
        return this.LJIIZILJ;
    }

    public final Boolean LJII() {
        return this.LIZ;
    }

    public final Boolean LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final int LJIIIZ() {
        return this.LJIJI;
    }

    public final String LJIIJ() {
        return this.LJIILL;
    }

    public final Boolean LJIIJJI() {
        return this.LJIILJJIL;
    }

    public final Boolean LJIIL() {
        return this.LJIILIIL;
    }

    public final int LJIILIIL() {
        return this.LIZIZ;
    }

    public final Boolean LJIILJJIL() {
        return this.LJI;
    }

    public final Boolean LJIILL() {
        return this.LJIIJJI;
    }

    public final Boolean LJIILLIIL() {
        return this.LIZJ;
    }

    public final Boolean LJIIZILJ() {
        return this.LJII;
    }

    public C1855760yHb() {
        this(Boolean.TRUE, 30, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, "回关朋友后，一起聊天开红包", Boolean.FALSE, Boolean.TRUE, true, 7);
    }

    public C1855760yHb(Boolean bool, int i, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Boolean bool11, Boolean bool12, Boolean bool13, Boolean bool14, String str, Boolean bool15, Boolean bool16, boolean z, int i2) {
        this.LIZ = bool;
        this.LIZIZ = i;
        this.LIZJ = bool2;
        this.LIZLLL = bool3;
        this.LJ = bool4;
        this.LJFF = bool5;
        this.LJI = bool6;
        this.LJII = bool7;
        this.LJIIIIZZ = bool8;
        this.LJIIIZ = bool9;
        this.LJIIJ = bool10;
        this.LJIIJJI = bool11;
        this.LJIIL = bool12;
        this.LJIILIIL = bool13;
        this.LJIILJJIL = bool14;
        this.LJIILL = str;
        this.LJIILLIIL = bool15;
        this.LJIIZILJ = bool16;
        this.LJIJ = z;
        this.LJIJI = i2;
    }
}
