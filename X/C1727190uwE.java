package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPublishConfigSetting;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uwE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1727190uwE {

    @SerializedName("long_press_entrance_name")
    public final String LIZ;

    @SerializedName("multi_select_entrance_name")
    public final String LIZIZ;

    @SerializedName("bottom_publish_entrance_name")
    public final String LIZJ;

    @SerializedName("max_select_count")
    public final Integer LIZLLL;

    @SerializedName("max_select_count_toast")
    public final String LJ;

    @SerializedName("msg_date_filter")
    public final Long LJFF;

    @SerializedName("msg_date_filter_toast")
    public final String LJI;

    @SerializedName("feed_entrance_text")
    public final String LJII;

    @SerializedName("publish_preview_tip")
    public final String LJIIIIZZ;

    @SerializedName("android_first_loading_time")
    public final long LJIIIZ;

    @SerializedName("android_avatar_blur_radius")
    public final int LJIIJ;

    @SerializedName("effect_id")
    public final String LJIIJJI;

    @SerializedName("video_config")
    public final C1727120uw7 LJIIL;

    @SerializedName("feed_entrance_bg")
    public final String LJIILIIL;

    @SerializedName("ui_info")
    public final Map<String, C1226020htt> LJIILJJIL;

    @SerializedName("max_image_size_toast")
    public final String LJIILL;

    @SerializedName("self_seen_msg_tip")
    public final String LJIILLIIL;

    @SerializedName("test_config")
    public final C1719090ujA LJIIZILJ;

    @SerializedName("white_msg")
    public final Map<String, List<Integer>> LJIJ;

    @SerializedName("white_ref_msg")
    public final Map<String, List<Integer>> LJIJI;

    @SerializedName("blur_avatar_exclude_msg")
    public final Map<String, List<Integer>> LJIJJ;

    @SerializedName("hide_name_exclude_msg")
    public final Map<String, List<Integer>> LJIJJLI;

    @SerializedName("disable_change_video_adapt")
    public final boolean LJIL;

    @SerializedName("feed_event_type_black_list")
    public final List<String> LJJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1727190uwE)) {
            return false;
        }
        C1727190uwE c1727190uwE = (C1727190uwE) obj;
        return Intrinsics.areEqual(this.LIZ, c1727190uwE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1727190uwE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1727190uwE.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1727190uwE.LIZLLL) && Intrinsics.areEqual(this.LJ, c1727190uwE.LJ) && Intrinsics.areEqual(this.LJFF, c1727190uwE.LJFF) && Intrinsics.areEqual(this.LJI, c1727190uwE.LJI) && Intrinsics.areEqual(this.LJII, c1727190uwE.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1727190uwE.LJIIIIZZ) && this.LJIIIZ == c1727190uwE.LJIIIZ && this.LJIIJ == c1727190uwE.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1727190uwE.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1727190uwE.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1727190uwE.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1727190uwE.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1727190uwE.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1727190uwE.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c1727190uwE.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1727190uwE.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1727190uwE.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c1727190uwE.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c1727190uwE.LJIJJLI) && this.LJIL == c1727190uwE.LJIL && Intrinsics.areEqual(this.LJJ, c1727190uwE.LJJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.LJFF;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        int iHashCode9 = str7 == null ? 0 : str7.hashCode();
        long j = this.LJIIIZ;
        int iHashCode10 = (((((((iHashCode8 + iHashCode9) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LJIIJ) * 31) + this.LJIIJJI.hashCode()) * 31;
        C1727120uw7 c1727120uw7 = this.LJIIL;
        int iHashCode11 = (((iHashCode10 + (c1727120uw7 == null ? 0 : c1727120uw7.hashCode())) * 31) + this.LJIILIIL.hashCode()) * 31;
        Map<String, C1226020htt> map = this.LJIILJJIL;
        int iHashCode12 = (((((iHashCode11 + (map == null ? 0 : map.hashCode())) * 31) + this.LJIILL.hashCode()) * 31) + this.LJIILLIIL.hashCode()) * 31;
        C1719090ujA c1719090ujA = this.LJIIZILJ;
        int iHashCode13 = (iHashCode12 + (c1719090ujA == null ? 0 : c1719090ujA.hashCode())) * 31;
        Map<String, List<Integer>> map2 = this.LJIJ;
        int iHashCode14 = (iHashCode13 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, List<Integer>> map3 = this.LJIJI;
        int iHashCode15 = (iHashCode14 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, List<Integer>> map4 = this.LJIJJ;
        int iHashCode16 = (iHashCode15 + (map4 == null ? 0 : map4.hashCode())) * 31;
        Map<String, List<Integer>> map5 = this.LJIJJLI;
        int iHashCode17 = (((iHashCode16 + (map5 == null ? 0 : map5.hashCode())) * 31) + (this.LJIL ? 1231 : 1237)) * 31;
        List<String> list = this.LJJ;
        return iHashCode17 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "ImMsgPublishConfig(longClickEntranceName=" + this.LIZ + ", multiSelectEntranceName=" + this.LIZIZ + ", bottomPublishEntranceName=" + this.LIZJ + ", maxSelectCount=" + this.LIZLLL + ", maxSelectCountToast=" + this.LJ + ", msgDateFilter=" + this.LJFF + ", msgDateFilterToast=" + this.LJI + ", feedEntranceText=" + this.LJII + ", publishPreviewTip=" + this.LJIIIIZZ + ", firstLoadingTime=" + this.LJIIIZ + ", avatarBlurRadius=" + this.LJIIJ + ", effectId=" + this.LJIIJJI + ", videoConfig=" + this.LJIIL + ", feedEntranceBg=" + this.LJIILIIL + ", uiInfo=" + this.LJIILJJIL + ", maxImageSizeToast=" + this.LJIILL + ", selfSeenMsgTip=" + this.LJIILLIIL + ", testConfig=" + this.LJIIZILJ + ", whiteMsg=" + this.LJIJ + ", whiteRefMsg=" + this.LJIJI + ", blurAvatarBlackMsg=" + this.LJIJJ + ", hideNameExcludeMsg=" + this.LJIJJLI + ", disableChangeVideoAdapt=" + this.LJIL + ", blackList=" + this.LJJ + ')';
    }

    public final int LIZ() {
        return this.LJIIJ;
    }

    public final List<String> LIZIZ() {
        return this.LJJ;
    }

    public final Map<String, List<Integer>> LIZJ() {
        return this.LJIJJ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LJIL;
    }

    public final String LJFF() {
        return this.LJIIJJI;
    }

    public final String LJI() {
        return this.LJIILIIL;
    }

    public final String LJII() {
        return this.LJII;
    }

    public final long LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final Map<String, List<Integer>> LJIIIZ() {
        return this.LJIJJLI;
    }

    public final String LJIIJ() {
        return this.LIZ;
    }

    public final String LJIIJJI() {
        return this.LJIILL;
    }

    public final Integer LJIIL() {
        return this.LIZLLL;
    }

    public final String LJIILIIL() {
        return this.LJ;
    }

    public final Long LJIILJJIL() {
        return this.LJFF;
    }

    public final String LJIILL() {
        return this.LJI;
    }

    public final String LJIILLIIL() {
        return this.LIZIZ;
    }

    public final String LJIIZILJ() {
        return this.LJIIIIZZ;
    }

    public final String LJIJ() {
        return this.LJIILLIIL;
    }

    public final C1719090ujA LJIJI() {
        return this.LJIIZILJ;
    }

    public final Map<String, C1226020htt> LJIJJ() {
        return this.LJIILJJIL;
    }

    public final C1727120uw7 LJIJJLI() {
        return this.LJIIL;
    }

    public final Map<String, List<Integer>> LJIL() {
        return this.LJIJ;
    }

    public final Map<String, List<Integer>> LJJ() {
        return this.LJIJI;
    }

    public C1727190uwE() {
        this("发作品", "发作品", "发作品", 20, "已选消息条数大于20，无法发布作品", null, null, "点击进群", "为保护隐私，将不显示完整头像昵称", 500L, 4, "117442826", new C1727120uw7(30, 1048576, 1.7777778f, 11000), "#4D262626", IMMsgPublishConfigSetting.LIZ, "所选消息过长无法发作品", "该条消息暂无法展示", new C1719090ujA(false), null, null, null, null, false, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1727190uwE(String str, String str2, String str3, Integer num, String str4, Long l, String str5, String str6, String str7, long j, int i, String effectId, C1727120uw7 c1727120uw7, String feedEntranceBg, Map<String, C1226020htt> map, String maxImageSizeToast, String selfSeenMsgTip, C1719090ujA c1719090ujA, Map<String, ? extends List<Integer>> map2, Map<String, ? extends List<Integer>> map3, Map<String, ? extends List<Integer>> map4, Map<String, ? extends List<Integer>> map5, boolean z, List<String> list) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(feedEntranceBg, "feedEntranceBg");
        Intrinsics.checkNotNullParameter(maxImageSizeToast, "maxImageSizeToast");
        Intrinsics.checkNotNullParameter(selfSeenMsgTip, "selfSeenMsgTip");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
        this.LJ = str4;
        this.LJFF = l;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = j;
        this.LJIIJ = i;
        this.LJIIJJI = effectId;
        this.LJIIL = c1727120uw7;
        this.LJIILIIL = feedEntranceBg;
        this.LJIILJJIL = map;
        this.LJIILL = maxImageSizeToast;
        this.LJIILLIIL = selfSeenMsgTip;
        this.LJIIZILJ = c1719090ujA;
        this.LJIJ = map2;
        this.LJIJI = map3;
        this.LJIJJ = map4;
        this.LJIJJLI = map5;
        this.LJIL = z;
        this.LJJ = list;
    }
}
