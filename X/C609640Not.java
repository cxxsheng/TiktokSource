package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.AuthorReputationDTO;
import com.bytedance.android.ec.window.base.common.floatelement.WindowCartEntryConfig;
import com.bytedance.android.ec.window.base.shop.WindowFansClubInfo;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Not, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609640Not {

    @SerializedName("search_hint")
    public final String LIZ;

    @SerializedName("window_guide_text")
    public final String LIZIZ;

    @SerializedName("reputation")
    public final AuthorReputationDTO LIZJ;

    @SerializedName("cart_entry_info")
    public WindowCartEntryConfig LIZLLL;

    @SerializedName("order_url")
    public final String LJ;

    @SerializedName("window_guide_display")
    public Boolean LJFF;

    @SerializedName("live_info")
    public final C601050Nb2 LJI;

    @SerializedName("cover_url")
    public final ECUrlModel LJII;

    @SerializedName("cover_background_rgb")
    public final String LJIIIIZZ;

    @SerializedName("avatar_medium_background_rgb")
    public final String LJIIIZ;

    @SerializedName("follow_status")
    public Integer LJIIJ;

    @SerializedName("nick_name")
    public final String LJIIJJI;

    @SerializedName("nick_name_suffix")
    public final String LJIIL;

    @SerializedName("avatar_medium")
    public final ECUrlModel LJIILIIL;

    @SerializedName("fans_club_info")
    public final WindowFansClubInfo LJIILJJIL;

    @SerializedName("detail_url")
    public final String LJIILL;

    @SerializedName("window_show_follow_button")
    public final Boolean LJIILLIIL;

    @SerializedName("im_entry")
    public final C0A9C LJIIZILJ;

    @SerializedName("extra_params")
    public final Map<String, String> LJIJ;

    @SerializedName("event_handler_lynx_url")
    public final String LJIJI;

    @SerializedName("split_config")
    public final Map<String, List<String>> LJIJJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C609640Not)) {
            return false;
        }
        C609640Not c609640Not = (C609640Not) obj;
        return Intrinsics.areEqual(this.LIZ, c609640Not.LIZ) && Intrinsics.areEqual(this.LIZIZ, c609640Not.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c609640Not.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c609640Not.LIZLLL) && Intrinsics.areEqual(this.LJ, c609640Not.LJ) && Intrinsics.areEqual(this.LJFF, c609640Not.LJFF) && Intrinsics.areEqual(this.LJI, c609640Not.LJI) && Intrinsics.areEqual(this.LJII, c609640Not.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c609640Not.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c609640Not.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c609640Not.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c609640Not.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c609640Not.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c609640Not.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c609640Not.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c609640Not.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c609640Not.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c609640Not.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c609640Not.LJIJ) && Intrinsics.areEqual(this.LJIJI, c609640Not.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c609640Not.LJIJJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        AuthorReputationDTO authorReputationDTO = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (authorReputationDTO == null ? 0 : authorReputationDTO.hashCode())) * 31;
        WindowCartEntryConfig windowCartEntryConfig = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (windowCartEntryConfig == null ? 0 : windowCartEntryConfig.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        C601050Nb2 c601050Nb2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (c601050Nb2 == null ? 0 : c601050Nb2.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LJII;
        int iHashCode8 = (iHashCode7 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        WindowFansClubInfo windowFansClubInfo = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (windowFansClubInfo == null ? 0 : windowFansClubInfo.hashCode())) * 31;
        String str8 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Boolean bool2 = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        C0A9C c0a9c = this.LJIIZILJ;
        int iHashCode18 = (iHashCode17 + (c0a9c == null ? 0 : c0a9c.hashCode())) * 31;
        Map<String, String> map = this.LJIJ;
        int iHashCode19 = (iHashCode18 + (map == null ? 0 : map.hashCode())) * 31;
        String str9 = this.LJIJI;
        int iHashCode20 = (iHashCode19 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Map<String, List<String>> map2 = this.LJIJJ;
        return iHashCode20 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        return "WindowHeaderOtherInfoDTO(searchHint=" + this.LIZ + ", shopGuideText=" + this.LIZIZ + ", reputation=" + this.LIZJ + ", cartEntryConfig=" + this.LIZLLL + ", orderUrl=" + this.LJ + ", shopGuideDisplay=" + this.LJFF + ", liveInfo=" + this.LJI + ", backgroundImg=" + this.LJII + ", coverBackgroundRgb=" + this.LJIIIIZZ + ", userAvatarMediumBackgroundRgbId=" + this.LJIIIZ + ", followStatus=" + this.LJIIJ + ", nickName=" + this.LJIIJJI + ", nickNameSuffix=" + this.LJIIL + ", avatarMedium=" + this.LJIILIIL + ", fansClubInfo=" + this.LJIILJJIL + ", windowDetailUrl=" + this.LJIILL + ", showFollow=" + this.LJIILLIIL + ", imEntry=" + this.LJIIZILJ + ", extraParams=" + this.LJIJ + ", eventHandlerLynxUrl=" + this.LJIJI + ", windowSplitControl=" + this.LJIJJ + ')';
    }

    public final ECUrlModel LIZ() {
        return this.LJIILIIL;
    }

    public final ECUrlModel LIZIZ() {
        return this.LJII;
    }

    public final WindowCartEntryConfig LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final Map<String, String> LJ() {
        return this.LJIJ;
    }

    public final WindowFansClubInfo LJFF() {
        return this.LJIILJJIL;
    }

    public final Integer LJI() {
        return this.LJIIJ;
    }

    public final C0A9C LJII() {
        return this.LJIIZILJ;
    }

    public final C601050Nb2 LJIIIIZZ() {
        return this.LJI;
    }

    public final String LJIIIZ() {
        return this.LJIIJJI;
    }

    public final String LJIIJ() {
        return this.LJIIL;
    }

    public final String LJIIJJI() {
        return this.LJ;
    }

    public final AuthorReputationDTO LJIIL() {
        return this.LIZJ;
    }

    public final Boolean LJIILIIL() {
        return this.LJFF;
    }

    public final String LJIILJJIL() {
        return this.LIZIZ;
    }

    public final Boolean LJIILL() {
        return this.LJIILLIIL;
    }

    public final String LJIILLIIL() {
        return this.LJIIIZ;
    }

    public final String LJIIZILJ() {
        return this.LJIILL;
    }

    public final Map<String, List<String>> LJIJ() {
        return this.LJIJJ;
    }

    public C609640Not() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C609640Not(String str, String str2, AuthorReputationDTO authorReputationDTO, WindowCartEntryConfig windowCartEntryConfig, String str3, Boolean bool, C601050Nb2 c601050Nb2, ECUrlModel eCUrlModel, String str4, String str5, Integer num, String str6, String str7, ECUrlModel eCUrlModel2, WindowFansClubInfo windowFansClubInfo, String str8, Boolean bool2, C0A9C c0a9c, Map<String, String> map, String str9, Map<String, ? extends List<String>> map2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = authorReputationDTO;
        this.LIZLLL = windowCartEntryConfig;
        this.LJ = str3;
        this.LJFF = bool;
        this.LJI = c601050Nb2;
        this.LJII = eCUrlModel;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = str5;
        this.LJIIJ = num;
        this.LJIIJJI = str6;
        this.LJIIL = str7;
        this.LJIILIIL = eCUrlModel2;
        this.LJIILJJIL = windowFansClubInfo;
        this.LJIILL = str8;
        this.LJIILLIIL = bool2;
        this.LJIIZILJ = c0a9c;
        this.LJIJ = map;
        this.LJIJI = str9;
        this.LJIJJ = map2;
    }
}
