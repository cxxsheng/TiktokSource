package X;

import com.bytedance.android.live.broadcastgame.api.model.FloatEntranceStyle;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o6B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1464280o6B {

    @SerializedName("game_type")
    public final int LIZ;

    @SerializedName("game_id")
    public final long LIZIZ;

    @SerializedName("game_name")
    public final String LIZJ;

    @SerializedName("open_type")
    public final String LIZLLL;

    @SerializedName("support_players")
    public final int LJ;

    @SerializedName("orientation")
    public final int LJFF;

    @SerializedName("need_game_desc")
    public final boolean LJI;

    @SerializedName("game_description_snippet")
    public final String LJII;

    @SerializedName("game_cover")
    public final String LJIIIIZZ;

    @SerializedName("game_video")
    public final String LJIIIZ;

    @SerializedName("game_package")
    public final String LJIIJ;

    @SerializedName("autodownload")
    public final boolean LJIIJJI;

    @SerializedName("loading_time")
    public final int LJIIL;

    @SerializedName("loading_text")
    public final String LJIILIIL;

    @SerializedName("ab_param_key")
    public final String LJIILJJIL;

    @SerializedName("url_prefix")
    public final List<String> LJIILL;

    @SerializedName("RepelPanel")
    public final int LJIILLIIL;

    @SerializedName("support_live_scene")
    public final List<Integer> LJIIZILJ;

    @SerializedName("support_chatroom_type")
    public final List<Integer> LJIJ;

    @SerializedName("support_live_mode")
    public final List<Integer> LJIJI;

    @SerializedName("support_live_role")
    public final int LJIJJ;

    @SerializedName("support_live_role_v2")
    public final List<Integer> LJIJJLI;

    @SerializedName("support_pk_end_cover")
    public final String LJIL;

    @SerializedName("audience_show_loading")
    public final boolean LJJ;

    @SerializedName("audience_loading_text")
    public final String LJJI;

    @SerializedName("need_show_rematch_entrance")
    public final boolean LJJIFFI;

    @SerializedName("need_local_mix_stream")
    public final boolean LJJII;

    @SerializedName("hide_user_entrance")
    public final boolean LJJIII;

    @SerializedName("bubble_config")
    public final C1462270o2w LJJIIJ;

    @SerializedName("breathing_light_config")
    public final C1462280o2x LJJIIJZLJL;

    @SerializedName("red_dot_config")
    public final C1462290o2y LJJIIZ;

    @SerializedName("game_identifier")
    public String LJJIIZI;

    @SerializedName("effect_id")
    public final long LJJIJ;

    @SerializedName("guide_name")
    public final String LJJIJIIJI;

    @SerializedName("guide_show_count")
    public final int LJJIJIIJIL;

    @SerializedName("loadgame_when_guide")
    public final boolean LJJIJIL;

    @SerializedName("need_beat")
    public final boolean LJJIJL;

    @SerializedName("need_bgmusic")
    public final boolean LJJIJLIJ;

    @SerializedName("support_mode")
    public final int LJJIL;

    @SerializedName("support_effect_mix_stream")
    public final boolean LJJIZ;

    @SerializedName("wtimor_game_ttid")
    public final long LJJJ;

    @SerializedName("wtimor_game_id")
    public final String LJJJI;

    @SerializedName("loading_bg_url")
    public final String LJJJIL;

    @SerializedName("wtimor_game_matching_players")
    public final int LJJJJ;

    @SerializedName("wtimor_game_type")
    public final int LJJJJI;

    @SerializedName("wtimor_game_repel_panel")
    public final int LJJJJIZL;

    @SerializedName("wtimor_game_window_threshold")
    public final float LJJJJJ;

    @SerializedName("wtimor_delete_start_request")
    public final boolean LJJJJJL;

    @SerializedName("to_audience_game_start_channel")
    public final long LJJJJL;

    @SerializedName("show_anchor_float_entrance")
    public final boolean LJJJJLI;

    @SerializedName("show_audience_float_entrance")
    public final boolean LJJJJLL;

    @SerializedName("allow_auto_show_anchor_panel")
    public final boolean LJJJJZ;

    @SerializedName("allow_auto_show_audience_panel")
    public final boolean LJJJJZI;

    @SerializedName("anchor_panel_limit_frequency")
    public final int LJJJLIIL;

    @SerializedName("audience_panel_limit_frequency")
    public final int LJJJLL;

    @SerializedName("allow_panel_transparency")
    public final boolean LJJJLZIJ;

    @SerializedName("float_entrance_style")
    public final FloatEntranceStyle LJJJZ;

    @SerializedName("lynx_channel")
    public final String LJJL;

    @SerializedName("effect_channel")
    public final String LJJLI;

    @SerializedName("anchor_effect_resource_url")
    public final String LJJLIIIIJ;

    @SerializedName("audience_effect_resource_url")
    public final String LJJLIIIJ;

    @SerializedName("effect_resource_version")
    public final String LJJLIIIJILLIZJL;

    @SerializedName("lynx_resource_business_version")
    public final String LJJLIIIJJI;

    @SerializedName("anchor_lynx_resource_url")
    public final String LJJLIIIJJIZ;

    @SerializedName("audience_lynx_resource_url")
    public final String LJJLIIIJL;

    @SerializedName("min_support_version")
    public final C01NL LJJLIIIJLJLI;

    @SerializedName("lynx_fallback_url")
    public final AnonymousClass0298 LJJLIIIJLLLLLLLZ;

    @SerializedName("resource_access_key")
    public final String LJJLIIJ;

    @SerializedName("float_entrance_channel")
    public final String LJJLIL;

    @SerializedName("schema")
    public final String LJJLJ;

    @SerializedName("game_dynamic_prefab_resource")
    public final HashMap<String, String> LJJLJLI;

    @SerializedName("use_sz_live_game_framework")
    public final int LJJLL;

    @SerializedName("link_mic_tag_images")
    public final HashMap<String, String> LJJZ;

    @SerializedName("interact_game_title")
    public final String LJJZZI;

    @SerializedName("interact_game_image")
    public final String LJJZZIII;

    @SerializedName("inner_game")
    public final int LJL;

    @SerializedName(Constants.APP_ID)
    public final String LJLI;

    @SerializedName("text_intro")
    public final String LJLIIIL;

    @SerializedName("developer")
    public final String LJLIIL;

    @SerializedName(Constants.EXTRA_KEY_APP_VERSION)
    public final String LJLIL;

    @SerializedName("sensitivity_tip")
    public final List<String> LJLILLLLZI;

    @SerializedName("media_intro")
    public final List<Object> LJLJI;

    @SerializedName("business_type")
    public final int LJLJJI;

    @SerializedName("anchor_ratio")
    public final int LJLJJL;

    @SerializedName("anchor_ratio_v2")
    public String LJLJJLL;

    @SerializedName("support_live_entrance")
    public List<Long> LJLJL;

    @SerializedName("game_card_extra")
    public final String LJLJLJ;

    @SerializedName("desc")
    public final String LJLJLLL;

    @SerializedName("screencast_config")
    public final C505230Jks LJLL;

    @SerializedName("single_screencast_config")
    public final C505220Jkr LJLLI;

    @SerializedName("game_engine_info")
    public final C1464300o6D LJLLILLLL;

    @SerializedName("game_multiplayer_type")
    public final int LJLLJ;

    @SerializedName("dynamic_interact_id")
    public final int LJLLL;

    @SerializedName("play_rule")
    public final String LJLLLL;

    @SerializedName("micro_game_info")
    public final C1467750oBm LJLLLLLL;
    public transient Sticker LJLZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1464280o6B)) {
            return false;
        }
        C1464280o6B c1464280o6B = (C1464280o6B) obj;
        return this.LIZ == c1464280o6B.LIZ && this.LIZIZ == c1464280o6B.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1464280o6B.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1464280o6B.LIZLLL) && this.LJ == c1464280o6B.LJ && this.LJFF == c1464280o6B.LJFF && this.LJI == c1464280o6B.LJI && Intrinsics.areEqual(this.LJII, c1464280o6B.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1464280o6B.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1464280o6B.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1464280o6B.LJIIJ) && this.LJIIJJI == c1464280o6B.LJIIJJI && this.LJIIL == c1464280o6B.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c1464280o6B.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1464280o6B.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1464280o6B.LJIILL) && this.LJIILLIIL == c1464280o6B.LJIILLIIL && Intrinsics.areEqual(this.LJIIZILJ, c1464280o6B.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1464280o6B.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1464280o6B.LJIJI) && this.LJIJJ == c1464280o6B.LJIJJ && Intrinsics.areEqual(this.LJIJJLI, c1464280o6B.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c1464280o6B.LJIL) && this.LJJ == c1464280o6B.LJJ && Intrinsics.areEqual(this.LJJI, c1464280o6B.LJJI) && this.LJJIFFI == c1464280o6B.LJJIFFI && this.LJJII == c1464280o6B.LJJII && this.LJJIII == c1464280o6B.LJJIII && Intrinsics.areEqual(this.LJJIIJ, c1464280o6B.LJJIIJ) && Intrinsics.areEqual(this.LJJIIJZLJL, c1464280o6B.LJJIIJZLJL) && Intrinsics.areEqual(this.LJJIIZ, c1464280o6B.LJJIIZ) && Intrinsics.areEqual(this.LJJIIZI, c1464280o6B.LJJIIZI) && this.LJJIJ == c1464280o6B.LJJIJ && Intrinsics.areEqual(this.LJJIJIIJI, c1464280o6B.LJJIJIIJI) && this.LJJIJIIJIL == c1464280o6B.LJJIJIIJIL && this.LJJIJIL == c1464280o6B.LJJIJIL && this.LJJIJL == c1464280o6B.LJJIJL && this.LJJIJLIJ == c1464280o6B.LJJIJLIJ && this.LJJIL == c1464280o6B.LJJIL && this.LJJIZ == c1464280o6B.LJJIZ && this.LJJJ == c1464280o6B.LJJJ && Intrinsics.areEqual(this.LJJJI, c1464280o6B.LJJJI) && Intrinsics.areEqual(this.LJJJIL, c1464280o6B.LJJJIL) && this.LJJJJ == c1464280o6B.LJJJJ && this.LJJJJI == c1464280o6B.LJJJJI && this.LJJJJIZL == c1464280o6B.LJJJJIZL && Float.compare(this.LJJJJJ, c1464280o6B.LJJJJJ) == 0 && this.LJJJJJL == c1464280o6B.LJJJJJL && this.LJJJJL == c1464280o6B.LJJJJL && this.LJJJJLI == c1464280o6B.LJJJJLI && this.LJJJJLL == c1464280o6B.LJJJJLL && this.LJJJJZ == c1464280o6B.LJJJJZ && this.LJJJJZI == c1464280o6B.LJJJJZI && this.LJJJLIIL == c1464280o6B.LJJJLIIL && this.LJJJLL == c1464280o6B.LJJJLL && this.LJJJLZIJ == c1464280o6B.LJJJLZIJ && Intrinsics.areEqual(this.LJJJZ, c1464280o6B.LJJJZ) && Intrinsics.areEqual(this.LJJL, c1464280o6B.LJJL) && Intrinsics.areEqual(this.LJJLI, c1464280o6B.LJJLI) && Intrinsics.areEqual(this.LJJLIIIIJ, c1464280o6B.LJJLIIIIJ) && Intrinsics.areEqual(this.LJJLIIIJ, c1464280o6B.LJJLIIIJ) && Intrinsics.areEqual(this.LJJLIIIJILLIZJL, c1464280o6B.LJJLIIIJILLIZJL) && Intrinsics.areEqual(this.LJJLIIIJJI, c1464280o6B.LJJLIIIJJI) && Intrinsics.areEqual(this.LJJLIIIJJIZ, c1464280o6B.LJJLIIIJJIZ) && Intrinsics.areEqual(this.LJJLIIIJL, c1464280o6B.LJJLIIIJL) && Intrinsics.areEqual(this.LJJLIIIJLJLI, c1464280o6B.LJJLIIIJLJLI) && Intrinsics.areEqual(this.LJJLIIIJLLLLLLLZ, c1464280o6B.LJJLIIIJLLLLLLLZ) && Intrinsics.areEqual(this.LJJLIIJ, c1464280o6B.LJJLIIJ) && Intrinsics.areEqual(this.LJJLIL, c1464280o6B.LJJLIL) && Intrinsics.areEqual(this.LJJLJ, c1464280o6B.LJJLJ) && Intrinsics.areEqual(this.LJJLJLI, c1464280o6B.LJJLJLI) && this.LJJLL == c1464280o6B.LJJLL && Intrinsics.areEqual(this.LJJZ, c1464280o6B.LJJZ) && Intrinsics.areEqual(this.LJJZZI, c1464280o6B.LJJZZI) && Intrinsics.areEqual(this.LJJZZIII, c1464280o6B.LJJZZIII) && this.LJL == c1464280o6B.LJL && Intrinsics.areEqual(this.LJLI, c1464280o6B.LJLI) && Intrinsics.areEqual(this.LJLIIIL, c1464280o6B.LJLIIIL) && Intrinsics.areEqual(this.LJLIIL, c1464280o6B.LJLIIL) && Intrinsics.areEqual(this.LJLIL, c1464280o6B.LJLIL) && Intrinsics.areEqual(this.LJLILLLLZI, c1464280o6B.LJLILLLLZI) && Intrinsics.areEqual(this.LJLJI, c1464280o6B.LJLJI) && this.LJLJJI == c1464280o6B.LJLJJI && this.LJLJJL == c1464280o6B.LJLJJL && Intrinsics.areEqual(this.LJLJJLL, c1464280o6B.LJLJJLL) && Intrinsics.areEqual(this.LJLJL, c1464280o6B.LJLJL) && Intrinsics.areEqual(this.LJLJLJ, c1464280o6B.LJLJLJ) && Intrinsics.areEqual(this.LJLJLLL, c1464280o6B.LJLJLLL) && Intrinsics.areEqual(this.LJLL, c1464280o6B.LJLL) && Intrinsics.areEqual(this.LJLLI, c1464280o6B.LJLLI) && Intrinsics.areEqual(this.LJLLILLLL, c1464280o6B.LJLLILLLL) && this.LJLLJ == c1464280o6B.LJLLJ && this.LJLLL == c1464280o6B.LJLLL && Intrinsics.areEqual(this.LJLLLL, c1464280o6B.LJLLLL) && Intrinsics.areEqual(this.LJLLLLLL, c1464280o6B.LJLLLLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LIZJ;
        int iHashCode = (((((((((((((((((((((((((i2 + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + this.LJIIL) * 31) + this.LJIILIIL.hashCode()) * 31) + this.LJIILJJIL.hashCode()) * 31;
        List<String> list = this.LJIILL;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LJIILLIIL) * 31;
        List<Integer> list2 = this.LJIIZILJ;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.LJIJ;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Integer> list4 = this.LJIJI;
        int iHashCode5 = (((iHashCode4 + (list4 == null ? 0 : list4.hashCode())) * 31) + this.LJIJJ) * 31;
        List<Integer> list5 = this.LJIJJLI;
        int iHashCode6 = (((((((((((((((((((iHashCode5 + (list5 == null ? 0 : list5.hashCode())) * 31) + this.LJIL.hashCode()) * 31) + (this.LJJ ? 1231 : 1237)) * 31) + this.LJJI.hashCode()) * 31) + (this.LJJIFFI ? 1231 : 1237)) * 31) + (this.LJJII ? 1231 : 1237)) * 31) + (this.LJJIII ? 1231 : 1237)) * 31) + this.LJJIIJ.hashCode()) * 31) + this.LJJIIJZLJL.hashCode()) * 31) + this.LJJIIZ.hashCode()) * 31;
        String str2 = this.LJJIIZI;
        int iHashCode7 = str2 == null ? 0 : str2.hashCode();
        long j2 = this.LJJIJ;
        int i3 = (((iHashCode6 + iHashCode7) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str3 = this.LJJIJIIJI;
        int iHashCode8 = (((((((((((i3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJJIJIIJIL) * 31) + (this.LJJIJIL ? 1231 : 1237)) * 31) + (this.LJJIJL ? 1231 : 1237)) * 31) + (this.LJJIJLIJ ? 1231 : 1237)) * 31) + this.LJJIL) * 31;
        int i4 = this.LJJIZ ? 1231 : 1237;
        long j3 = this.LJJJ;
        int iHashCode9 = (((((((((((((((iHashCode8 + i4) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.LJJJI.hashCode()) * 31) + this.LJJJIL.hashCode()) * 31) + this.LJJJJ) * 31) + this.LJJJJI) * 31) + this.LJJJJIZL) * 31) + Float.floatToIntBits(this.LJJJJJ)) * 31;
        int i5 = this.LJJJJJL ? 1231 : 1237;
        long j4 = this.LJJJJL;
        int i6 = (((((((((((((((((iHashCode9 + i5) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.LJJJJLI ? 1231 : 1237)) * 31) + (this.LJJJJLL ? 1231 : 1237)) * 31) + (this.LJJJJZ ? 1231 : 1237)) * 31) + (this.LJJJJZI ? 1231 : 1237)) * 31) + this.LJJJLIIL) * 31) + this.LJJJLL) * 31) + (this.LJJJLZIJ ? 1231 : 1237)) * 31;
        FloatEntranceStyle floatEntranceStyle = this.LJJJZ;
        int iHashCode10 = (i6 + (floatEntranceStyle == null ? 0 : floatEntranceStyle.hashCode())) * 31;
        String str4 = this.LJJL;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJJLI;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJJLIIIIJ;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJJLIIIJ;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJJLIIIJILLIZJL;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJJLIIIJJI;
        int iHashCode16 = (iHashCode15 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJJLIIIJJIZ;
        int iHashCode17 = (iHashCode16 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJJLIIIJL;
        int iHashCode18 = (iHashCode17 + (str11 == null ? 0 : str11.hashCode())) * 31;
        C01NL c01nl = this.LJJLIIIJLJLI;
        int iHashCode19 = (iHashCode18 + (c01nl == null ? 0 : c01nl.hashCode())) * 31;
        AnonymousClass0298 anonymousClass0298 = this.LJJLIIIJLLLLLLLZ;
        int iHashCode20 = (iHashCode19 + (anonymousClass0298 == null ? 0 : anonymousClass0298.hashCode())) * 31;
        String str12 = this.LJJLIIJ;
        int iHashCode21 = (iHashCode20 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.LJJLIL;
        int iHashCode22 = (((iHashCode21 + (str13 == null ? 0 : str13.hashCode())) * 31) + this.LJJLJ.hashCode()) * 31;
        HashMap<String, String> map = this.LJJLJLI;
        int iHashCode23 = (((iHashCode22 + (map == null ? 0 : map.hashCode())) * 31) + this.LJJLL) * 31;
        HashMap<String, String> map2 = this.LJJZ;
        int iHashCode24 = (iHashCode23 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str14 = this.LJJZZI;
        int iHashCode25 = (iHashCode24 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.LJJZZIII;
        int iHashCode26 = (((((((((((iHashCode25 + (str15 == null ? 0 : str15.hashCode())) * 31) + this.LJL) * 31) + this.LJLI.hashCode()) * 31) + this.LJLIIIL.hashCode()) * 31) + this.LJLIIL.hashCode()) * 31) + this.LJLIL.hashCode()) * 31;
        List<String> list6 = this.LJLILLLLZI;
        int iHashCode27 = (iHashCode26 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List<Object> list7 = this.LJLJI;
        int iHashCode28 = (((((iHashCode27 + (list7 == null ? 0 : list7.hashCode())) * 31) + this.LJLJJI) * 31) + this.LJLJJL) * 31;
        String str16 = this.LJLJJLL;
        int iHashCode29 = (iHashCode28 + (str16 == null ? 0 : str16.hashCode())) * 31;
        List<Long> list8 = this.LJLJL;
        int iHashCode30 = (iHashCode29 + (list8 == null ? 0 : list8.hashCode())) * 31;
        String str17 = this.LJLJLJ;
        int iHashCode31 = (iHashCode30 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.LJLJLLL;
        int iHashCode32 = (iHashCode31 + (str18 == null ? 0 : str18.hashCode())) * 31;
        C505230Jks c505230Jks = this.LJLL;
        int iHashCode33 = (iHashCode32 + (c505230Jks == null ? 0 : c505230Jks.hashCode())) * 31;
        C505220Jkr c505220Jkr = this.LJLLI;
        int iHashCode34 = (iHashCode33 + (c505220Jkr == null ? 0 : c505220Jkr.hashCode())) * 31;
        C1464300o6D c1464300o6D = this.LJLLILLLL;
        int iHashCode35 = (((((iHashCode34 + (c1464300o6D == null ? 0 : c1464300o6D.hashCode())) * 31) + this.LJLLJ) * 31) + this.LJLLL) * 31;
        String str19 = this.LJLLLL;
        int iHashCode36 = (iHashCode35 + (str19 == null ? 0 : str19.hashCode())) * 31;
        C1467750oBm c1467750oBm = this.LJLLLLLL;
        return iHashCode36 + (c1467750oBm != null ? c1467750oBm.hashCode() : 0);
    }

    public final String toString() {
        return "InteractGameExtra(game_type=" + this.LIZ + ", game_id=" + this.LIZIZ + ", game_name=" + this.LIZJ + ", open_type=" + this.LIZLLL + ", support_players=" + this.LJ + ", orientation=" + this.LJFF + ", need_game_desc=" + this.LJI + ", game_description_snippet=" + this.LJII + ", game_cover=" + this.LJIIIIZZ + ", game_video=" + this.LJIIIZ + ", game_package=" + this.LJIIJ + ", autodownload=" + this.LJIIJJI + ", loading_time=" + this.LJIIL + ", loading_text=" + this.LJIILIIL + ", ab_param_key=" + this.LJIILJJIL + ", url_prefix=" + this.LJIILL + ", repelPanel=" + this.LJIILLIIL + ", supportLiveScene=" + this.LJIIZILJ + ", supportChatRoomType=" + this.LJIJ + ", supportLiveMode=" + this.LJIJI + ", supportLiveRole=" + this.LJIJJ + ", supportLiveRoleV2=" + this.LJIJJLI + ", bigCover=" + this.LJIL + ", audience_show_loading=" + this.LJJ + ", audience_loading_text=" + this.LJJI + ", need_show_rematch_entrance=" + this.LJJIFFI + ", need_local_mix_stream=" + this.LJJII + ", hide_user_entrance=" + this.LJJIII + ", bubble_config=" + this.LJJIIJ + ", breathing_light_config=" + this.LJJIIJZLJL + ", red_dot_config=" + this.LJJIIZ + ", game_identifier=" + this.LJJIIZI + ", effect_id=" + this.LJJIJ + ", guide_name=" + this.LJJIJIIJI + ", guide_show_count=" + this.LJJIJIIJIL + ", loadgame_when_guide=" + this.LJJIJIL + ", need_beat=" + this.LJJIJL + ", need_bgmusic=" + this.LJJIJLIJ + ", support_mode=" + this.LJJIL + ", support_effect_mix_stream=" + this.LJJIZ + ", wmini_game_ttid=" + this.LJJJ + ", wmini_game_id=" + this.LJJJI + ", loading_bg_url=" + this.LJJJIL + ", wmini_game_matching_players=" + this.LJJJJ + ", game_base_on_type=" + this.LJJJJI + ", wtimor_game_repel_panel=" + this.LJJJJIZL + ", anchor_window_threshold=" + this.LJJJJJ + ", wtimor_delete_start_request=" + this.LJJJJJL + ", audience_game_start_channel=" + this.LJJJJL + ", show_anchor_float_entrance=" + this.LJJJJLI + ", show_audience_float_entrance=" + this.LJJJJLL + ", allow_auto_show_anchor_panel=" + this.LJJJJZ + ", allow_auto_show_audience_panel=" + this.LJJJJZI + ", anchor_panel_limit_frequency=" + this.LJJJLIIL + ", audience_panel_limit_frequency=" + this.LJJJLL + ", allow_panel_transparency=" + this.LJJJLZIJ + ", float_entrance_style=" + this.LJJJZ + ", lynx_channel=" + this.LJJL + ", effect_channel=" + this.LJJLI + ", anchor_effect_resource_url=" + this.LJJLIIIIJ + ", audience_effect_resource_url=" + this.LJJLIIIJ + ", audience_effect_resource_version=" + this.LJJLIIIJILLIZJL + ", lynx_resource_business_version=" + this.LJJLIIIJJI + ", anchor_lynx_resource_url=" + this.LJJLIIIJJIZ + ", audience_lynx_resource_url=" + this.LJJLIIIJL + ", min_support_version=" + this.LJJLIIIJLJLI + ", lynx_fallback_url=" + this.LJJLIIIJLLLLLLLZ + ", resource_access_key=" + this.LJJLIIJ + ", float_entrance_channel=" + this.LJJLIL + ", schema=" + this.LJJLJ + ", gameDynamicResources=" + this.LJJLJLI + ", useSZLiveGameFramework=" + this.LJJLL + ", linkMicTagImages=" + this.LJJZ + ", interactGameTitle=" + this.LJJZZI + ", interactGameImage=" + this.LJJZZIII + ", innerGame=" + this.LJL + ", appId=" + this.LJLI + ", textIntro=" + this.LJLIIIL + ", developer=" + this.LJLIIL + ", appVersion=" + this.LJLIL + ", sensitivityTip=" + this.LJLILLLLZI + ", mediaIntro=" + this.LJLJI + ", businessType=" + this.LJLJJI + ", anchorRatio=" + this.LJLJJL + ", anchorRatioV2=" + this.LJLJJLL + ", supportiveEntrance=" + this.LJLJL + ", gameCardInfo=" + this.LJLJLJ + ", desc=" + this.LJLJLLL + ", chatroomScreencastConfig=" + this.LJLL + ", singleScreencastConfig=" + this.LJLLI + ", gameEngineInfo=" + this.LJLLILLLL + ", gameMultiPlayerType=" + this.LJLLJ + ", dynamicInteractId=" + this.LJLLL + ", playRule=" + this.LJLLLL + ", microGameInfo=" + this.LJLLLLLL + ')';
    }

    public final String LIZ() {
        return this.LJLJJLL;
    }

    public final String LIZIZ() {
        return this.LJLI;
    }

    public final String LIZJ() {
        return this.LJLIL;
    }

    public final boolean LIZLLL() {
        return this.LJIIJJI;
    }

    public final C1462280o2x LJ() {
        return this.LJJIIJZLJL;
    }

    public final C1462270o2w LJFF() {
        return this.LJJIIJ;
    }

    public final int LJI() {
        return this.LJLJJI;
    }

    public final C505230Jks LJII() {
        return this.LJLL;
    }

    public final String LJIIIIZZ() {
        return this.LJLJLLL;
    }

    public final String LJIIIZ() {
        return this.LJLIIL;
    }

    public final int LJIIJ() {
        return this.LJLLL;
    }

    public final long LJIIJJI() {
        return this.LJJIJ;
    }

    public final String LJIIL() {
        return this.LJLJLJ;
    }

    public final C1464300o6D LJIILIIL() {
        return this.LJLLILLLL;
    }

    public final int LJIILJJIL() {
        return this.LJJJJI;
    }

    public final long LJIILL() {
        return this.LIZIZ;
    }

    public final String LJIILLIIL() {
        return this.LIZJ;
    }

    public final int LJIIZILJ() {
        return this.LIZ;
    }

    public final String LJIJ() {
        return this.LJJIJIIJI;
    }

    public final boolean LJIJI() {
        return this.LJJIII;
    }

    public final List<Object> LJIJJ() {
        return this.LJLJI;
    }

    public final C1467750oBm LJIJJLI() {
        return this.LJLLLLLL;
    }

    public final String LJIL() {
        return this.LJLLLL;
    }

    public final C1462290o2y LJJ() {
        return this.LJJIIZ;
    }

    public final String LJJI() {
        return this.LJJLJ;
    }

    public final List<String> LJJIFFI() {
        return this.LJLILLLLZI;
    }

    public final boolean LJJII() {
        return this.LJJJJLL;
    }

    public final C505220Jkr LJJIII() {
        return this.LJLLI;
    }

    public final int LJJIIJ() {
        return this.LJIJJ;
    }

    public final List<Integer> LJJIIJZLJL() {
        return this.LJIIZILJ;
    }

    public final String LJJIIZ() {
        return this.LJLIIIL;
    }

    public final List<String> LJJIIZI() {
        return this.LJIILL;
    }

    public C1464280o6B(int i, long j, String str, String open_type, int i2, int i3, boolean z, String game_description_snippet, String game_cover, String game_video, String game_package, boolean z2, int i4, String loading_text, String ab_param_key, List<String> list, int i5, List<Integer> list2, List<Integer> list3, List<Integer> list4, int i6, List<Integer> list5, String bigCover, boolean z3, String audience_loading_text, boolean z4, boolean z5, boolean z6, C1462270o2w bubble_config, C1462280o2x breathing_light_config, C1462290o2y red_dot_config, String str2, long j2, String str3, int i7, boolean z7, boolean z8, boolean z9, int i8, boolean z10, long j3, String wmini_game_id, String loading_bg_url, int i9, int i10, int i11, float f, boolean z11, long j4, boolean z12, boolean z13, boolean z14, boolean z15, int i12, int i13, boolean z16, FloatEntranceStyle floatEntranceStyle, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, C01NL c01nl, AnonymousClass0298 anonymousClass0298, String str12, String str13, String schema, HashMap<String, String> map, int i14, HashMap<String, String> map2, String str14, String str15, int i15, String appId, String textIntro, String developer, String appVersion, List<String> list6, List<Object> list7, int i16, int i17, String str16, List<Long> list8, String str17, String str18, C505230Jks c505230Jks, C505220Jkr c505220Jkr, C1464300o6D c1464300o6D, int i18, int i19, String str19, C1467750oBm c1467750oBm) {
        Intrinsics.checkNotNullParameter(open_type, "open_type");
        Intrinsics.checkNotNullParameter(game_description_snippet, "game_description_snippet");
        Intrinsics.checkNotNullParameter(game_cover, "game_cover");
        Intrinsics.checkNotNullParameter(game_video, "game_video");
        Intrinsics.checkNotNullParameter(game_package, "game_package");
        Intrinsics.checkNotNullParameter(loading_text, "loading_text");
        Intrinsics.checkNotNullParameter(ab_param_key, "ab_param_key");
        Intrinsics.checkNotNullParameter(bigCover, "bigCover");
        Intrinsics.checkNotNullParameter(audience_loading_text, "audience_loading_text");
        Intrinsics.checkNotNullParameter(bubble_config, "bubble_config");
        Intrinsics.checkNotNullParameter(breathing_light_config, "breathing_light_config");
        Intrinsics.checkNotNullParameter(red_dot_config, "red_dot_config");
        Intrinsics.checkNotNullParameter(wmini_game_id, "wmini_game_id");
        Intrinsics.checkNotNullParameter(loading_bg_url, "loading_bg_url");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(textIntro, "textIntro");
        Intrinsics.checkNotNullParameter(developer, "developer");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = str;
        this.LIZLLL = open_type;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = z;
        this.LJII = game_description_snippet;
        this.LJIIIIZZ = game_cover;
        this.LJIIIZ = game_video;
        this.LJIIJ = game_package;
        this.LJIIJJI = z2;
        this.LJIIL = i4;
        this.LJIILIIL = loading_text;
        this.LJIILJJIL = ab_param_key;
        this.LJIILL = list;
        this.LJIILLIIL = i5;
        this.LJIIZILJ = list2;
        this.LJIJ = list3;
        this.LJIJI = list4;
        this.LJIJJ = i6;
        this.LJIJJLI = list5;
        this.LJIL = bigCover;
        this.LJJ = z3;
        this.LJJI = audience_loading_text;
        this.LJJIFFI = z4;
        this.LJJII = z5;
        this.LJJIII = z6;
        this.LJJIIJ = bubble_config;
        this.LJJIIJZLJL = breathing_light_config;
        this.LJJIIZ = red_dot_config;
        this.LJJIIZI = str2;
        this.LJJIJ = j2;
        this.LJJIJIIJI = str3;
        this.LJJIJIIJIL = i7;
        this.LJJIJIL = z7;
        this.LJJIJL = z8;
        this.LJJIJLIJ = z9;
        this.LJJIL = i8;
        this.LJJIZ = z10;
        this.LJJJ = j3;
        this.LJJJI = wmini_game_id;
        this.LJJJIL = loading_bg_url;
        this.LJJJJ = i9;
        this.LJJJJI = i10;
        this.LJJJJIZL = i11;
        this.LJJJJJ = f;
        this.LJJJJJL = z11;
        this.LJJJJL = j4;
        this.LJJJJLI = z12;
        this.LJJJJLL = z13;
        this.LJJJJZ = z14;
        this.LJJJJZI = z15;
        this.LJJJLIIL = i12;
        this.LJJJLL = i13;
        this.LJJJLZIJ = z16;
        this.LJJJZ = floatEntranceStyle;
        this.LJJL = str4;
        this.LJJLI = str5;
        this.LJJLIIIIJ = str6;
        this.LJJLIIIJ = str7;
        this.LJJLIIIJILLIZJL = str8;
        this.LJJLIIIJJI = str9;
        this.LJJLIIIJJIZ = str10;
        this.LJJLIIIJL = str11;
        this.LJJLIIIJLJLI = c01nl;
        this.LJJLIIIJLLLLLLLZ = anonymousClass0298;
        this.LJJLIIJ = str12;
        this.LJJLIL = str13;
        this.LJJLJ = schema;
        this.LJJLJLI = map;
        this.LJJLL = i14;
        this.LJJZ = map2;
        this.LJJZZI = str14;
        this.LJJZZIII = str15;
        this.LJL = i15;
        this.LJLI = appId;
        this.LJLIIIL = textIntro;
        this.LJLIIL = developer;
        this.LJLIL = appVersion;
        this.LJLILLLLZI = list6;
        this.LJLJI = list7;
        this.LJLJJI = i16;
        this.LJLJJL = i17;
        this.LJLJJLL = str16;
        this.LJLJL = list8;
        this.LJLJLJ = str17;
        this.LJLJLLL = str18;
        this.LJLL = c505230Jks;
        this.LJLLI = c505220Jkr;
        this.LJLLILLLL = c1464300o6D;
        this.LJLLJ = i18;
        this.LJLLL = i19;
        this.LJLLLL = str19;
        this.LJLLLLLL = c1467750oBm;
    }
}
