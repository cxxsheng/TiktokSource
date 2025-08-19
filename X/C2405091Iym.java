package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.collections.CollectionsKt__CollectionsKt;

@NoCache
@SettingsKey("teen_router_interceptor_config")
/* renamed from: X.1Iym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2405091Iym {

    @Group
    public static final C2405101Iyn LIZ = new C2405101Iyn(true, false, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"//teenage", "//teenagermode", "/ucenter_web", "//about_activity", "//setting/diskManager", "//settimelock", "//wallet", "//webview", "//webcast_webview", "//lynxview", "//webcast_lynxview", "//bullet", "//bullet/activity", "//microapp", "//ironman/landing_page", "//verify", "//user/banned", "//authorizedy", "//main", "//deeplink/handler", "//aweme/closefriends/splash", "//aweme/im/widget_splash", "//aweme/follow_relation/widget_splash", "//shortcut", "//bind_phone", "//rebind_phone", "//profile/editv3", "//profile/crop", "//user/header/preview", "//timelock", "//compliance", "/douyin_agreement", "/personal_recommend", "/ky/web", "//aweme/push_verify", "//aweme/twice_account_handle"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"//detail", "//aweme/detail", "//music/detail", "//image_detail", "//lv/detail", "//mix/detail", "//mix/playback", "//video/flashback", "//setting", "//privacy/setting", "//notification", "//notification_fans", "//user/profile", "//profile/contact_guide", "//profile_edit", "//profile_edit_card_entry_v2", "//user/change_username", "//search/trending", "//search/visual", "//hotspot", "//hot/spot", "//aweme/closefriends/moments", "//skylight/disable_close_friends_guide", "//friends/visitor_list", "/add_friends", "//familiar/profilevisitor", "//nearby/select/nearby", "//following/recent_update", "//following/skylight/unread_list", "//following/group", "//following/clean", "//im/send_interactive_emoji", "//im/send_avatar_emoji", "//im/media_browser_display", "//chat/message", "//challenge/detail", "//aweme/challenge/detail", "//aweme/advanced/editor", "//openRecord", "//studio/composer", "//mall/xtab", "//xtab/jump", "//aweme/scan", "//poi/", "//webcast_room", "//basic_func/main", "//teen_new_intro_page", "//topic/interactive/detail", "//pad_cinema_filter", "//antiaddict/previewvideo", "//ecomcs_im/", "//novel_business", "//radar", "//gamecp_game_zone", "//playlet/detail", "//stickers/detail", "//videocut/detail", "?fe_data=&extra="}), CollectionsKt__CollectionsKt.emptyList());

    public static C2405101Iyn LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C2405101Iyn c2405101Iyn = LIZ;
            C2405101Iyn c2405101Iyn2 = (C2405101Iyn) settingsManager.getValueSafely("teen_router_interceptor_config", C2405101Iyn.class, c2405101Iyn);
            if (c2405101Iyn2 != null) {
                return c2405101Iyn2;
            }
            return c2405101Iyn;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.hos.set1.rou20", "g", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
