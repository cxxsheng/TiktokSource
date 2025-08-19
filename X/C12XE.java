package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12XE, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12XE {
    public static final C12X8 LIZLLL(GuideUseLunaScene guideUseLunaScene) {
        Intrinsics.checkNotNullParameter(guideUseLunaScene, "<this>");
        switch (C2199791AwQ.LIZ[guideUseLunaScene.ordinal()]) {
            case 1:
                String str = null;
                return new C12X8("CVjK", "aweme_music_detail_play_mv", str, str, 28);
            case 2:
                String str2 = null;
                return new C12X8("3nad", "aweme_music_detail_play_mv_popup", str2, str2, 28);
            case 3:
                return new C12X8(LIZJ("Qrpb", "JuAvm"), LIZ("aweme_music_detail_play"), "64068610", (String) null, 24);
            case 4:
                return new C12X8(LIZJ("gFcd", "JuVty"), LIZ("aweme_music_detail_play_popup"), (String) null, "137488130", 20);
            case 5:
                String str3 = null;
                return new C12X8(LIZJ("cSwU", "J48Ja"), LIZ("aweme_dsp_anchor"), str3, str3, 28);
            case 6:
                String str4 = null;
                return new C12X8(LIZJ("nJ4e", "JmLF1"), LIZ("aweme_dsp_card"), str4, str4, 28);
            case 7:
                String str5 = null;
                return new C12X8(LIZJ("xGBX", "JU5e3"), LIZ("aweme_dsp_play_popup"), str5, str5, 28);
            case 8:
                return new C12X8(LIZJ("VQgh", "J5rLK"), LIZ("aweme_video_luna_anchor_popup"), (String) null, "992118786", 20);
            case 9:
                return new C12X8(LIZJ("7yE3", "JGDV8"), LIZ("aweme_video_luna_playlist"), (String) null, "54237442", 20);
            case 10:
                return new C12X8(LIZJ("XMgk", "Jm4wy"), LIZ("aweme_video_luna_playlist_play"), (String) null, "54237442", 20);
            case 11:
                return new C12X8(LIZJ("3fgw", "JQGxp"), LIZ("aweme_video_luna_playlist_more"), (String) null, "54237442", 20);
            case 12:
                String str6 = null;
                return new C12X8(LIZJ("9atH", "JaRhF"), LIZ("aweme_musician_tag"), str6, str6, 28);
            case 13:
                return new C12X8(LIZJ("3rw6", "JWD7G"), LIZ("aweme_musician_button"), (String) null, "1013931266", 20);
            case 14:
                String str7 = null;
                return new C12X8(LIZJ("gppW", " Jno2j"), LIZ("aweme_musician_tag_arrow"), str7, str7, 28);
            case 15:
                return new C12X8(LIZJ("Wdjw", "JseHx"), LIZ("aweme_musician_button_arrow"), (String) null, "1013931266", 20);
            case 16:
                return new C12X8(LIZJ("Te3a", "JGQmp"), LIZ("aweme_guide_luna_comment_top_bar"), (String) null, "107998722", 20);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return new C12X8(LIZJ("GvUw", "JPyHX"), LIZ("aweme_music_tab_collection"), (String) null, "1048798210", 20);
            case 18:
                String str8 = null;
                return new C12X8(LIZJ("xgJ1", "Jurt6"), LIZ("aweme_my_luna_banner"), str8, str8, 28);
            case 19:
                String str9 = null;
                return new C12X8(LIZJ("7J8C", "J4V1e"), LIZ("aweme_ta_luna_banner"), str9, str9, 28);
            case 20:
                String str10 = null;
                return new C12X8(LIZJ("JFAnT", "JtHkB"), LIZ("mini_luna_upgrade_popup"), str10, str10, 28);
            case 21:
                String str11 = null;
                return new C12X8(LIZJ("J6y3k", "Jfep1"), LIZ("mini_luna_my_collect_banner"), str11, str11, 28);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                String str12 = null;
                return new C12X8(LIZJ("JLLrh", "Jbnot"), LIZ("mini_luna_player_cover_anchor"), str12, str12, 28);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                String str13 = null;
                return new C12X8(LIZJ("JFR5y", "JtTKc"), LIZ("mini_luna_vip_cover_anchor"), str13, str13, 28);
            case 24:
                String str14 = null;
                return new C12X8(LIZJ("Jd9PL", "JqXBv"), LIZ("mini_luna_vip_audition_popup"), str14, str14, 28);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return new C12X8(LIZJ("JMvdC", "JX3JU"), LIZ("mini_luna_player_diversion_bottom_bar"), "107998466", "", "107998466");
            case 26:
                String str15 = null;
                return new C12X8(LIZJ("JhX94", "JutU5"), LIZ("aweme_music_detail_collect_to_luna"), str15, str15, 28);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return new C12X8(LIZJ("J4o27", "JWs78"), LIZ("music_card_like_playlist"), (String) null, "81885186", 20);
            case 28:
                return new C12X8(LIZJ("JWPFD", "JDbyv"), LIZ("music_card_listen_later_playlist"), (String) null, "81885186", 20);
            case 29:
                return new C12X8(LIZJ("JfXSo", "Jqems"), LIZ("music_card_daily_playlist"), (String) null, "81885186", 20);
            case 30:
                return new C12X8(LIZJ("J966q", "JGYFR"), LIZ("music_card_album"), (String) null, "81885186", 20);
            case 31:
                return new C12X8(LIZJ("JMKFA", "JbeS3"), LIZ("aweme_music_detail_small_package_64"), (String) null, "137488130", 20);
            case 32:
                return new C12X8(LIZJ("KjU3", "JnSET"), LIZ("aweme_music_detail_small_package"), (String) null, "137488130", 20);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                String str16 = null;
                return new C12X8("Jdj21", LIZ("aweme_dsp_anchor_64"), str16, str16, 28);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                String str17 = null;
                return new C12X8("JYmWJ", LIZ("aweme_dsp_anchor_32"), str17, str17, 28);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                String str18 = null;
                return new C12X8(LIZJ("Jhn5e", "JD4bT"), LIZ("aweme_dsp_card_64"), str18, str18, 28);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                String str19 = null;
                return new C12X8(LIZJ("JJXus", "JCMEK"), LIZ("aweme_dsp_card_32"), str19, str19, 28);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                String str20 = null;
                return new C12X8(LIZJ("J1poD", "JtkfW"), LIZ("aweme_dsp_play_popup_64"), str20, str20, 28);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                String str21 = null;
                return new C12X8(LIZJ("JFJtk", "J9bFt"), LIZ("aweme_dsp_play_popup_32"), str21, str21, 28);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return new C12X8(LIZJ("JBULk", "JsNh6"), LIZ("aweme_video_luna_anchor_popup_64"), (String) null, "992118786", 20);
            case 40:
                return new C12X8(LIZJ("JRG7r", "JaKSw"), LIZ("aweme_video_luna_anchor_popup_32"), (String) null, "992118786", 20);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return new C12X8(LIZJ("EXSR", "JV1X3"), LIZ("aweme_video_luna_playlist_64"), (String) null, "54237442", 20);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return new C12X8(LIZJ("JrDTX", "JfyAv"), LIZ("aweme_video_luna_playlist_32"), (String) null, "54237442", 20);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return new C12X8(LIZJ("Jj6CL", "JCPnp"), LIZ("aweme_video_luna_playlist_play_64"), (String) null, "54237442", 20);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return new C12X8(LIZJ("JhKxc", "JHboc"), LIZ("aweme_video_luna_playlist_play_32"), (String) null, "54237442", 20);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return new C12X8(LIZJ("J12oS", "JgsPs"), LIZ("aweme_video_luna_playlist_more_64"), (String) null, "54237442", 20);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return new C12X8(LIZJ("Je9Eg", "JmFYg"), LIZ("aweme_video_luna_playlist_more_32"), (String) null, "54237442", 20);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                String str22 = null;
                return new C12X8("JhYMs", LIZ("aweme_musician_tag_64"), str22, str22, 28);
            case 48:
                String str23 = null;
                return new C12X8("oyVj", LIZ("aweme_musician_tag_32"), str23, str23, 28);
            case 49:
                return new C12X8(LIZJ("JkpT1", "JVotn"), LIZ("aweme_musician_button_64"), (String) null, "1013931266", 20);
            case 50:
                return new C12X8(LIZJ("J1oB5", "JQVaC"), LIZ("aweme_musician_button_32"), (String) null, "1013931266", 20);
            case 51:
                String str24 = null;
                return new C12X8("JMQQm", LIZ("aweme_musician_tag_arrow_64"), str24, str24, 28);
            case 52:
                String str25 = null;
                return new C12X8("o1o4", LIZ("aweme_musician_tag_arrow_32"), str25, str25, 28);
            case 53:
                return new C12X8(LIZJ("JjXrq", "JbELX"), LIZ("aweme_musician_button_arrow_64"), (String) null, "1013931266", 20);
            case 54:
                return new C12X8(LIZJ("J8BXV", "JaA7Q"), LIZ("aweme_musician_button_arrow_32"), (String) null, "1013931266", 20);
            case 55:
                return new C12X8(LIZJ("J1Q43", "JsSL1"), LIZ("aweme_guide_luna_comment_top_bar_64"), (String) null, "107998722", 20);
            case 56:
                return new C12X8(LIZJ("JL3hT", "JugWE"), LIZ("aweme_guide_luna_comment_top_bar_32"), (String) null, "107998722", 20);
            case 57:
                return new C12X8(LIZJ("wV1r", "JpHGc"), LIZ("aweme_music_tab_collection_64"), (String) null, "1048798210", 20);
            case 58:
                return new C12X8(LIZJ("JL8Kt", "J5xu5"), LIZ("aweme_music_tab_collection_32"), (String) null, "1048798210", 20);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                String str26 = null;
                return new C12X8(LIZJ("JSg6W", "JqU5D"), LIZ("aweme_my_luna_banner_64"), str26, str26, 28);
            case 60:
                String str27 = null;
                return new C12X8(LIZJ("E6Vu", "JPt2S"), LIZ("aweme_my_luna_banner_32"), str27, str27, 28);
            case 61:
                String str28 = null;
                return new C12X8(LIZJ("JDh3R", "JXfE4"), LIZ("aweme_ta_luna_banner_64"), str28, str28, 28);
            case BaseNotice.CREATOR /* 62 */:
                String str29 = null;
                return new C12X8(LIZJ("TV7A", "JUWbC"), LIZ("aweme_ta_luna_banner_32"), str29, str29, 28);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                String str30 = null;
                return new C12X8(LIZJ("JFhLU", "J46kG"), LIZ("mini_luna_upgrade_popup_64"), str30, str30, 28);
            case 64:
                String str31 = null;
                return new C12X8(LIZJ("KMmC", "JmA1m"), LIZ("mini_luna_upgrade_popup_32"), str31, str31, 28);
            case 65:
                String str32 = null;
                return new C12X8(LIZJ("JY7G4", "Jsuwt"), LIZ("mini_luna_my_collect_banner_64"), str32, str32, 28);
            case 66:
                String str33 = null;
                return new C12X8(LIZJ("Jd9NX", "JuTVs"), LIZ("mini_luna_my_collect_banner_32"), str33, str33, 28);
            case 67:
                String str34 = null;
                return new C12X8(LIZJ("JYdPu", "JC44u"), LIZ("mini_luna_player_cover_anchor_64"), str34, str34, 28);
            case 68:
                String str35 = null;
                return new C12X8(LIZJ("Jesnm", "JUeDa"), LIZ("mini_luna_player_cover_anchor_32"), str35, str35, 28);
            case 69:
                String str36 = null;
                return new C12X8(LIZJ("JhDRH", "JHBSB"), LIZ("mini_luna_vip_cover_anchor_64"), str36, str36, 28);
            case 70:
                String str37 = null;
                return new C12X8(LIZJ("JRS5s", "J9cox"), LIZ("mini_luna_vip_cover_anchor_32"), str37, str37, 28);
            case 71:
                String str38 = null;
                return new C12X8(LIZJ("Jkwpt", "JPQA9"), LIZ("mini_luna_vip_audition_popup_64"), str38, str38, 28);
            case 72:
                String str39 = null;
                return new C12X8(LIZJ("JJ2FM", "Jq2XQ"), LIZ("mini_luna_vip_audition_popup_32"), str39, str39, 28);
            case 73:
                return new C12X8(LIZJ("JrEyE", "J5Dqq"), LIZ("mini_luna_player_diversion_bottom_bar_64"), "107998466", "", "107998466");
            case 74:
                return new C12X8(LIZJ("JjW85", "JqEKg"), LIZ("mini_luna_player_diversion_bottom_bar_32"), "107998466", "", "107998466");
            case 75:
                String str40 = null;
                return new C12X8(LIZJ("ojWf", "Jnc8R"), LIZ("aweme_music_detail_collect_to_luna_64"), str40, str40, 28);
            case 76:
                String str41 = null;
                return new C12X8(LIZJ("K4YY", "JQrWe"), LIZ("aweme_music_detail_collect_to_luna_32"), str41, str41, 28);
            case 77:
                return new C12X8(LIZJ("Jnnxb", "JUapo"), LIZ("music_card_like_playlist_64"), (String) null, "81885186", 20);
            case 78:
                return new C12X8(LIZJ("Jbmwq", "JsYoY"), LIZ("music_card_like_playlist_32"), (String) null, "81885186", 20);
            case 79:
                return new C12X8(LIZJ("J5LSu", "JGs4f"), LIZ("music_card_listen_later_playlist_64"), (String) null, "81885186", 20);
            case 80:
                return new C12X8(LIZJ("JQjkV", "JuxgN"), LIZ("music_card_listen_later_playlist_32"), (String) null, "81885186", 20);
            case 81:
                return new C12X8(LIZJ("Jn8Tk", "Jyvx5"), LIZ("music_card_daily_playlist_64"), (String) null, "81885186", 20);
            case 82:
                return new C12X8(LIZJ("JV6XJ", "JtANG"), LIZ("music_card_daily_playlist_32"), (String) null, "81885186", 20);
            case 83:
                return new C12X8(LIZJ("JySwy", "Jg1Wx"), LIZ("music_card_album_64"), (String) null, "81885186", 20);
            case 84:
                return new C12X8(LIZJ("JGWmg", "Jay9H"), LIZ("music_card_album_32"), (String) null, "81885186", 20);
            case 85:
                String str42 = null;
                return new C12X8("JtBCa", LIZ("aweme_downloader_controller"), str42, str42, 28);
            case 86:
                String str43 = null;
                return new C12X8("d6KbN", LIZ("aweme_product_notification_act"), str43, str43, 28);
            case 87:
                String str44 = null;
                return new C12X8(LIZJ("JtmHQ", "JWLXn"), LIZ("mini_bottom_bar"), str44, str44, 28);
            case 88:
                String str45 = null;
                return new C12X8(LIZJ("JuHhY", "JCbA5"), LIZ("mini_bottom_bar_32"), str45, str45, 28);
            case 89:
                String str46 = null;
                return new C12X8(LIZJ("Jx49E", "JyVpq"), LIZ("mini_bottom_bar_64"), str46, str46, 28);
            case 90:
                String str47 = null;
                return new C12X8(LIZJ("Ja2hS", "Jsx4p"), LIZ("mini_luna_daily_playlist_bottom_btn"), str47, str47, 28);
            case 91:
                String str48 = null;
                return new C12X8(LIZJ("JnbuW", "J5Wd2"), LIZ("mini_luna_daily_playlist_bottom_btn_32"), str48, str48, 28);
            case 92:
                String str49 = null;
                return new C12X8(LIZJ("JVXUG", "Ju2ex"), LIZ("mini_luna_daily_playlist_bottom_btn_64"), str49, str49, 28);
            case 93:
                return new C12X8(LIZJ("JQYDo", "Js4rN"), LIZ("aweme_trend_detail_btn"), (String) null, "36112386", 20);
            case 94:
                return new C12X8(LIZJ("J5vpE", "Jntx4"), LIZ("aweme_trend_detail_btn_32"), (String) null, "36112386", 20);
            case 95:
                return new C12X8(LIZJ("JnGVJ", "JQ2kC"), LIZ("aweme_trend_detail_btn_64"), (String) null, "36112386", 20);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return new C12X8(LIZJ("JQYDo", "Js4rN"), LIZ("aweme_trend_detail_btn_active"), "64068610", (String) null, 24);
            case 97:
                String str50 = null;
                return new C12X8(LIZJ("eDBFx", "eAbEo"), LIZ("mini_2024_year_activity"), str50, str50, 28);
            case 98:
                String str51 = null;
                return new C12X8(LIZJ("ea4Fd", "eSUHb"), LIZ("mini_2024_year_activity_32"), str51, str51, 28);
            case 99:
                String str52 = null;
                return new C12X8(LIZJ("eVQ2e", "e9Ldg"), LIZ("mini_2024_year_activity_64"), str52, str52, 28);
            case 100:
                return new C12X8(LIZJ("dmWxS", "dBQhq"), LIZ("music_card_love_playlist_64"), (String) null, "81885186", 20);
            case 101:
                return new C12X8(LIZJ("dmWxS", "dBQhq"), LIZ("music_card_love_playlist_64"), (String) null, "81885186", 20);
            case 102:
                return new C12X8(LIZJ("dM44e", "dVm2p"), LIZ("music_card_love_playlist_32"), (String) null, "81885186", 20);
            case 103:
                String str53 = null;
                return new C12X8(LIZJ("dknKM", "drsjH"), LIZ("mini_love_playlist_64"), str53, str53, 28);
            case 104:
                String str54 = null;
                return new C12X8(LIZJ("dknKM", "drsjH"), LIZ("mini_love_playlist_64"), str54, str54, 28);
            case 105:
                String str55 = null;
                return new C12X8(LIZJ("dBChD", "d46G7"), LIZ("mini_love_playlist_32"), str55, str55, 28);
            case 106:
                String str56 = null;
                return new C12X8(LIZJ("dyuwA", "dyuwA"), LIZ("mini_luna_player_diversion_bottom_bar"), str56, str56, 28);
            case 107:
                String str57 = null;
                return new C12X8(LIZJ("dyuwA", "dyuwA"), LIZ("mini_luna_player_diversion_bottom_bar_64"), str57, str57, 28);
            case 108:
                String str58 = null;
                return new C12X8(LIZJ("dB1X5", "dB1X5"), LIZ("mini_luna_player_diversion_bottom_bar_32"), str58, str58, 28);
            case 109:
                String str59 = null;
                return new C12X8(LIZJ("dH66w", "dH66w"), LIZIZ("incentive_fdyl_8478_summerdash_litefeed_1_64"), str59, str59, 28);
            case 110:
                String str60 = null;
                return new C12X8(LIZJ("dH66w", "dH66w"), LIZIZ("incentive_fdyl_8478_summerdash_litefeed_1_64"), str60, str60, 28);
            case 111:
                String str61 = null;
                return new C12X8(LIZJ("dBykJ", "dBykJ"), LIZIZ("incentive_fdyl_8478_summerdash_litefeed_1_32"), str61, str61, 28);
            case 112:
                String str62 = null;
                return new C12X8(LIZJ("dxn4G", "d6usU"), LIZ("mini_default_popup"), str62, str62, 28);
            case 113:
                String str63 = null;
                return new C12X8(LIZJ("dxn4G", "d6usU"), LIZ("mini_default_popup_64"), str63, str63, 28);
            case 114:
                String str64 = null;
                return new C12X8(LIZJ("dQJFt", "dkdp5"), LIZ("mini_default_popup_32"), str64, str64, 28);
            case 115:
                String str65 = null;
                return new C12X8(LIZJ("dCuf1", "dXKke"), LIZ("mini_default_popup_share"), str65, str65, 28);
            case 116:
                String str66 = null;
                return new C12X8(LIZJ("dCuf1", "dXKke"), LIZ("mini_default_popup_share_64"), str66, str66, 28);
            case 117:
                String str67 = null;
                return new C12X8(LIZJ("d6mUT", "dhwE8"), LIZ("mini_default_popup_share_32"), str67, str67, 28);
            case 118:
                return new C12X8("dXxc6", LIZ("aweme_music_detail_small_package_64_V2"), (String) null, "137488130", 20);
            case 119:
                return new C12X8("dAu2T", LIZ("aweme_music_detail_small_package_32_V2"), (String) null, "137488130", 20);
            case 120:
                return new C12X8("dC1jE", LIZ("aweme_guide_luna_comment_top_bar_64_V2"), (String) null, "107998722", 20);
            case BuildConfig.VERSION_CODE /* 121 */:
                return new C12X8("d5nWw", LIZ("aweme_guide_luna_comment_top_bar_32_V2"), (String) null, "107998722", 20);
            case 122:
                return new C12X8("dhVEY", LIZ("aweme_video_luna_anchor_popup_64_V2"), (String) null, "992118786", 20);
            case 123:
                return new C12X8("dQL5K", LIZ("aweme_video_luna_anchor_popup_32_V2"), (String) null, "992118786", 20);
            case 124:
                return new C12X8("df9rP", LIZ("aweme_video_luna_playlist_64_V2"), (String) null, "54237442", 20);
            case 125:
                return new C12X8("dSgvt", LIZ("aweme_video_luna_playlist_32_V2"), (String) null, "54237442", 20);
            case 126:
                return new C12X8("dPprN", LIZ("mini_luna_player_diversion_bottom_bar_64_V2"), "107998466", "", "107998466");
            case NitaOptAB.OPEN_ALL /* 127 */:
                return new C12X8("dhx9h", LIZ("mini_luna_player_diversion_bottom_bar_32_V2"), "107998466", "", "107998466");
            case 128:
                return new C12X8("duado", LIZ("aweme_musician_button_64_V2"), (String) null, "1013931266", 20);
            case 129:
                return new C12X8("dxSNW", LIZ("aweme_musician_button_32_V2"), (String) null, "1013931266", 20);
            case 130:
                return new C12X8("dCjes", LIZ("aweme_music_tab_collection_64_V2"), (String) null, "1048798210", 20);
            case 131:
                return new C12X8("dMo3J", LIZ("aweme_music_tab_collection_32_V2"), (String) null, "1048798210", 20);
            case 132:
                return new C12X8("dfs86", LIZ("aweme_trend_detail_btn_64_V2"), (String) null, "36112386", 20);
            case 133:
                return new C12X8("dBFjH", LIZ("aweme_trend_detail_btn_32_V2"), (String) null, "36112386", 20);
            case 134:
                String str68 = null;
                return new C12X8("dPSQx", LIZ("mini_bottom_bar_64_V2"), str68, str68, 28);
            case 135:
                String str69 = null;
                return new C12X8("dVdLQ", LIZ("mini_bottom_bar_32_V2"), str69, str69, 28);
            case 136:
                return new C12X8("drc4e", LIZ("music_card_daily_playlist_64_V2"), (String) null, "81885186", 20);
            case 137:
                return new C12X8("d6Jxj", LIZ("music_card_daily_playlist_32_V2"), (String) null, "81885186", 20);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final String LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click_schema_crosszone_2329_summerdash_litefeed_1_click_schema_lhft_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_2329");
        StringBuilderCache.release(sb);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = str;
        }
        return (String) callScope.getCallResult().value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String LIZJ(String str, String awemeLite) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(awemeLite, "awemeLite");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = str;
        }
        return (String) callScope.getCallResult().value;
    }
}
