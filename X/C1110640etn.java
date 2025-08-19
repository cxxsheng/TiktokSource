package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0etn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110640etn {

    @SerializedName("channel")
    public final String LIZ;

    @SerializedName("right_button_text")
    public final String LIZIZ;

    @SerializedName("long_pic_button_text")
    public final String LIZJ;

    @SerializedName("right_button_icon")
    public final String LIZLLL;

    @SerializedName("right_button_badges")
    public final String LJ;

    @SerializedName("desktop_config")
    public final List<C1104020ej7> LJFF;

    @SerializedName("start_time")
    public final Long LJI;

    @SerializedName("end_time")
    public final Long LJII;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJIIIIZZ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LJIIIZ;

    @SerializedName("center_reward_number")
    public final String LJIIJ;

    @SerializedName("guide_pic")
    public final String LJIIJJI;

    @SerializedName("reward_type")
    public final Integer LJIIL;

    @SerializedName("install_data")
    public final String LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1110640etn)) {
            return false;
        }
        C1110640etn c1110640etn = (C1110640etn) obj;
        return Intrinsics.areEqual(this.LIZ, c1110640etn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1110640etn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1110640etn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1110640etn.LIZLLL) && Intrinsics.areEqual(this.LJ, c1110640etn.LJ) && Intrinsics.areEqual(this.LJFF, c1110640etn.LJFF) && Intrinsics.areEqual(this.LJI, c1110640etn.LJI) && Intrinsics.areEqual(this.LJII, c1110640etn.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1110640etn.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1110640etn.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1110640etn.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1110640etn.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1110640etn.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1110640etn.LJIILIIL);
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
        List<C1104020ej7> list = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.LJI;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (num == null ? 0 : num.hashCode())) * 31;
        String str10 = this.LJIILIIL;
        return iHashCode13 + (str10 != null ? str10.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LJIIJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LJIIIZ;
    }

    public final List<C1104020ej7> LIZLLL() {
        return this.LJFF;
    }

    public final Long LJ() {
        return this.LJII;
    }

    public final String LJFF() {
        return this.LJIIJJI;
    }

    public final String LJI() {
        return this.LJIILIIL;
    }

    public final String LJII() {
        return this.LIZJ;
    }

    public final Integer LJIIIIZZ() {
        return this.LJIIL;
    }

    public final String LJIIIZ() {
        return this.LJ;
    }

    public final String LJIIJ() {
        return this.LIZLLL;
    }

    public final String LJIIJJI() {
        return this.LIZIZ;
    }

    public final Long LJIIL() {
        return this.LJI;
    }

    public final String LJIILIIL() {
        return this.LJIIIIZZ;
    }

    public C1110640etn() {
        this("ug_incentive", "", "", "", "", null, -1L, -1L, "", "", "", "", 0, null);
    }

    public final String toString() {
        return "WidgetIncentiveData(channel=" + this.LIZ + ", rightButtonText=" + this.LIZIZ + ", longPicButtonText=" + this.LIZJ + ", rightButtonIcon=" + this.LIZLLL + ", rightButtonBadges=" + this.LJ + ", desktopConfigs=" + this.LJFF + ", startTime=" + this.LJI + ", endTime=" + this.LJII + ", centerRewardNumber=" + this.LJIIJ + ", guidePic=" + this.LJIIJJI + ", rewardType=" + this.LJIIL + ", installData=" + this.LJIILIIL + ')';
    }

    public C1110640etn(String str, String str2, String str3, String str4, String str5, List<C1104020ej7> list, Long l, Long l2, String str6, String str7, String str8, String str9, Integer num, String str10) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = list;
        this.LJI = l;
        this.LJII = l2;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
        this.LJIIJ = str8;
        this.LJIIJJI = str9;
        this.LJIIL = num;
        this.LJIILIIL = str10;
    }
}
