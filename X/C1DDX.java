package X;

import O.O;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DDX, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DDX {

    @SerializedName("effect_panel_title")
    public final String LIZ;

    @SerializedName("msg_card_social_effect_button_name")
    public final String LIZIZ;

    @SerializedName("msg_card_co_regen_can_shoot")
    public final boolean LIZJ;

    @SerializedName("msg_card_social_effect_co_button_name")
    public final String LIZLLL;

    @SerializedName("panel_button_name")
    public final String LJ;

    @SerializedName("wait_co_shoot_text")
    public final String LJFF;

    @SerializedName("effect_list_cache_time")
    public final long LJI;

    @SerializedName("category_private")
    public final String LJII;

    @SerializedName("category_name_private")
    public final String LJIIIIZZ;

    @SerializedName("category_group")
    public final String LJIIIZ;

    @SerializedName("category_name_group")
    public final String LJIIJ;

    @SerializedName("panel_name")
    public final String LJIIJJI;

    @SerializedName("pet_id")
    public final String LJIIL;

    @SerializedName("enable_video_cover")
    public final boolean LJIILIIL;

    @SerializedName("camera_interface_over_time_seconds")
    public final long LJIILJJIL;

    @SerializedName("video_download_use_cache_file")
    public final boolean LJIILL;

    @SerializedName("pic_download_use_cache_file")
    public final boolean LJIILLIIL;

    @SerializedName("force_close_social_effect_ui")
    public final int LJIIZILJ;

    @SerializedName("force_close_wait_coll_ui")
    public final boolean LJIJ;

    @SerializedName("max_record_duration")
    public final int LJIJI;

    @SerializedName("recently_section_title")
    public final String LJIJJ;

    @SerializedName("recommend_section_title")
    public final String LJIJJLI;

    @SerializedName("show_label_content")
    public final boolean LJIL;

    @SerializedName("max_label_avatar_cnt")
    public final int LJJ;

    @SerializedName("max_label_user_cnt")
    public final int LJJI;

    @SerializedName("label_content")
    public final String LJJIFFI;

    @SerializedName("play_title")
    public final String LJJII;

    @SerializedName("first_screen_cnt")
    public final int LJJIII;

    @SerializedName("effect_game_use_cache")
    public final boolean LJJIIJ;

    @SerializedName("effect_panel_ratio")
    public final float LJJIIJZLJL;

    @SerializedName("max_parse_color_cnt")
    public final int LJJIIZ;

    @SerializedName("cache_data_version")
    public final int LJJIIZI;

    @SerializedName("error_mock_code")
    public final int LJJIJ;

    @SerializedName("use_mock_data")
    public final boolean LJJIJIIJI;

    @SerializedName("brightness_scale")
    public final float LJJIJIIJIL;

    @SerializedName("exp_coef")
    public final float LJJIJIL;

    @SerializedName("default_sdk_version")
    public final String LJJIJL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1DDX)) {
            return false;
        }
        C1DDX c1ddx = (C1DDX) obj;
        return Intrinsics.areEqual(this.LIZ, c1ddx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1ddx.LIZIZ) && this.LIZJ == c1ddx.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1ddx.LIZLLL) && Intrinsics.areEqual(this.LJ, c1ddx.LJ) && Intrinsics.areEqual(this.LJFF, c1ddx.LJFF) && this.LJI == c1ddx.LJI && Intrinsics.areEqual(this.LJII, c1ddx.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1ddx.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1ddx.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1ddx.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1ddx.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1ddx.LJIIL) && this.LJIILIIL == c1ddx.LJIILIIL && this.LJIILJJIL == c1ddx.LJIILJJIL && this.LJIILL == c1ddx.LJIILL && this.LJIILLIIL == c1ddx.LJIILLIIL && this.LJIIZILJ == c1ddx.LJIIZILJ && this.LJIJ == c1ddx.LJIJ && this.LJIJI == c1ddx.LJIJI && Intrinsics.areEqual(this.LJIJJ, c1ddx.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c1ddx.LJIJJLI) && this.LJIL == c1ddx.LJIL && this.LJJ == c1ddx.LJJ && this.LJJI == c1ddx.LJJI && Intrinsics.areEqual(this.LJJIFFI, c1ddx.LJJIFFI) && Intrinsics.areEqual(this.LJJII, c1ddx.LJJII) && this.LJJIII == c1ddx.LJJIII && this.LJJIIJ == c1ddx.LJJIIJ && Float.compare(this.LJJIIJZLJL, c1ddx.LJJIIJZLJL) == 0 && this.LJJIIZ == c1ddx.LJJIIZ && this.LJJIIZI == c1ddx.LJJIIZI && this.LJJIJ == c1ddx.LJJIJ && this.LJJIJIIJI == c1ddx.LJJIJIIJI && Float.compare(this.LJJIJIIJIL, c1ddx.LJJIJIIJIL) == 0 && Float.compare(this.LJJIJIL, c1ddx.LJJIJIL) == 0 && Intrinsics.areEqual(this.LJJIJL, c1ddx.LJJIJL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode5 = str5 == null ? 0 : str5.hashCode();
        long j = this.LJI;
        int i = (((iHashCode4 + iHashCode5) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str6 = this.LJII;
        int iHashCode6 = (i + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIJJI;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIIL;
        int iHashCode11 = (iHashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
        int i2 = this.LJIILIIL ? 1231 : 1237;
        long j2 = this.LJIILJJIL;
        return ((((((((((((((((((((((((((((((((((((((((((((((iHashCode11 + i2) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.LJIILL ? 1231 : 1237)) * 31) + (this.LJIILLIIL ? 1231 : 1237)) * 31) + this.LJIIZILJ) * 31) + (this.LJIJ ? 1231 : 1237)) * 31) + this.LJIJI) * 31) + this.LJIJJ.hashCode()) * 31) + this.LJIJJLI.hashCode()) * 31) + (this.LJIL ? 1231 : 1237)) * 31) + this.LJJ) * 31) + this.LJJI) * 31) + this.LJJIFFI.hashCode()) * 31) + this.LJJII.hashCode()) * 31) + this.LJJIII) * 31) + (this.LJJIIJ ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJJIIJZLJL)) * 31) + this.LJJIIZ) * 31) + this.LJJIIZI) * 31) + this.LJJIJ) * 31) + (this.LJJIJIIJI ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJJIJIIJIL)) * 31) + Float.floatToIntBits(this.LJJIJIL)) * 31) + this.LJJIJL.hashCode();
    }

    public final String toString() {
        return O.C("ImSocialEffectConfig(effectListPanelTitle=", this.LIZ, ", msgCardButtonName=", this.LIZIZ, ", msgCardCoRegenCanShoot=", Boolean.valueOf(this.LIZJ), ", msgCardCoButtonName=", this.LIZLLL, ", panelButtonName=", this.LJ, ", waitCoShootText=", this.LJFF, ", effectListCacheTime=", Long.valueOf(this.LJI), ", categoryPrivate=", this.LJII, ", categoryNamePrivate=", this.LJIIIIZZ, ", categoryGroup=", this.LJIIIZ, ", categoryNameGroup=", this.LJIIJ, ", customPanelName=", this.LJIIJJI, ", petId=", this.LJIIL, ", enableVideoCover=", Boolean.valueOf(this.LJIILIIL), ", cameraInterfaceOverTimeSeconds=", Long.valueOf(this.LJIILJJIL), ", videoDownloadUseCacheFile=", Boolean.valueOf(this.LJIILL), ", pictureDownloadUseCacheFile=", Boolean.valueOf(this.LJIILLIIL), ", forceCloseSocialEffectUi=", Integer.valueOf(this.LJIIZILJ), ", forceCloseWaitCollUi=", Boolean.valueOf(this.LJIJ), ", maxRecordDuration=", Integer.valueOf(this.LJIJI), ", recentPlayedTitle=", this.LJIJJ, ", recommendEffectsTitle=", this.LJIJJLI, ", showLabelContent=", Boolean.valueOf(this.LJIL), ", maxLabelAvatarCnt=", Integer.valueOf(this.LJJ), ", maxLabelUserCnt=", Integer.valueOf(this.LJJI), ", labelContent=", this.LJJIFFI, ", playTitle=", this.LJJII, ", firstScreenCnt=", Integer.valueOf(this.LJJIII), ", effectGameUseCache=", Boolean.valueOf(this.LJJIIJ), ", effectPanelRatio=", Float.valueOf(this.LJJIIJZLJL), ", maxParseColorCnt=", Integer.valueOf(this.LJJIIZ), ", cacheDataVersion=", Integer.valueOf(this.LJJIIZI), ", errorMockCode=", Integer.valueOf(this.LJJIJ), ", useMockData=", Boolean.valueOf(this.LJJIJIIJI), ", brightnessScale=", Float.valueOf(this.LJJIJIIJIL), ", expCoef=", Float.valueOf(this.LJJIJIL), ", defaultSdkVersion=", this.LJJIJL, ')');
    }

    public final float LIZ() {
        return this.LJJIJIIJIL;
    }

    public final int LIZIZ() {
        return this.LJJIIZI;
    }

    public final long LIZJ() {
        return this.LJIILJJIL;
    }

    public final String LIZLLL() {
        return this.LJIIIZ;
    }

    public final String LJ() {
        return this.LJIIJ;
    }

    public final String LJFF() {
        return this.LJIIIIZZ;
    }

    public final String LJI() {
        return this.LJII;
    }

    public final String LJII() {
        return this.LJIIJJI;
    }

    public final String LJIIIIZZ() {
        return this.LJJIJL;
    }

    public final boolean LJIIIZ() {
        return this.LJJIIJ;
    }

    public final long LJIIJ() {
        return this.LJI;
    }

    public final String LJIIJJI() {
        return this.LIZ;
    }

    public final float LJIIL() {
        return this.LJJIIJZLJL;
    }

    public final boolean LJIILIIL() {
        return this.LJIILIIL;
    }

    public final int LJIILJJIL() {
        return this.LJJIJ;
    }

    public final float LJIILL() {
        return this.LJJIJIL;
    }

    public final int LJIILLIIL() {
        return this.LJJIII;
    }

    public final boolean LJIIZILJ() {
        return this.LJIJ;
    }

    public final String LJIJ() {
        return this.LJJIFFI;
    }

    public final int LJIJI() {
        return this.LJJ;
    }

    public final int LJIJJ() {
        return this.LJJI;
    }

    public final int LJIJJLI() {
        return this.LJIJI;
    }

    public final String LJIL() {
        return this.LIZIZ;
    }

    public final String LJJ() {
        return this.LIZLLL;
    }

    public final boolean LJJI() {
        return this.LIZJ;
    }

    public final String LJJIFFI() {
        return this.LJ;
    }

    public final String LJJII() {
        return this.LJIIL;
    }

    public final String LJJIII() {
        return this.LJJII;
    }

    public final String LJJIIJ() {
        return this.LJIJJ;
    }

    public final String LJJIIJZLJL() {
        return this.LJIJJLI;
    }

    public final boolean LJJIIZ() {
        return this.LJIL;
    }

    public final boolean LJJIIZI() {
        return this.LJJIJIIJI;
    }

    public final String LJJIJ() {
        return this.LJFF;
    }

    public final boolean LJJIJIIJIL() {
        if (this.LJIIZILJ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJJIJIIJI() {
        if (this.LJIIZILJ == 2) {
            return true;
        }
        return false;
    }

    public C1DDX() {
        this("和朋友玩特效", "玩一玩", true, "合拍", "玩一玩", "待合拍", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, "im_private", "私聊", "im_group", "群聊", "im_effect", "101", true, 5L, true, true, 0, false, 60, "最近玩过", "精选特效", true, 3, 99, "位朋友玩过", "立即玩", 6, true, 0.9f, 100, 22, -123321, true, 0.8f, 1.76f, "99.9.9");
    }

    public C1DDX(String str, String str2, boolean z, String str3, String str4, String str5, long j, String str6, String str7, String str8, String str9, String str10, String str11, boolean z2, long j2, boolean z3, boolean z4, int i, boolean z5, int i2, String recentPlayedTitle, String recommendEffectsTitle, boolean z6, int i3, int i4, String labelContent, String playTitle, int i5, boolean z7, float f, int i6, int i7, int i8, boolean z8, float f2, float f3, String defaultSdkVersion) {
        Intrinsics.checkNotNullParameter(recentPlayedTitle, "recentPlayedTitle");
        Intrinsics.checkNotNullParameter(recommendEffectsTitle, "recommendEffectsTitle");
        Intrinsics.checkNotNullParameter(labelContent, "labelContent");
        Intrinsics.checkNotNullParameter(playTitle, "playTitle");
        Intrinsics.checkNotNullParameter(defaultSdkVersion, "defaultSdkVersion");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = j;
        this.LJII = str6;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = str8;
        this.LJIIJ = str9;
        this.LJIIJJI = str10;
        this.LJIIL = str11;
        this.LJIILIIL = z2;
        this.LJIILJJIL = j2;
        this.LJIILL = z3;
        this.LJIILLIIL = z4;
        this.LJIIZILJ = i;
        this.LJIJ = z5;
        this.LJIJI = i2;
        this.LJIJJ = recentPlayedTitle;
        this.LJIJJLI = recommendEffectsTitle;
        this.LJIL = z6;
        this.LJJ = i3;
        this.LJJI = i4;
        this.LJJIFFI = labelContent;
        this.LJJII = playTitle;
        this.LJJIII = i5;
        this.LJJIIJ = z7;
        this.LJJIIJZLJL = f;
        this.LJJIIZ = i6;
        this.LJJIIZI = i7;
        this.LJJIJ = i8;
        this.LJJIJIIJI = z8;
        this.LJJIJIIJIL = f2;
        this.LJJIJIL = f3;
        this.LJJIJL = defaultSdkVersion;
    }
}
