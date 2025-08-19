package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("jx_force_flush_core_event_list")
/* renamed from: X.03WU, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03WU {

    @Group(isDefault = true, value = "本地")
    public static final C779702uO LIZ;
    public static C779702uO LIZIZ;

    public static List LIZ() {
        List<String> listLIZ;
        if (LIZIZ == null) {
            LIZIZ = (C779702uO) SettingsManager.getInstance().getValueSafely("jx_force_flush_core_event_list", C779702uO.class, LIZ);
        }
        C779702uO c779702uO = LIZIZ;
        if (c779702uO == null || (listLIZ = c779702uO.LIZ()) == null) {
            return LIZ.LIZ();
        }
        return listLIZ;
    }

    static {
        C779702uO c779702uO = new C779702uO(null);
        c779702uO.LIZIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"mediumvideo_client_show", "mediumvideo_client_click", "homepage_mediumvideo_slide", "refresh_homepage_mediumvideo", "video_play", "video_play_finish", "play_time", "video_play_check_point", "download", "click_comment_button", "post_comment", "like", "dislike", "share_video", "share_video_success", "favourite_video", "follow", "enter_personal_detail", "top_tab_show", "enter_homepage_tab", "enter_personal_tab", "homepage_tab_stay_time", "launch_log"}));
        LIZ = c779702uO;
    }
}
