package com.bytedance.android.livesdk.config;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes48.dex */
public class TeamFightWebpResource {
    public static final String LJ;
    public static final String LJFF;
    public static final String LJI;

    @SerializedName("background")
    public String LIZ = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/audio_team_fight_bg.png";

    @SerializedName("start_animation")
    public String LIZIZ = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/team_fight_start_anim_dy.webp";

    @SerializedName("start_btn_animation")
    public String LIZJ = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/team_fight_start_btn_guide_douyin.webp";

    @SerializedName("team_fight_rule")
    public String LIZLLL = "obj/live-android/ttlive_bg_team_fight_rule.png";

    @SerializedName("flexible_red_win_animation")
    public String flexibleRedWinAnimation = LJ;

    @SerializedName("flexible_blue_win_animation")
    public String flexibleBlueWinAnimation = LJFF;

    @SerializedName("flexible_even_result_animation")
    public String flexibleEvenResultAnimation = LJI;

    public static String backgroundImageUrl() {
        return LIVE_TEAM_FIGHT_WEBP_RESOURCES.INSTANCE.getValue().LIZ;
    }

    public static String startAnimationUrl() {
        return LIVE_TEAM_FIGHT_WEBP_RESOURCES.INSTANCE.getValue().LIZIZ;
    }

    public static String teamfightRuleUrl() {
        return LIVE_TEAM_FIGHT_WEBP_RESOURCES.INSTANCE.getValue().LIZLLL;
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/team_fight_red_team_win_anim.webp");
        LJ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb2.append("/obj/live-android/team_fight_blue_team_win_anim.webp");
        LJFF = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("https://");
        sb3.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb3.append("/obj/live-android/team_fight_even_result_anim.webp");
        LJI = StringBuilderCache.release(sb3);
    }
}
