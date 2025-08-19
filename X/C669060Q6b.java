package X;

import com.bytedance.android.live.commonui.LiveConfigSettingKeys;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.setting.SettingKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Q6b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C669060Q6b {
    public static final SettingKey<Boolean> LIZ = LiveInfraSettingKeys.LIVE_SHARE_IN_TOOLBAR;
    public static final SettingKey<Boolean> LIZIZ;
    public static final SettingKey<C907650ZcO> LIZJ;
    public static final SettingKey<Boolean> LIZLLL;
    public static final List<String> LJ;

    static {
        SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIZ;
        SettingKey<Boolean> settingKey2 = LiveConfigSettingKeys.LIZ;
        SettingKey<Boolean> settingKey3 = LiveConfigSettingKeys.LIZ;
        LIZIZ = LiveInfraSettingKeys.FIX_TOOLBAR_MANAGER_LEAK_CONTEXT;
        LIZJ = LiveInfraSettingKeys.LIVE_BROADCAST_PAUSE_NEW_STYLE;
        SettingKey<Boolean> settingKey4 = LiveConfigSettingKeys.LIZ;
        SettingKey<Boolean> settingKey5 = LiveConfigSettingKeys.LIZ;
        SettingKey<Boolean> settingKey6 = LiveConfigSettingKeys.LIZ;
        LIZLLL = LiveInfraSettingKeys.LIVE_VALUE_ANIM_CAN_FALLBACK_TO_FRAME;
        SettingKey<C01HW> settingKey7 = LiveInfraSettingKeys.LIVE_RANK_INFO_LIST;
        LJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"type", "start_enter_room", "start_request_feed", "end_request_feed", "start_request_room", "end_request_room", "start_setup", "end_setup", "room_container_build", "play_container_build", "play_container_end", "start_pull_stream", "first_frame", "playing", "stream_start", "stream_sdk_dns_analysis_end", "end_p0_widget_load", "duration_param_build", "duration_feed_request", "duration_start_page", "duration_page_init", "duration_room_container_build", "duration_play_container_build", "duration_wait_playing"});
    }
}
