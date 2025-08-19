package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.feature.event.FeedPlayEventHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12vi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19955112vi {
    public static final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"enter_homepage_square", "sys_status", "exit_homepage_square", "feed_client_click", "mediumvideo_client_click", "inner_back", "graphic_minidetail_exit", "related_video_page_exit", "click_comment_button", "video_play", "video_play_finish", "video_play_end", "video_play_quality", "video_block", "like", "enter_personal_detail", "enter_personal_homepage", "enter_music_detail", "follow", "click_more_button", "share_video", "post_comment", "dislike", "favourite_video", "enter_tag_detail", "challenge_title_click", "poi_click", "click_back_quit", "feed_request", "feed_request_response", "stay_time", "play_time", "like_cancel", "cancel_favourite_video", "follow_cancel", "click_report", "homepage_follow_notice", "video_title_click", "feed_lynx_holder_load_result", "survey_try_show", "realtime_click", "livesdk_live_window_cover_click", "livesdk_live_window_show", "livesdk_live_window_duration", "livesdk_live_window_play", "poi_click_build", "enter_full_screen", "landscape_mode_entrance_show", "click_landscape_mode_entrance", "landscape_mode_show", "show_search_icon", "search_open_schema", "flash_mob_sticker_show", "enter_flash_mob_detail", "share_to_friend_section_click", "share_to_friend_section_show", "livesdk_live_play", "life_anchor_entrance_show", "anchor_entrance_click", "anchor_entrance_show", "product_entrance_click", "bottom_bar_show", "bottom_bar_click", "livesdk_live_show", "personal_tab_stay_duration", "change_profile_tab", "show_store_entrance", "change_speed_mode", "homepage_hot_slide_up", "homepage_hot_slide_down", "enter_homepage_tab", "progress_range_slide", "pause_time", "quit_silence_mode_show", "quit_silence_mode_click", "mp_show", "mp_click", "mp_enter", "music_follow_anchor_show", "music_follow_anchor_click", "active_adjust_volume", "enter_homepage_ecom", "enter_homepage_followtab", "enter_homepage_fresh", "enter_homepage_hangout", "enter_homepage_life", "refresh_homepage_hot", "enter_homepage_familiar", "enter_video_shoot_page", "enter_homepage_message", "uninstall_page_show", "uninstall_page_click", "listen_aweme_boot_detail", "exit_listen_video", "task_page_visible", "task_page_back", "long_sign_in_pop_show", "long_sign_in_pop_click", "hot_search_video_guide", "dyi_smart_sign", "task_list_show", "do_task_click", "homepage_function_click", "enter_personal_tab", "click_homepage_video_cover", "read_progress_bar_click", "lucky_bag_click", "close_comment", "play_session_events", "livesdk_live_leave", "prf_power_session_report", "leave_personal_detail", "bar_stay_time", "search_back_to_feed", "navigation_bar_click", "homepage_navigation_exit", "task_page_hide", "livesdk_live_duration"});

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static void LIZ(String event, C19948512ue params) {
        String strLIZ;
        String strLIZ2;
        String strLIZ3;
        String strLIZ4;
        String aid;
        String strLIZ5;
        String strLIZ6;
        String strLIZ7;
        String strLIZ8;
        String strLIZ9;
        String strLIZ10;
        String strLIZ11;
        String strLIZ12;
        Object objLIZIZ;
        Object objLIZIZ2;
        String strLIZ13;
        String strLIZ14;
        String strLIZ15;
        String strLIZ16;
        String strLIZ17;
        String strLIZ18;
        String strLIZ19;
        String strLIZ20;
        String strLIZ21;
        String str;
        String strLIZ22;
        String strLIZ23;
        String strLIZ24;
        String strLIZ25;
        String strLIZ26;
        String strLIZ27;
        String strLJIIIZ;
        String str2;
        String strLIZ28;
        String strLIZ29;
        String strLIZ30;
        String strLIZ31;
        String strLIZ32;
        String strLIZ33;
        String strLIZ34;
        User author;
        Aweme awemeLJ;
        String aid2;
        String strLIZ35;
        String strLIZ36;
        String strLIZ37;
        String strLIZ38;
        String strLIZ39;
        User author2;
        User author3;
        String strLIZ40;
        String strLIZ41;
        String strLIZ42;
        String strLIZJ;
        String strLIZ43;
        String strLIZ44;
        User author4;
        String strLIZ45;
        String strLIZ46;
        String strLIZIZ;
        AbstractC19939512tC abstractC19939512tCLJ;
        String strLIZIZ2;
        String strLIZ47;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        int iHashCode = event.hashCode();
        Float fValueOf = Float.valueOf(1.0f);
        switch (iHashCode) {
            case -2110854834:
                if (!event.equals("landscape_mode_entrance_show") || (strLIZ47 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LJIILIIL(C19939612tD.LJ(strLIZ47), "is_landscape_show", 1);
                return;
            case -2099631054:
                if (event.equals("prf_power_session_report")) {
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("prf_power_session_report", params);
                    return;
                }
                return;
            case -2095593002:
                if (event.equals("show_store_entrance")) {
                    String strLJIIIZ2 = params.LJIIIZ("product_count");
                    if (strLJIIIZ2 == null) {
                        strLJIIIZ2 = "0";
                    }
                    if (Intrinsics.areEqual(strLJIIIZ2, "0")) {
                        return;
                    }
                    C19948512ue c19948512ue = new C19948512ue();
                    c19948512ue.LJIIJJI(params.LJIIIZ("author_id"), "author_id");
                    c19948512ue.LJIIJJI(params.LJIIIZ("store_type"), "store_type");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("show_store_entrance", c19948512ue);
                    return;
                }
                return;
            case -2039541956:
                if (event.equals("task_page_visible")) {
                    C19948512ue c19948512ue2 = new C19948512ue();
                    c19948512ue2.LJIIJJI(params.LJIIIZ("enter_from"), "enter_from");
                    c19948512ue2.LJIIJJI(params.LJIIIZ("from_page"), "from_page");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("task_page_visible", c19948512ue2);
                    return;
                }
                return;
            case -1947331341:
                if (event.equals("stay_time") && Intrinsics.areEqual(params.LJIIIZ("enter_from"), "others_homepage") && (strLIZIZ2 = C19948812uh.LIZIZ("feeds_group_id", params)) != null) {
                    int iLJFF = params.LJFF("duration");
                    C19948712ug.LIZ(C19939612tD.LJ(strLIZIZ2), "others_homepage_stay_durations", Integer.valueOf(iLJFF));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleAppLogEvent in event:");
                    sb.append(event);
                    sb.append(", stay_duration = ");
                    sb.append(iLJFF);
                    sb.append(", total_duration = ");
                    AbstractC19939512tC abstractC19939512tCLJ2 = C19939612tD.LJ(strLIZIZ2);
                    sb.append(abstractC19939512tCLJ2 != null ? abstractC19939512tCLJ2.LIZLLL("others_homepage_stay_durations") : null);
                    StringBuilderCache.release(sb);
                    return;
                }
                return;
            case -1944031366:
                if (event.equals("enter_video_shoot_page")) {
                    C19948712ug.LIZ(C19939612tD.LIZLLL(), "enter_video_shoot_page_cnt", 1);
                    C19948712ug.LJIIL(C19939612tD.LIZLLL(), "enter_video_shoot_page_method", params.LJIIIZ("enter_method"));
                    C19948712ug.LJIIL(C19939612tD.LIZLLL(), "enter_video_shoot_page_brightness", params.LJIIIZ("brightness"));
                    C19948512ue c19948512ue3 = new C19948512ue();
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("enter_video_shoot_page", c19948512ue3);
                    return;
                }
                return;
            case -1916895392:
                if (event.equals("refresh_homepage_hot")) {
                    String strLIZ48 = C19948812uh.LIZ(params);
                    if (strLIZ48 != null) {
                        C19948712ug.LIZ(C19939612tD.LJ(strLIZ48), "refresh_homepage_hot_cnt", 1);
                        String strLJIIIZ3 = params.LJIIIZ("refresh_method");
                        if (strLJIIIZ3 != null) {
                            C19948712ug.LJIIL(C19939612tD.LJ(strLIZ48), "refresh_homepage_hot_method", strLJIIIZ3);
                        }
                    }
                    C19948512ue c19948512ue4 = new C19948512ue();
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("refresh_homepage_hot", c19948512ue4);
                    return;
                }
                return;
            case -1886261773:
                if (!event.equals("livesdk_live_window_cover_click") || (abstractC19939512tCLJ = C19939612tD.LJ(params.LJIIIZ("room_id"))) == null) {
                    return;
                }
                abstractC19939512tCLJ.LIZ("live_click", fValueOf, false);
                return;
            case -1877516040:
                if (event.equals("play_time")) {
                    if (Intrinsics.areEqual(params.LJIIIZ("enter_from"), "others_homepage") && (strLIZIZ = C19948812uh.LIZIZ("from_group_id", params)) != null) {
                        int iLJFF2 = params.LJFF("duration");
                        AbstractC19939512tC abstractC19939512tCLJ3 = C19939612tD.LJ(strLIZIZ);
                        C19948712ug.LIZ(abstractC19939512tCLJ3, "others_homepage_play_durations", Integer.valueOf(iLJFF2));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("handleAppLogEvent event:");
                        sb2.append(event);
                        sb2.append(", play_duration = ");
                        sb2.append(iLJFF2);
                        sb2.append(", total_duration = ");
                        sb2.append(abstractC19939512tCLJ3 != null ? abstractC19939512tCLJ3.LIZLLL("others_homepage_play_durations") : null);
                        StringBuilderCache.release(sb2);
                    }
                    AbstractC19939512tC abstractC19939512tCLJ4 = C19939612tD.LJ(C19948812uh.LIZ(params));
                    if (abstractC19939512tCLJ4 != null) {
                        float fLJ = params.LJ("volume_value");
                        if (Math.abs(fLJ) > 1.0E-5d) {
                            abstractC19939512tCLJ4.LJI("volume_value", Float.valueOf(fLJ), false);
                        }
                        abstractC19939512tCLJ4.LJI("start_volume_pct", Float.valueOf(params.LJ("start_volume_pct")), false);
                        abstractC19939512tCLJ4.LJI("end_volume_pct", Float.valueOf(params.LJ("end_volume_pct")), false);
                        return;
                    }
                    return;
                }
                return;
            case -1851339418:
                if (event.equals("enter_personal_homepage")) {
                    if (Intrinsics.areEqual(params.LIZIZ("enter_from"), "homepage_hot")) {
                        C19948712ug.LIZ(C19939612tD.LIZLLL(), "enter_personal_homepage_cnt", 1);
                        C19948712ug.LJIIL(C19939612tD.LIZLLL(), "enter_personal_homepage_method", params.LJIIIZ("enter_method"));
                        C19948712ug.LJIIL(C19939612tD.LIZLLL(), "enter_personal_homepage_dot_type", params.LJIIIZ("dot_type"));
                    }
                    C19948512ue c19948512ue5 = new C19948512ue();
                    c19948512ue5.LJIIJJI(params.LJIIIZ("enter_from"), "enterType");
                    c19948512ue5.LJIIJJI(params.LJIIIZ("dot_type"), "dotType");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("enter_my_tab", c19948512ue5);
                    C19935112sU.LIZ().onNotifyCommonEvent("enter_personal_homepage", c19948512ue5);
                    return;
                }
                return;
            case -1823761389:
                if (event.equals("read_progress_bar_click")) {
                    C19948512ue c19948512ue6 = new C19948512ue();
                    c19948512ue6.LJIIJJI(params.LJIIIZ("enter_from"), "enter_from");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("read_progress_bar_click", c19948512ue6);
                    return;
                }
                return;
            case -1642623552:
                if (!event.equals("post_comment") || (strLIZ46 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ46), "post_comment", 1);
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ46), "feedback_pos", 1);
                C19948712ug.LJIILIIL(C19939612tD.LJ(strLIZ46), "comment_for_bias", 1);
                FeedPlayEventHelper.LIZIZ("play_post_comment", params, null, null, 12);
                return;
            case -1637991017:
                if (!event.equals("click_landscape_mode_entrance") || (strLIZ45 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ45), "click_landscape_entrance_cnt", 1);
                C19948712ug.LJIIL(C19939612tD.LJ(strLIZ45), "landscape_show_enter_method", params.LJIIIZ("enter_method"));
                return;
            case -1617968008:
                if (event.equals("video_play")) {
                    String strLJIIIZ4 = params.LJIIIZ("group_id");
                    String strLJIIIZ5 = params.LJIIIZ("enter_from");
                    String strLJIIIZ6 = params.LJIIIZ("aweme_type");
                    String strLJIIIZ7 = params.LJIIIZ("enter_method");
                    String strLJIIIZ8 = params.LJIIIZ("previous_page");
                    boolean z = Intrinsics.areEqual(strLJIIIZ5, "homepage_square") && Intrinsics.areEqual(strLJIIIZ6, "68");
                    boolean z2 = Intrinsics.areEqual(strLJIIIZ5, "homepage_hangout") && Intrinsics.areEqual(strLJIIIZ6, "68");
                    boolean z3 = Intrinsics.areEqual(strLJIIIZ5, "related_video_page") && (Intrinsics.areEqual(strLJIIIZ8, "homepage_mediumvideo") || Intrinsics.areEqual(strLJIIIZ7, "homepage_mediumvideo"));
                    if (!z2 && !z && !z3) {
                        if (Intrinsics.areEqual(strLJIIIZ5, "personal_homepage")) {
                            C19948512ue c19948512ue7 = new C19948512ue();
                            MLCommonService.Companion.getClass();
                            C19935112sU.LIZ().onNotifyCommonEvent("play_personal_homepage_video", c19948512ue7);
                            return;
                        }
                        return;
                    }
                    Aweme awemeLIZ = C19948912ui.LIZ(strLJIIIZ4);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("handleAppLogEvent C2 photo watch event:");
                    sb3.append(event);
                    sb3.append(" awemeId:");
                    sb3.append(strLJIIIZ4);
                    sb3.append(" enterType:");
                    sb3.append(strLJIIIZ5);
                    sb3.append(" nickname:");
                    sb3.append((awemeLIZ == null || (author4 = awemeLIZ.getAuthor()) == null) ? null : author4.getNickname());
                    StringBuilderCache.release(sb3);
                    C19948512ue c19948512ueLIZIZ = C19947612uV.LIZIZ(awemeLIZ, strLJIIIZ5);
                    c19948512ueLIZIZ.LJIIJJI(strLJIIIZ4, "awemeId");
                    c19948512ueLIZIZ.LJIIJJI(strLJIIIZ6, "aweme_type");
                    c19948512ueLIZIZ.LJIIJJI(params.LJIIIZ("author_id"), "author_id");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("play_first_frame", c19948512ueLIZIZ);
                    return;
                }
                return;
            case -1604165569:
                if (event.equals("life_anchor_entrance_show") && (strLIZ44 = C19948812uh.LIZ(params)) != null && Intrinsics.areEqual(params.LJIIIZ("anchor_type"), "poi")) {
                    C19948712ug.LJIILIIL(C19939612tD.LJ(strLIZ44), "is_poi_show", 1);
                    return;
                }
                return;
            case -1536128493:
                if (event.equals("homepage_hot_slide_down")) {
                    C19948712ug.LIZ(C19939612tD.LJ(params.LJIIIZ("aweme_id")), "homepage_hot_slide_down_cnt", 1);
                    return;
                }
                return;
            case -1521266859:
                if (event.equals("uninstall_page_click")) {
                    String strLIZ49 = C19948812uh.LIZ(params);
                    if (strLIZ49 != null) {
                        C19948712ug.LIZ(C19939612tD.LJ(strLIZ49), "uninstall_page_click_cnt", 1);
                    }
                    C19948512ue c19948512ue8 = new C19948512ue();
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("uninstall_page_click", c19948512ue8);
                    return;
                }
                return;
            case -1459008966:
                if (!event.equals("quit_silence_mode_click") || (strLIZ43 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ43), "quit_silence_mode_click_cnt", 1);
                return;
            case -1443427545:
                if (event.equals("enter_homepage_square")) {
                    String strLIZ50 = C19948812uh.LIZ(params);
                    if (strLIZ50 != null) {
                        C19948712ug.LIZ(C19939612tD.LJ(strLIZ50), "enter_homepage_square_cnt", 1);
                    }
                    C19948512ue c19948512ue9 = new C19948512ue();
                    c19948512ue9.LJIIJJI(params.LJIIIZ("enter_from"), "enterType");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("enter_homepage_square", c19948512ue9);
                    return;
                }
                return;
            case -1408751467:
                if (event.equals("homepage_follow_notice")) {
                    C19948512ue c19948512ue10 = new C19948512ue();
                    c19948512ue10.LJIIJJI(params.LJIIIZ("enter_from"), "enterType");
                    c19948512ue10.LJIIJJI(params.LJIIIZ("action_type"), "action_type");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("homepage_follow_notice", c19948512ue10);
                    return;
                }
                return;
            case -1408181836:
                if (event.equals("realtime_click") && TextUtils.equals(ProfileManager.VERSION, params.LJIIIZ("is_ad_event")) && (strLIZJ = C19948812uh.LIZJ(params)) != null) {
                    C19948712ug.LIZ(C19939612tD.LJ(strLIZJ), "ad_click", fValueOf);
                    return;
                }
                return;
            case -1390702086:
                if (event.equals("lucky_bag_click")) {
                    C19948512ue c19948512ue11 = new C19948512ue();
                    c19948512ue11.LJIIJJI(params.LJIIIZ("enter_from"), "enter_from");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("lucky_bag_click", c19948512ue11);
                    return;
                }
                return;
            case -1330248535:
                if (event.equals("click_comment_button")) {
                    String strLIZ51 = C19948812uh.LIZ(params);
                    if (strLIZ51 != null) {
                        C19948712ug.LIZ(C19939612tD.LJ(strLIZ51), UGCMonitor.EVENT_COMMENT, fValueOf);
                        C19948712ug.LJIILIIL(C19939612tD.LJ(strLIZ51), "click_comment_for_bias", 1);
                    }
                    FeedPlayEventHelper.LIZIZ("enter_comment_board", params, null, null, 12);
                    return;
                }
                return;
            case -1311716065:
                if (!event.equals("search_open_schema") || (strLIZ42 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LJIILIIL(C19939612tD.LJ(strLIZ42), "search_icon_click_cnt", 1);
                C19948512ue c19948512ue12 = new C19948512ue();
                c19948512ue12.LJIIJJI(params.LJIIIZ("enter_from"), "enter_from");
                MLCommonService.Companion.getClass();
                C19935112sU.LIZ().onNotifyCommonEvent("search_open_schema", c19948512ue12);
                return;
            case -1268958287:
                if (!event.equals("follow") || (strLIZ41 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ41), "follow", fValueOf);
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ41), "feedback_follow", 1);
                C19948712ug.LJIILIIL(C19939612tD.LJ(strLIZ41), "follow_for_bias", 1);
                FeedPlayEventHelper.LIZIZ("play_follow", params, null, null, 12);
                return;
            case -1250378328:
                if (event.equals("leave_personal_detail")) {
                    C19948512ue c19948512ue13 = new C19948512ue();
                    c19948512ue13.LJIIJJI(params.LJIIIZ("previous_page"), "previous_page");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("leave_personal_detail", c19948512ue13);
                    return;
                }
                return;
            case -1213756323:
                if (!event.equals("enter_tag_detail") || (strLIZ40 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ40), "enter_tag", fValueOf);
                return;
            case -1182871609:
                if (event.equals("bar_stay_time")) {
                    C19948512ue c19948512ue14 = new C19948512ue();
                    c19948512ue14.LJIIJJI(params.LJIIIZ("bar_name"), "bar_name");
                    c19948512ue14.LJIIJJI(params.LJIIIZ("enter_from"), "enter_from");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("bar_stay_time", c19948512ue14);
                    return;
                }
                return;
            case -1128149087:
                if (event.equals("livesdk_live_window_play")) {
                    String strLJIIIZ9 = params.LJIIIZ("room_id");
                    Aweme awemeLIZ2 = C19948912ui.LIZ(strLJIIIZ9);
                    if (awemeLIZ2 != null) {
                        C19936912sm.LIZIZ(awemeLIZ2, params.LJIIIZ("enter_from_merge"));
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(event);
                    sb4.append(" roomId:");
                    sb4.append(strLJIIIZ9);
                    sb4.append(' ');
                    sb4.append(awemeLIZ2 != null ? awemeLIZ2.getAid() : null);
                    sb4.append('-');
                    sb4.append((awemeLIZ2 == null || (author3 = awemeLIZ2.getAuthor()) == null) ? null : author3.getNickname());
                    StringBuilderCache.release(sb4);
                    return;
                }
                return;
            case -1128063126:
                if (event.equals("livesdk_live_window_show")) {
                    String strLJIIIZ10 = params.LJIIIZ("room_id");
                    Aweme awemeLIZ3 = C19948912ui.LIZ(strLJIIIZ10);
                    String strLIZ52 = C19948812uh.LIZ(params);
                    if (strLIZ52 != null) {
                        C19948712ug.LJIILIIL(C19939612tD.LJ(strLIZ52), "is_live_window_show", 1);
                    }
                    if (awemeLIZ3 != null) {
                        C19936912sm.LIZJ(awemeLIZ3, params.LJIIIZ("enter_from_merge"));
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(event);
                    sb5.append(" roomId:");
                    sb5.append(strLJIIIZ10);
                    sb5.append(' ');
                    sb5.append(awemeLIZ3 != null ? awemeLIZ3.getAid() : null);
                    sb5.append('-');
                    sb5.append((awemeLIZ3 == null || (author2 = awemeLIZ3.getAuthor()) == null) ? null : author2.getNickname());
                    StringBuilderCache.release(sb5);
                    return;
                }
                return;
            case -1116740112:
                if (event.equals("change_profile_tab")) {
                    C19948512ue c19948512ue15 = new C19948512ue();
                    c19948512ue15.LJIIJJI(params.LJIIIZ("tab_name"), "tab_name");
                    c19948512ue15.LJIIJJI(params.LJIIIZ("enter_from"), "enter_from");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("change_profile_tab", c19948512ue15);
                    return;
                }
                return;
            case -1115849514:
                if (!event.equals("livesdk_live_duration") || params.LIZIZ("room_id") == null) {
                    return;
                }
                C19948512ue c19948512ue16 = new C19948512ue();
                c19948512ue16.LJIIJJI(params.LJIIIZ("leave_type"), "leave_type");
                MLCommonService.Companion.getClass();
                C19935112sU.LIZ().onNotifyCommonEvent("livesdk_live_duration", c19948512ue16);
                return;
            case -1115125979:
                if (!event.equals("click_more_button") || (strLIZ39 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ39), "share", fValueOf);
                FeedPlayEventHelper.LIZIZ("play_share", params, null, null, 12);
                return;
            case -1052297754:
                if (event.equals("long_sign_in_pop_show")) {
                    C19948512ue c19948512ue17 = new C19948512ue();
                    c19948512ue17.LJIIJJI(params.LJIIIZ("enter_from"), "enter_from");
                    c19948512ue17.LJIIJJI(params.LIZLLL("is_auto_show"), "is_auto_show");
                    c19948512ue17.LJIIJJI(params.LJIIIZ("is_sign_in"), "is_sign_in");
                    c19948512ue17.LJIIJJI(params.LJIIIZ(Scene.SCENE_SERVICE), Scene.SCENE_SERVICE);
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("long_sign_in_pop_show", c19948512ue17);
                    return;
                }
                return;
            case -959224892:
                if (event.equals("task_list_show")) {
                    C19948512ue c19948512ue18 = new C19948512ue();
                    c19948512ue18.LJIIJJI(params.LJIIIZ("enter_from"), "enter_from");
                    c19948512ue18.LJIIJJI(params.LJIIIZ("task_id"), "task_id");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("task_list_show", c19948512ue18);
                    return;
                }
                return;
            case -911017139:
                if (event.equals("play_session_events")) {
                    AbstractC19939512tC abstractC19939512tCLIZJ = C19939612tD.LIZJ(C19948812uh.LIZ(params));
                    C19948712ug.LJIILIIL(abstractC19939512tCLIZJ, "sr_per_effect_average_time", Float.valueOf(params.LJ("sr_per_effect_average_time")));
                    C19948712ug.LJIIL(abstractC19939512tCLIZJ, "eff_avrtime", params.LJIIIZ("eff_avrtime"));
                    C19940912tQ.b.getClass();
                    if (C19940912tQ.LJIIJJI()) {
                        C19948712ug.LJIILIIL(abstractC19939512tCLIZJ, "vpq_internet_speed", Integer.valueOf(params.LJFF("vpq_internet_speed")));
                        C19948712ug.LJIILIIL(abstractC19939512tCLIZJ, "vpe_internet_speed", Integer.valueOf(params.LJFF("vpe_internet_speed")));
                        C19948712ug.LJIILIIL(abstractC19939512tCLIZJ, "internet_speed_avg", Integer.valueOf(params.LJFF("internet_speed_avg")));
                        C19948712ug.LJIILIIL(abstractC19939512tCLIZJ, "internet_speed_first", Integer.valueOf(params.LJFF("internet_speed_first")));
                    }
                    C19948712ug.LJIILIIL(abstractC19939512tCLIZJ, "loudness_target", Float.valueOf(params.LJ("loudness_target")));
                    return;
                }
                return;
            case -795864119:
                if (!event.equals("enter_personal_detail") || (strLIZ38 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ38), "head", fValueOf);
                C19948712ug.LJIILIIL(C19939612tD.LJ(strLIZ38), "head_for_bias", 1);
                C19948512ue c19948512ue19 = new C19948512ue();
                c19948512ue19.LJIIJJI(params.LJIIIZ("enter_from"), "enterType");
                c19948512ue19.LJIIJJI(params.LJIIIZ("group_id"), "awemeId");
                c19948512ue19.LJIIJJI(params.LJIIIZ("author_id"), "authorId");
                c19948512ue19.LJIIJJI(params.LJIIIZ("to_user_id"), "toUserId");
                MLCommonService.Companion.getClass();
                C19935112sU.LIZ().onNotifyCommonEvent("enter_personal_detail", c19948512ue19);
                return;
            case -776299127:
                if (!event.equals("anchor_entrance_click") || (strLIZ37 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ37), "anchor_click_cnt", 1);
                C19948712ug.LJIIL(C19939612tD.LJ(strLIZ37), "anchor_enter_method", params.LJIIIZ("enter_method"));
                return;
            case -773966155:
                if (event.equals("livesdk_live_leave")) {
                    C19948512ue c19948512ue20 = new C19948512ue();
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("livesdk_live_leave", c19948512ue20);
                    return;
                }
                return;
            case -766809846:
                if (!event.equals("feed_lynx_holder_load_result")) {
                    return;
                }
                break;
            case -698122762:
                if (event.equals("related_video_page_exit")) {
                    String strLJIIIZ11 = params.LJIIIZ("enter_from");
                    String strLJIIIZ12 = params.LJIIIZ("ancestor_enter_method");
                    if (Intrinsics.areEqual(strLJIIIZ11, "related_video_page") && Intrinsics.areEqual(strLJIIIZ12, "homepage_mediumvideo")) {
                        C19948512ue c19948512ue21 = new C19948512ue();
                        c19948512ue21.LJIIJJI(strLJIIIZ11, "enterType");
                        c19948512ue21.LJIIJJI("video_detail", "page_type");
                        MLCommonService.Companion.getClass();
                        C19935112sU.LIZ().onNotifyCommonEvent("long_video_inner_back", c19948512ue21);
                        return;
                    }
                    return;
                }
                return;
            case -547652323:
                if (!event.equals("progress_range_slide") || (strLIZ36 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ36), "progress_range_slide_cnt", 1);
                return;
            case -506346108:
                if (event.equals("exit_listen_video")) {
                    C19948512ue c19948512ue22 = new C19948512ue();
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("exit_listen_video", c19948512ue22);
                    return;
                }
                return;
            case -485772294:
                if (event.equals("enter_homepage_followtab")) {
                    String strLIZ53 = C19948812uh.LIZ(params);
                    if (strLIZ53 != null) {
                        C19948712ug.LIZ(C19939612tD.LJ(strLIZ53), "enter_homepage_followtab_cnt", 1);
                        String strLJIIIZ13 = params.LJIIIZ("enter_method");
                        if (strLJIIIZ13 != null) {
                            C19948712ug.LJIIL(C19939612tD.LJ(strLIZ53), "enter_homepage_followtab_method", strLJIIIZ13);
                            C19948712ug.LJIIL(C19939612tD.LJ(strLIZ53), "enter_homepage_followtab_notice_type", params.LJIIIZ("notice_type"));
                            C19948712ug.LJIIL(C19939612tD.LJ(strLIZ53), "enter_homepage_followtab_order", params.LJIIIZ("tab_order"));
                        }
                    }
                    C19948512ue c19948512ue23 = new C19948512ue();
                    c19948512ue23.LJIIJJI(params.LJIIIZ("group_id"), "group_id");
                    c19948512ue23.LJIIJJI(params.LJIIIZ("notice_type"), "notice_type");
                    c19948512ue23.LJIIJJI(params.LJIIIZ("enter_from"), "enterType");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("enter_homepage_followtab", c19948512ue23);
                    return;
                }
                return;
            case -407159388:
                if (event.equals("sys_status")) {
                    C19950012ut.LIZIZ.getClass();
                    if (Intrinsics.areEqual(C19950012ut.LJIIJ(), "square")) {
                        C19948512ue c19948512ue24 = new C19948512ue();
                        c19948512ue24.LJIIJJI(params.LJIIIZ("page_type"), "page_type");
                        c19948512ue24.LJIIJJI(params.LJIIIZ("enter_from"), "enterType");
                        MLCommonService.Companion.getClass();
                        C19935112sU.LIZ().onNotifyCommonEvent("enter_homepage_square", c19948512ue24);
                        return;
                    }
                    return;
                }
                return;
            case -405326491:
                if (!event.equals("favourite_video") || (strLIZ35 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ35), "favorite", fValueOf);
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ35), "feedback_favourite", 1);
                FeedPlayEventHelper.LIZIZ("play_favourite", params, null, null, 12);
                return;
            case -399362275:
                if (event.equals("enter_personal_tab")) {
                    C19948512ue c19948512ue25 = new C19948512ue();
                    c19948512ue25.LJIIJJI(params.LJIIIZ("enter_from"), "enter_from");
                    c19948512ue25.LJIIJJI(params.LJIIIZ("tab_id"), "tab_id");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("enter_personal_tab", c19948512ue25);
                    return;
                }
                return;
            case -392822546:
                if (!event.equals("feed_request") || (awemeLJ = C19948912ui.LJ()) == null || (aid2 = awemeLJ.getAid()) == null) {
                    return;
                }
                if (Intrinsics.areEqual(params.LJIIIZ("request_method"), "load_more")) {
                    C19948912ui.LJIIZILJ(System.currentTimeMillis());
                    AbstractC19939512tC abstractC19939512tCLJ5 = C19939612tD.LJ(aid2);
                    if (abstractC19939512tCLJ5 != null) {
                        abstractC19939512tCLJ5.LJJIIJ();
                    }
                    C19948912ui.LJIILL(aid2);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("event:");
                    sb6.append(event);
                    sb6.append(", aid:");
                    sb6.append(aid2);
                    sb6.append(" sent loadmore request isStartLoadmore:");
                    sb6.append(abstractC19939512tCLJ5 != null ? Integer.valueOf(abstractC19939512tCLJ5.LJJIFFI()) : null);
                    StringBuilderCache.release(sb6);
                }
                C19948912ui.LJIJ(aid2);
                C19948912ui.LJIJI(params.LJIIIZ("request_method"));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("event:");
                sb7.append(event);
                sb7.append(", aid:");
                sb7.append(aid2);
                sb7.append(" request_method:");
                sb7.append(params.LJIIIZ("request_method"));
                sb7.append(" lastRefreshType:");
                sb7.append(C19948912ui.LJIIJ());
                StringBuilderCache.release(sb7);
                return;
            case -346218984:
                if (event.equals("homepage_navigation_exit")) {
                    C19948512ue c19948512ue26 = new C19948512ue();
                    c19948512ue26.LJIIJJI(params.LJIIIZ("show_page"), "show_page");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("homepage_navigation_exit", c19948512ue26);
                    return;
                }
                return;
            case -207080162:
                if (event.equals("dyi_smart_sign")) {
                    C19948512ue c19948512ue27 = new C19948512ue();
                    c19948512ue27.LJIIJJI(params.LJIIIZ("step"), "step");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("dyi_smart_sign", c19948512ue27);
                    return;
                }
                return;
            case -74476671:
                if (event.equals("livesdk_live_window_duration")) {
                    String strLJIIIZ14 = params.LJIIIZ("room_id");
                    Aweme awemeLIZ4 = C19948912ui.LIZ(strLJIIIZ14);
                    if (awemeLIZ4 != null) {
                        String strLJIIIZ15 = params.LJIIIZ("enter_from_merge");
                        int iLIZLLL = C19948812uh.LIZLLL(params);
                        if (iLIZLLL > 0) {
                            C19936912sm.LIZ(awemeLIZ4, iLIZLLL, strLJIIIZ15);
                        }
                        C19936912sm.LIZLLL(C19948912ui.LJ(), strLJIIIZ14, strLJIIIZ15);
                        C19948512ue c19948512ue28 = new C19948512ue();
                        MLCommonService.Companion.getClass();
                        C19935112sU.LIZ().onNotifyCommonEvent("livesdk_live_window_duration", c19948512ue28);
                    }
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append(event);
                    sb8.append(" roomId:");
                    sb8.append(strLJIIIZ14);
                    sb8.append(' ');
                    sb8.append(awemeLIZ4 != null ? awemeLIZ4.getAid() : null);
                    sb8.append('-');
                    sb8.append((awemeLIZ4 == null || (author = awemeLIZ4.getAuthor()) == null) ? null : author.getNickname());
                    StringBuilderCache.release(sb8);
                    return;
                }
                return;
            case -47173770:
                if (event.equals("pause_time") && Intrinsics.areEqual(params.LJIIIZ("enter_from"), "homepage_hot") && (strLIZ34 = C19948812uh.LIZ(params)) != null) {
                    C19948712ug.LIZ(C19939612tD.LJ(strLIZ34), "pause_duration", Float.valueOf(params.LJ("duration")));
                    C19948712ug.LJIIL(C19939612tD.LJ(strLIZ34), "pause_method", params.LJIIIZ("enter_method"));
                    return;
                }
                return;
            case -17674694:
                if (!event.equals("video_play_finish") || (strLIZ33 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ33), "finish", fValueOf);
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ33), "feedback_finish", 1);
                C19948712ug.LJIILIIL(C19939612tD.LJ(strLIZ33), "finish_for_bias", 1);
                return;
            case 3321751:
                if (!event.equals("like") || (strLIZ32 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ32), "like", fValueOf);
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ32), "feedback_like", 1);
                C19948712ug.LJIILIIL(C19939612tD.LJ(strLIZ32), "like_for_bias", 1);
                FeedPlayEventHelper.LIZIZ("play_like", params, null, null, 12);
                return;
            case 79994340:
                if (event.equals("enter_homepage_fresh")) {
                    C19948712ug.LIZ(C19939612tD.LIZLLL(), "enter_homepage_fresh_cnt", 1);
                    C19948712ug.LJIIL(C19939612tD.LIZLLL(), "enter_homepage_freshtab_method", params.LJIIIZ("enter_method"));
                    C19948712ug.LJIIL(C19939612tD.LIZLLL(), "enter_homepage_freshtab_tab_name", params.LJIIIZ("tab_name"));
                    C19948712ug.LJIIL(C19939612tD.LIZLLL(), "enter_homepage_freshtab_tab_order", params.LJIIIZ("tab_order"));
                    C19948512ue c19948512ue29 = new C19948512ue();
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("enter_homepage_fresh", c19948512ue29);
                    return;
                }
                return;
            case 123482092:
                if (!event.equals("mp_click") || (strLIZ31 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                if (Intrinsics.areEqual(params.LJIIIZ("_param_for_special"), "micro_game")) {
                    C19948712ug.LIZ(C19939612tD.LJ(strLIZ31), "game_click_cnt", 1);
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ31), "mp_click_cnt", 1);
                return;
            case 125399356:
                if (event.equals("mp_enter") && (strLIZ30 = C19948812uh.LIZ(params)) != null && Intrinsics.areEqual(params.LJIIIZ("_param_for_special"), "micro_game")) {
                    C19948712ug.LIZ(C19939612tD.LJ(strLIZ30), "game_enter_cnt", 1);
                    return;
                }
                return;
            case 150527558:
                if (!event.equals("survey_try_show")) {
                    return;
                }
                break;
            case 152352081:
                if (event.equals("personal_tab_stay_duration")) {
                    C19948512ue c19948512ue30 = new C19948512ue();
                    c19948512ue30.LJIIJJI(params.LJIIIZ("tab_id"), "tab_id");
                    c19948512ue30.LJIIJJI(Float.valueOf(params.LJ("duration")), "duration");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("personal_tab_stay_duration", c19948512ue30);
                    return;
                }
                return;
            case 155665584:
                if (event.equals("click_back_quit")) {
                    boolean zEquals = TextUtils.equals(params.LJIIIZ("is_quit"), ProfileManager.VERSION);
                    long jLJII = params.LJII("time_gap");
                    C19948512ue c19948512ue31 = new C19948512ue();
                    c19948512ue31.LJIIJJI(Boolean.valueOf(zEquals), "is_quit");
                    c19948512ue31.LJIIJJI(Long.valueOf(jLJII), "time_gap");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("click_back_quit", c19948512ue31);
                    if (zEquals) {
                        C19935112sU.LIZ().onAppBackQuit();
                        return;
                    }
                    return;
                }
                return;
            case 174629984:
                if (event.equals("prf_weak_net_status")) {
                    C19940912tQ.b.getClass();
                    if (C19940912tQ.LJIIJJI()) {
                        C19948712ug.LIZ(C19939612tD.LIZLLL(), "enter_weak_net_cnt", 1);
                        return;
                    }
                    return;
                }
                return;
            case 200932120:
                if (event.equals("close_comment")) {
                    C19948512ue c19948512ue32 = new C19948512ue();
                    c19948512ue32.LJIIJJI(params.LJIIIZ("enter_from"), "enter_from");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("close_comment", c19948512ue32);
                    return;
                }
                return;
            case 239764896:
                if (!event.equals("cancel_favourite_video") || (strLIZ29 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ29), "favourite_cancel", 1);
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ29), "feedback_favourite", -1);
                return;
            case 241086145:
                if (event.equals("search_back_to_feed")) {
                    C19948512ue c19948512ue33 = new C19948512ue();
                    c19948512ue33.LJIIJJI(params.LJIIIZ("last_page"), "last_page");
                    c19948512ue33.LJIIJJI(params.LJIIIZ("enter_from"), "enter_from");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("search_back_to_feed", c19948512ue33);
                    return;
                }
                return;
            case 258800258:
                if (event.equals("do_task_click")) {
                    C19948512ue c19948512ue34 = new C19948512ue();
                    c19948512ue34.LJIIJJI(params.LJIIIZ("enter_from"), "enter_from");
                    c19948512ue34.LJIIJJI(params.LJIIIZ("task_id"), "task_id");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("do_task_click", c19948512ue34);
                    return;
                }
                return;
            case 282427540:
                if (!event.equals("video_play_end") || (strLIZ28 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                AbstractC19939512tC abstractC19939512tCLJ6 = C19939612tD.LJ(strLIZ28);
                C19948712ug.LJIILIIL(abstractC19939512tCLJ6, "cache_size", Integer.valueOf(params.LJFF("cache_size")));
                C19948712ug.LJIILIIL(abstractC19939512tCLJ6, "play_duration", Integer.valueOf(params.LJFF("play_duration")));
                C19948712ug.LJIILIIL(abstractC19939512tCLJ6, "video_duration", Integer.valueOf(params.LJFF("vduration")));
                C19948712ug.LJIILIIL(abstractC19939512tCLJ6, "play_size", Integer.valueOf(params.LJFF("play_bitrate")));
                int iLJFF3 = params.LJFF("is_super_resolution");
                C19948712ug.LJIILIIL(abstractC19939512tCLJ6, "is_super_resolution", Integer.valueOf(iLJFF3));
                C19948712ug.LJIILIIL(abstractC19939512tCLJ6, "play_complete_for_bias", Float.valueOf(params.LJFF("vduration") == 0 ? Float.MAX_VALUE : params.LJ("play_duration") / params.LJ("vduration")));
                if (iLJFF3 != 0) {
                    C19948712ug.LJIILIIL(abstractC19939512tCLJ6, "super_resolution_type", Float.valueOf(params.LJ("super_resolution_type")));
                }
                C19940912tQ.b.getClass();
                if (C19940912tQ.LJIIJ()) {
                    C19948712ug.LJIIL(abstractC19939512tCLJ6, "gc_count", C1277440jEp.LIZ("art.gc.gc-count"));
                    C19948712ug.LJIIL(abstractC19939512tCLJ6, "gc_block_count", C1277440jEp.LIZ("art.gc.blocking-gc-count"));
                    C19948712ug.LJIIL(abstractC19939512tCLJ6, "gc_time", C1277440jEp.LIZ("art.gc.gc-time"));
                    C19948712ug.LJIIL(abstractC19939512tCLJ6, "gc_block_time", C1277440jEp.LIZ("art.gc.blocking-gc-time"));
                    C19948712ug.LJIIL(abstractC19939512tCLJ6, "gc_bytes_allocated", C1277440jEp.LIZ("art.gc.bytes-allocated"));
                    C19948712ug.LJIIL(abstractC19939512tCLJ6, "gc_bytes_freed", C1277440jEp.LIZ("art.gc.bytes-freed"));
                }
                C19948512ue c19948512ueLIZJ = C19947612uV.LIZJ(strLIZ28);
                c19948512ueLIZJ.LJIIJJI(params.LJIIIZ("enter_from"), "enterType");
                c19948512ueLIZJ.LJIIJJI(Integer.valueOf(params.LJFF("play_duration")), "play_duration");
                MLCommonService.Companion.getClass();
                C19935112sU.LIZ().onNotifyCommonEvent("video_play_end", c19948512ueLIZJ);
                return;
            case 288484629:
                if (event.equals("feed_client_click")) {
                    C19948512ue c19948512ueLIZJ2 = C19947612uV.LIZJ(params.LJIIIZ("group_id"));
                    String strLJIIIZ16 = params.LJIIIZ("enter_from");
                    c19948512ueLIZJ2.LJIIJJI(strLJIIIZ16, "enterType");
                    c19948512ueLIZJ2.LJIIJJI(params.LJIIIZ("client_rank"), "client_rank");
                    c19948512ueLIZJ2.LJIIJJI(params.LJIIIZ("card_type"), "card_type");
                    c19948512ueLIZJ2.LJIIJJI(params.LJIIIZ("aweme_type"), "aweme_type");
                    c19948512ueLIZJ2.LJIIJJI(params.LJIIIZ("author_id"), "author_id");
                    if (Intrinsics.areEqual(strLJIIIZ16, "homepage_square")) {
                        str2 = "square_inner_in";
                    } else if (!Intrinsics.areEqual(strLJIIIZ16, "homepage_hangout")) {
                        return;
                    } else {
                        str2 = "hangout_inner_in";
                    }
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent(str2, c19948512ueLIZJ2);
                    return;
                }
                return;
            case 339968829:
                if (!event.equals("bottom_bar_show") || (strLIZ27 = C19948812uh.LIZ(params)) == null || (strLJIIIZ = params.LJIIIZ("bar_name")) == null) {
                    return;
                }
                C19948712ug.LJIIL(C19939612tD.LJ(strLIZ27), "bottom_bar_show_name", strLJIIIZ);
                C19948712ug.LJIIL(C19939612tD.LJ(strLIZ27), "bottom_bar_anchor_type", params.LJIIIZ("anchor_type"));
                return;
            case 354154161:
                if (!event.equals("share_to_friend_section_click") || (strLIZ26 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ26), "share_to_friend_click_cnt", 1);
                return;
            case 409478171:
                if (!event.equals("share_video") || (strLIZ25 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ25), "feedback_pos", 1);
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ25), "share_video_cnt", fValueOf);
                C19948712ug.LJIILIIL(C19939612tD.LJ(strLIZ25), "share_for_bias", 1);
                C19948712ug.LJIIL(C19939612tD.LJ(strLIZ25), "share_video_enter_method", params.LJIIIZ("enter_method"));
                return;
            case 505976441:
                if (event.equals("click_homepage_video_cover")) {
                    C19948512ue c19948512ue35 = new C19948512ue();
                    c19948512ue35.LJIIJJI(params.LJIIIZ("enter_from"), "enter_from");
                    c19948512ue35.LJIIJJI(params.LJIIIZ("tab_name"), "tab_name");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("click_homepage_video_cover", c19948512ue35);
                    return;
                }
                return;
            case 552900296:
                if (!event.equals("follow_cancel") || (strLIZ24 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ24), "follow_cacel", 1);
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ24), "feedback_follow", -1);
                return;
            case 664716235:
                if (event.equals("click_report")) {
                    String strLJIIIZ17 = params.LJIIIZ("group_id");
                    if (strLJIIIZ17 == null) {
                        strLJIIIZ17 = "";
                    }
                    if (Intrinsics.areEqual(strLJIIIZ17, "") && (strLJIIIZ17 = params.LJIIIZ("from_group_id")) == null) {
                        strLJIIIZ17 = "";
                    }
                    if (Intrinsics.areEqual(strLJIIIZ17, "")) {
                        return;
                    }
                    C19948712ug.LIZ(C19939612tD.LJ(strLJIIIZ17), "click_report_cnt", 1);
                    C19948712ug.LIZ(C19939612tD.LJ(strLJIIIZ17), "feedback_strong_neg", 1);
                    return;
                }
                return;
            case 689637773:
                if (event.equals("mediumvideo_client_click") && Intrinsics.areEqual(params.LJIIIZ("enter_from"), "homepage_mediumvideo")) {
                    C19948512ue c19948512ueLIZJ3 = C19947612uV.LIZJ(params.LJIIIZ("group_id"));
                    c19948512ueLIZJ3.LJIIJJI(params.LJIIIZ("enter_from"), "enterType");
                    c19948512ueLIZJ3.LJIIJJI(params.LJIIIZ("data_type"), "data_type");
                    c19948512ueLIZJ3.LJIIJJI(params.LJIIIZ("card_type"), "card_type");
                    c19948512ueLIZJ3.LJIIJJI(params.LJIIIZ("aweme_type"), "aweme_type");
                    c19948512ueLIZJ3.LJIIJJI(params.LJIIIZ("author_id"), "author_id");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("long_video_inner_in", c19948512ueLIZJ3);
                    return;
                }
                return;
            case 776378383:
                if (!event.equals("product_entrance_click") || (strLIZ23 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948512ue c19948512ueLIZJ4 = C19947612uV.LIZJ(strLIZ23);
                c19948512ueLIZJ4.LJIIJJI(params.LJIIIZ("enter_from"), "enterType");
                c19948512ueLIZJ4.LJIIJJI(params.LJIIIZ("ecom_entrance_form"), "ecom_entrance_form");
                c19948512ueLIZJ4.LJIIJJI(params.LJIIIZ("commodity_type"), "commodity_type");
                MLCommonService.Companion.getClass();
                C19935112sU.LIZ().onNotifyCommonEvent("ecom_anchor_click", c19948512ueLIZJ4);
                return;
            case 777039438:
                if (event.equals("listen_aweme_boot_detail")) {
                    C19948512ue c19948512ue36 = new C19948512ue();
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("enter_listen_video", c19948512ue36);
                    return;
                }
                return;
            case 806715100:
                if (!event.equals("anchor_entrance_show") || (strLIZ22 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LJIILIIL(C19939612tD.LJ(strLIZ22), "is_anchor_show", 1);
                C19948712ug.LJIIL(C19939612tD.LJ(strLIZ22), "anchor_title", params.LJIIIZ("anchor_title"));
                C19948712ug.LJIIL(C19939612tD.LJ(strLIZ22), "anchor_title_tag", params.LJIIIZ("anchor_title_tag"));
                C19948712ug.LJIIL(C19939612tD.LJ(strLIZ22), "anchor_type2", params.LJIIIZ("anchor_type"));
                return;
            case 823063856:
                if (event.equals("inner_back")) {
                    String strLJIIIZ18 = params.LJIIIZ("enter_from");
                    C19948512ue c19948512ue37 = new C19948512ue();
                    c19948512ue37.LJIIJJI(strLJIIIZ18, "enterType");
                    c19948512ue37.LJIIJJI(params.LJIIIZ("page_type"), "page_type");
                    if (strLJIIIZ18 != null) {
                        switch (strLJIIIZ18.hashCode()) {
                            case -1763074219:
                                if (!strLJIIIZ18.equals("homepage_mediumvideo")) {
                                }
                                str = "long_video_inner_back";
                                MLCommonService.Companion.getClass();
                                C19935112sU.LIZ().onNotifyCommonEvent(str, c19948512ue37);
                                break;
                            case -1177589712:
                                if (!strLJIIIZ18.equals("compilation_play")) {
                                }
                                str = "long_video_inner_back";
                                MLCommonService.Companion.getClass();
                                C19935112sU.LIZ().onNotifyCommonEvent(str, c19948512ue37);
                                break;
                            case -896835954:
                                if (strLJIIIZ18.equals("homepage_square")) {
                                    str = "square_inner_back";
                                    MLCommonService.Companion.getClass();
                                    C19935112sU.LIZ().onNotifyCommonEvent(str, c19948512ue37);
                                    break;
                                }
                                break;
                            case 625896011:
                                if (strLJIIIZ18.equals("homepage_hangout")) {
                                    str = "hangout_inner_back";
                                    MLCommonService.Companion.getClass();
                                    C19935112sU.LIZ().onNotifyCommonEvent(str, c19948512ue37);
                                    break;
                                }
                                break;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 833820550:
                if (event.equals("enter_homepage_ecom")) {
                    String strLIZ54 = C19948812uh.LIZ(params);
                    if (strLIZ54 != null) {
                        C19948712ug.LIZ(C19939612tD.LJ(strLIZ54), "enter_homepage_ecom_cnt", 1);
                        C19948712ug.LJIIL(C19939612tD.LJ(strLIZ54), "enter_homepage_ecom_method", params.LJIIIZ("enter_method"));
                        C19948712ug.LJIIL(C19939612tD.LJ(strLIZ54), "enter_homepage_ecom_has_red_dot", params.LJIIIZ("has_red_dot"));
                        C19948712ug.LJIIL(C19939612tD.LJ(strLIZ54), "enter_homepage_ecom_dot_type", params.LJIIIZ("dot_type"));
                        C19948712ug.LJIIL(C19939612tD.LJ(strLIZ54), "enter_homepage_ecom_tab_order", params.LJIIIZ("tab_order"));
                    }
                    C19948512ue c19948512ue38 = new C19948512ue();
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("enter_homepage_ecom", c19948512ue38);
                    return;
                }
                return;
            case 834034566:
                if (event.equals("enter_homepage_life")) {
                    if (Intrinsics.areEqual(params.LIZIZ("enter_from"), "homepage_hot")) {
                        C19948712ug.LIZ(C19939612tD.LIZLLL(), "enter_homepage_life_cnt", 1);
                        C19948712ug.LJIIL(C19939612tD.LIZLLL(), "enter_homepage_life_method", params.LJIIIZ("enter_method"));
                        C19948712ug.LJIIL(C19939612tD.LIZLLL(), "enter_homepage_life_dot_type", params.LJIIIZ("dot_type"));
                        C19948712ug.LJIIL(C19939612tD.LIZLLL(), "enter_homepage_life_tab_order", params.LJIIIZ("tab_order"));
                    }
                    C19948512ue c19948512ue39 = new C19948512ue();
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("enter_homepage_life", c19948512ue39);
                    return;
                }
                return;
            case 861425874:
                if (event.equals("enter_homepage_hangout")) {
                    String strLIZ55 = C19948812uh.LIZ(params);
                    if (strLIZ55 != null) {
                        C19948712ug.LIZ(C19939612tD.LJ(strLIZ55), "enter_homepage_hangout_cnt", 1);
                        String strLJIIIZ19 = params.LJIIIZ("enter_method");
                        if (strLJIIIZ19 != null) {
                            C19948712ug.LJIIL(C19939612tD.LJ(strLIZ55), "enter_homepage_hangout_method", strLJIIIZ19);
                            C19948712ug.LJIIL(C19939612tD.LJ(strLIZ55), "enter_homepage_freshtab_tab_order", params.LJIIIZ("tab_order"));
                        }
                    }
                    C19948512ue c19948512ue40 = new C19948512ue();
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("enter_homepage_hangout", c19948512ue40);
                    return;
                }
                return;
            case 956314680:
                if (!event.equals("video_play_quality") || (strLIZ21 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                AbstractC19939512tC abstractC19939512tCLIZJ2 = C19939612tD.LIZJ(strLIZ21);
                C19948712ug.LJIILIIL(abstractC19939512tCLIZJ2, "play_bitrate", Integer.valueOf(params.LJFF("play_bitrate")));
                C19948712ug.LJIILIIL(abstractC19939512tCLIZJ2, "pre_cache_size", Integer.valueOf(params.LJFF("pre_cache_size")));
                C19948712ug.LJIILIIL(abstractC19939512tCLIZJ2, "internet_speed", Integer.valueOf(params.LJFF("internet_speed")));
                C19948712ug.LJIILIIL(abstractC19939512tCLIZJ2, "video_quality", Integer.valueOf(params.LJFF("video_quality")));
                C19948712ug.LJIILIIL(abstractC19939512tCLIZJ2, "cpu_rate", Float.valueOf(params.LJ("cpu_rate")));
                C19948712ug.LJIILIIL(abstractC19939512tCLIZJ2, "memory_usage", Float.valueOf(params.LJ("memory_usage")));
                C19948712ug.LJIILIIL(abstractC19939512tCLIZJ2, "ff_duration", Integer.valueOf(params.LJFF("duration")));
                if (abstractC19939512tCLIZJ2 != null) {
                    String strLJIIIZ20 = params.LJIIIZ("action_type");
                    abstractC19939512tCLIZJ2.LJJIII(strLJIIIZ20 != null ? strLJIIIZ20 : "");
                }
                C19948512ue c19948512ue41 = new C19948512ue();
                c19948512ue41.LJIIJJI(strLIZ21, "aid");
                c19948512ue41.LJIIJJI(params.LJIIIZ("enter_from"), "enterType");
                c19948512ue41.LJIIJJI(Integer.valueOf(params.LJFF("is_super_resolution")), "is_sr");
                MLCommonService.Companion.getClass();
                C19935112sU.LIZ().onNotifyCommonEvent("video_play_quality", c19948512ue41);
                return;
            case 1120107347:
                if (!event.equals("poi_click") || (strLIZ20 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ20), "clk_poi", fValueOf);
                return;
            case 1123454781:
                if (event.equals("enter_homepage_message")) {
                    if (Intrinsics.areEqual(params.LIZIZ("enter_from"), "homepage_hot")) {
                        C19948712ug.LIZ(C19939612tD.LIZLLL(), "enter_homepage_message_cnt", 1);
                        C19948712ug.LJIIL(C19939612tD.LIZLLL(), "enter_homepage_message_method", params.LJIIIZ("enter_method"));
                        C19948712ug.LJIIL(C19939612tD.LIZLLL(), "enter_homepage_message_show_cnt", params.LJIIIZ("show_cnt"));
                        C19948712ug.LJIIL(C19939612tD.LIZLLL(), "enter_homepage_message_has_friends", params.LJIIIZ("has_friends"));
                    }
                    C19948512ue c19948512ue42 = new C19948512ue();
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("enter_homepage_message", c19948512ue42);
                    return;
                }
                return;
            case 1148217949:
                if (event.equals("task_page_back")) {
                    C19948512ue c19948512ue43 = new C19948512ue();
                    c19948512ue43.LJIIJJI(params.LJIIIZ("enter_from"), "enter_from");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("task_page_back", c19948512ue43);
                    return;
                }
                return;
            case 1148404408:
                if (event.equals("task_page_hide")) {
                    C19948512ue c19948512ue44 = new C19948512ue();
                    c19948512ue44.LJIIJJI(params.LJIIIZ("enter_from"), "enter_from");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("task_page_hide", c19948512ue44);
                    return;
                }
                return;
            case 1190532130:
                if (!event.equals("like_cancel") || (strLIZ19 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ19), "like_cancel", 1);
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ19), "feedback_like", -1);
                return;
            case 1251382297:
                if (!event.equals("mp_show") || (strLIZ18 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                if (Intrinsics.areEqual(params.LJIIIZ("_param_for_special"), "micro_game")) {
                    C19948712ug.LIZ(C19939612tD.LJ(strLIZ18), "is_game_show", 1);
                }
                C19948712ug.LJIILIIL(C19939612tD.LJ(strLIZ18), "is_mp_show", 1);
                return;
            case 1257266898:
                if (event.equals("homepage_function_click")) {
                    C19948512ue c19948512ue45 = new C19948512ue();
                    c19948512ue45.LJIIJJI(params.LJIIIZ("enter_from"), "enter_from");
                    c19948512ue45.LJIIJJI(params.LJIIIZ("function_id"), "function_id");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("homepage_function_click", c19948512ue45);
                    return;
                }
                return;
            case 1316998490:
                if (event.equals("audio_metrics")) {
                    C19948712ug.LJIILIIL(C19939612tD.LIZJ(C19948812uh.LIZIZ("item_id", params)), "integrated_loudness", Float.valueOf(params.LJ("integrated_loudness")));
                    return;
                }
                return;
            case 1334713420:
                if (event.equals("homepage_hot_slide_up")) {
                    C19948712ug.LIZ(C19939612tD.LJ(params.LJIIIZ("aweme_id")), "homepage_hot_slide_up_cnt", 1);
                    return;
                }
                return;
            case 1364761218:
                if (!event.equals("poi_click_build") || (strLIZ17 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ17), "poi_click_cnt", 1);
                return;
            case 1369682889:
                if (!event.equals("video_block") || (strLIZ16 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                AbstractC19939512tC abstractC19939512tCLJ7 = C19939612tD.LJ(strLIZ16);
                C19948712ug.LIZ(abstractC19939512tCLJ7, "block_cnt", fValueOf);
                C19948712ug.LIZ(abstractC19939512tCLJ7, "block_duration", Integer.valueOf(params.LJFF("duration")));
                return;
            case 1420199078:
                if (!event.equals("enter_flash_mob_detail") || (strLIZ15 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ15), "flash_click_cnt", 1);
                return;
            case 1421613706:
                if (!event.equals("change_speed_mode") || (strLIZ14 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ14), "change_speed_cnt", 1);
                C19948712ug.LJIIL(C19939612tD.LJ(strLIZ14), "change_speed_enter_method", params.LJIIIZ("enter_method"));
                C19948712ug.LJIIL(C19939612tD.LJ(strLIZ14), "change_speed_to_status", params.LJIIIZ("to_status"));
                return;
            case 1438590386:
                if (!event.equals("enter_music_detail") || (strLIZ13 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ13), "music", fValueOf);
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ13), "feedback_pos", 1);
                C19948512ue c19948512ue46 = new C19948512ue();
                MLCommonService.Companion.getClass();
                C19935112sU.LIZ().onNotifyCommonEvent("enter_music_detail", c19948512ue46);
                return;
            case 1499179894:
                if (!event.equals("livesdk_live_play") || (objLIZIZ2 = params.LIZIZ("entrance_room_id")) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(objLIZIZ2.toString()), "live_window_click_cnt", 1);
                C19948712ug.LIZ(C19939612tD.LJ(objLIZIZ2.toString()), "live_play_cnt", 1);
                C19948712ug.LJIIL(C19939612tD.LJ(objLIZIZ2.toString()), "live_play_action_type", params.LJIIIZ("action_type"));
                C19948712ug.LJIIL(C19939612tD.LJ(objLIZIZ2.toString()), "live_play_enter_method", params.LJIIIZ("enter_method"));
                C19948712ug.LJIIL(C19939612tD.LJ(objLIZIZ2.toString()), "live_play_previous_page", params.LJIIIZ("previous_page"));
                C19948712ug.LJIIL(C19939612tD.LJ(objLIZIZ2.toString()), "live_play_homepage_hot_scene", params.LJIIIZ("homepage_hot_scene"));
                C19948512ue c19948512ue47 = new C19948512ue();
                c19948512ue47.LJIIJJI(params.LJIIIZ("enter_from_merge"), "enter_from_merge");
                c19948512ue47.LJIIJJI(params.LJIIIZ("enter_method"), "enter_method");
                MLCommonService.Companion.getClass();
                C19935112sU.LIZ().onNotifyCommonEvent("livesdk_live_play", c19948512ue47);
                return;
            case 1499265855:
                if (!event.equals("livesdk_live_show") || (objLIZIZ = params.LIZIZ("room_id")) == null) {
                    return;
                }
                C19948712ug.LJIIL(C19939612tD.LJ(objLIZIZ.toString()), "live_show_enter_method", params.LJIIIZ("enter_method"));
                C19948712ug.LJIILIIL(C19939612tD.LJ(objLIZIZ.toString()), "is_live_show", 1);
                C19948712ug.LJIIL(C19939612tD.LJ(objLIZIZ.toString()), "live_show_previous_page", params.LJIIIZ("previous_page"));
                C19948712ug.LJIIL(C19939612tD.LJ(objLIZIZ.toString()), "live_show_homepage_hot_scene", params.LJIIIZ("homepage_hot_scene"));
                C19948512ue c19948512ue48 = new C19948512ue();
                c19948512ue48.LJIIJJI(params.LJIIIZ("enter_method"), "enter_method");
                MLCommonService.Companion.getClass();
                C19935112sU.LIZ().onNotifyCommonEvent("livesdk_live_show", c19948512ue48);
                return;
            case 1550932427:
                if (event.equals("enter_homepage_tab")) {
                    C19948512ue c19948512ue49 = new C19948512ue();
                    c19948512ue49.LJIIJJI(params.LJIIIZ("enter_from"), "enter_from");
                    c19948512ue49.LJIIJJI(params.LJIIIZ("tab_id"), "tab_id");
                    c19948512ue49.LJIIJJI(params.LJIIIZ("enter_method"), "enter_method");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("enter_homepage_tab", c19948512ue49);
                    return;
                }
                return;
            case 1571765261:
                if (!event.equals("flash_mob_sticker_show") || (strLIZ12 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LJIILIIL(C19939612tD.LJ(strLIZ12), "is_flash_show", 1);
                return;
            case 1585413742:
                if (!event.equals("show_search_icon") || (strLIZ11 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LJIILIIL(C19939612tD.LJ(strLIZ11), "is_search_icon_show", 1);
                return;
            case 1590257427:
                if (!event.equals("music_follow_anchor_show") || (strLIZ10 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LJIILIIL(C19939612tD.LJ(strLIZ10), "is_music_follow_anchor_show", 1);
                return;
            case 1634450205:
                if (!event.equals("video_title_click") || (strLIZ9 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ9), "click_related_cnt", 1);
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ9), "feedback_pos", 1);
                return;
            case 1671642405:
                if (!event.equals("dislike") || (strLIZ8 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ8), "dislike", fValueOf);
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ8), "feedback_strong_neg", 1);
                C19948712ug.LJIILIIL(C19939612tD.LJ(strLIZ8), "dislike_for_bias", 1);
                C19948512ue c19948512ueLIZJ5 = C19947612uV.LIZJ(params.LJIIIZ("group_id"));
                c19948512ueLIZJ5.LJIIJJI(params.LJIIIZ("enter_from"), "enterType");
                c19948512ueLIZJ5.LJIIJJI(params.LJIIIZ("enter_method"), "enter_method");
                MLCommonService.Companion.getClass();
                C19935112sU.LIZ().onNotifyCommonEvent("play_dislike", c19948512ueLIZJ5);
                return;
            case 1707992981:
                if (!event.equals("landscape_mode_show") || (strLIZ7 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ7), "landscape_click_cnt", 1);
                return;
            case 1716861455:
                if (event.equals("enter_homepage_familiar")) {
                    if (Intrinsics.areEqual(params.LIZIZ("enter_from"), "homepage_hot")) {
                        C19948712ug.LIZ(C19939612tD.LIZLLL(), "enter_homepage_familiar_cnt", 1);
                        C19948712ug.LJIIL(C19939612tD.LIZLLL(), "enter_homepage_familiar_method", params.LJIIIZ("enter_method"));
                        C19948712ug.LJIIL(C19939612tD.LIZLLL(), "enter_homepage_familiar_notice_type", params.LJIIIZ("notice_type"));
                        C19948712ug.LJIIL(C19939612tD.LIZLLL(), "enter_homepage_familiar_notice_show_cnt", params.LJIIIZ("notice_show_cnt"));
                        C19948712ug.LJIIL(C19939612tD.LIZLLL(), "enter_homepage_familiar_message_show_cnt", params.LJIIIZ("message_show_cnt"));
                    }
                    C19948512ue c19948512ue50 = new C19948512ue();
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("enter_homepage_familiar", c19948512ue50);
                    return;
                }
                return;
            case 1723844543:
                if (event.equals("long_sign_in_pop_click")) {
                    C19948512ue c19948512ue51 = new C19948512ue();
                    c19948512ue51.LJIIJJI(params.LJIIIZ("enter_from"), "enter_from");
                    c19948512ue51.LJIIJJI(params.LIZLLL("is_auto_show"), "is_auto_show");
                    c19948512ue51.LJIIJJI(params.LJIIIZ("position"), "position");
                    c19948512ue51.LJIIJJI(params.LJIIIZ("is_sign_in"), "is_sign_in");
                    c19948512ue51.LJIIJJI(params.LJIIIZ(Scene.SCENE_SERVICE), Scene.SCENE_SERVICE);
                    c19948512ue51.LJIIJJI(params.LJIIIZ("value"), "value");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("long_sign_in_pop_click", c19948512ue51);
                    return;
                }
                return;
            case 1805082451:
                if (event.equals("hot_search_video_guide") && Intrinsics.areEqual(params.LJIIIZ("enter_from"), "homepage_hot") && (strLIZ6 = C19948812uh.LIZ(params)) != null) {
                    C19948712ug.LJIIL(C19939612tD.LJ(strLIZ6), "hot_search_score", params.LJIIIZ("hot_score"));
                    C19948712ug.LJIIL(C19939612tD.LJ(strLIZ6), "hot_search_footer", params.LJIIIZ("footer"));
                    C19948712ug.LJIIL(C19939612tD.LJ(strLIZ6), "hot_search_tag", params.LJIIIZ("first_tag_name"));
                    C19948712ug.LJIIL(C19939612tD.LJ(strLIZ6), "hot_search_title", params.LJIIIZ(MiPushMessage.KEY_TITLE));
                    return;
                }
                return;
            case 1813012660:
                if (!event.equals("share_to_friend_section_show") || (strLIZ5 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LJIILIIL(C19939612tD.LJ(strLIZ5), "is_share_to_friend_show", 1);
                return;
            case 1819117041:
                if (event.equals("navigation_bar_click")) {
                    C19948512ue c19948512ue52 = new C19948512ue();
                    c19948512ue52.LJIIJJI(params.LJIIIZ("show_page"), "show_page");
                    c19948512ue52.LJIIJJI(params.LJIIIZ("bar_id"), "bar_id");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("navigation_bar_click", c19948512ue52);
                    return;
                }
                return;
            case 1837985906:
                if (event.equals("feed_request_response") && Intrinsics.areEqual(params.LJIIIZ("request_method"), "load_more")) {
                    C19948912ui.LJIILJJIL(params.LJIIIZ("duration"));
                    Aweme awemeLJ2 = C19948912ui.LJ();
                    if (awemeLJ2 == null || (aid = awemeLJ2.getAid()) == null) {
                        return;
                    }
                    C19948912ui.LJIILLIIL(aid);
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("event:");
                    sb9.append(event);
                    sb9.append(", aid:");
                    sb9.append(aid);
                    sb9.append(" receive loadmore response duration:");
                    sb9.append(params.LJIIIZ("duration"));
                    sb9.append(" calculate:");
                    sb9.append(System.currentTimeMillis() - C19948912ui.LJIIIIZZ());
                    StringBuilderCache.release(sb9);
                    return;
                }
                return;
            case 1893070859:
                if (!event.equals("quit_silence_mode_show") || (strLIZ4 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LJIILIIL(C19939612tD.LJ(strLIZ4), "is_quit_silence_mode_show", 1);
                return;
            case 1934435656:
                if (event.equals("bottom_bar_click")) {
                    String strLIZ56 = C19948812uh.LIZ(params);
                    if (strLIZ56 != null) {
                        C19948712ug.LIZ(C19939612tD.LJ(strLIZ56), "bottom_bar_click_cnt", 1);
                    }
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("bottom_bar_click", new C19948512ue());
                    return;
                }
                return;
            case 1999794541:
                if (event.equals("exit_homepage_square")) {
                    String strLIZ57 = C19948812uh.LIZ(params);
                    if (strLIZ57 != null) {
                        C19948712ug.LIZ(C19939612tD.LJ(strLIZ57), "exit_homepage_square_cnt", 1);
                    }
                    C19948512ue c19948512ue53 = new C19948512ue();
                    c19948512ue53.LJIIJJI(params.LJIIIZ("exit_method"), "exit_method");
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("exit_homepage_square", c19948512ue53);
                    return;
                }
                return;
            case 2029609872:
                if (event.equals("uninstall_page_show")) {
                    String strLIZ58 = C19948812uh.LIZ(params);
                    if (strLIZ58 != null) {
                        C19948712ug.LIZ(C19939612tD.LJ(strLIZ58), "uninstall_page_show_cnt", 1);
                    }
                    C19948512ue c19948512ue54 = new C19948512ue();
                    MLCommonService.Companion.getClass();
                    C19935112sU.LIZ().onNotifyCommonEvent("uninstall_page_show", c19948512ue54);
                    return;
                }
                return;
            case 2038676530:
                if (!event.equals("music_follow_anchor_click") || (strLIZ3 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ3), "music_follow_anchor_click_cnt", 1);
                return;
            case 2108786437:
                if (!event.equals("challenge_title_click") || (strLIZ2 = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ2), "challenge_title_cnt", fValueOf);
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ2), "feedback_pos", 1);
                return;
            case 2118478929:
                if (!event.equals("active_adjust_volume") || (strLIZ = C19948812uh.LIZ(params)) == null) {
                    return;
                }
                C19948712ug.LIZ(C19939612tD.LJ(strLIZ), "active_adjust_volume_cnt", 1);
                C19948712ug.LJIIL(C19939612tD.LJ(strLIZ), "active_adjust_volume_from_volume_pct", params.LJIIIZ("from_volume_pct"));
                C19948712ug.LJIIL(C19939612tD.LJ(strLIZ), "active_adjust_volume_to_volume_pct", params.LJIIIZ("to_volume_pct"));
                C19948712ug.LJIIL(C19939612tD.LJ(strLIZ), "active_adjust_volume_earphone_status", params.LJIIIZ("earphone_status"));
                C19948712ug.LJIIL(C19939612tD.LJ(strLIZ), "active_adjust_volume_pct_diff", params.LJIIIZ("volume_pct_diff"));
                return;
            default:
                return;
        }
        String strLJIIIZ21 = params.LJIIIZ("task_id");
        if (strLJIIIZ21 == null || TextUtils.equals(C19955412vl.LIZ(), strLJIIIZ21)) {
            return;
        }
        C19948512ue c19948512ueLIZJ6 = C19947612uV.LIZJ(params.LJIIIZ("group_id"));
        c19948512ueLIZJ6.LJIIJJI(params.LJIIIZ("enter_from"), "enterType");
        c19948512ueLIZJ6.LJIIJJI(strLJIIIZ21, "task_id");
        MLCommonService.Companion.getClass();
        C19935112sU.LIZ().onNotifyCommonEvent("questionnaire_show", c19948512ueLIZJ6);
        C19955412vl.LIZIZ(strLJIIIZ21);
    }
}
