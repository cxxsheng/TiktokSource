package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0ngN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1448280ngN {
    public static final SettingKey<C289760BHf> LIZ = new SettingKey<>("live_commerce_banner", C289760BHf.class);
    public static final SettingKey<Integer> LIZIZ;

    static {
        new SettingKey("pay_methods_switch", 0);
        new SettingKey("pay_methods_disabled_alert", "");
        new SettingKey("beauty_level", 3);
        Boolean bool = Boolean.FALSE;
        new SettingKey("has_show_filter_guide.9.0", bool);
        new SettingKey("fast_gift_hide_confirm_gift", 0L);
        new SettingKey("room_decoration_anchor_id", 0L);
        new SettingKey("room_decoration_text_pass_level", 31);
        new SettingKey("room_decoration_customize_text", "");
        new SettingKey("room_decoration_list", "");
        new SettingKey("has_shown_interact_guide", 0L);
        Boolean bool2 = Boolean.TRUE;
        new SettingKey("send_delay_red_envelope", bool2);
        new SettingKey("need_fast_gift_hint", bool2);
        new SettingKey("show_room_decoration_toast", bool2);
        new SettingKey("location_hint_shown_count", 0);
        new SettingKey("live_interact_red_point", bool2);
        new SettingKey("live_interact_pk_red_point", bool2);
        new SettingKey("live_interact_pk_auto_match", bool);
        new SettingKey("live_interact_pk_auto_start_match", bool);
        new SettingKey("live_interact_pk_theme", "");
        new SettingKey("live_interact_pk_time", 120);
        new SettingKey("live_interact_pk_time_index", 1);
        new SettingKey("live_last_show_red_point_time", 0L);
        new SettingKey("live_interact_beauty_level", 2);
        new SettingKey("max_encode_bitrate", 0);
        new SettingKey("max_encode_bitrate", bool);
        new SettingKey("luckymoney_disappear_duration", 10);
        LIZIZ = new SettingKey<>("room_follow_notice_duration", 180);
        new SettingKey("pay_grade_url", "");
        new SettingKey("doodle_min_count", 10);
        new SettingKey("doodle_max_count", 100);
        new SettingKey("special_gift_repeat_timeout", 10);
        new SettingKey("rate_on_withdraw_success", -1);
        new SettingKey("live_mosaic_stay_time", 600);
        new SettingKey("enable_profile_recommend_user", 1);
        new SettingKey("deco_text_modify_frequency", 1);
        new SettingKey("enable_zhima_verify", 0);
        new SettingKey("exchange_score_subtitle", C442650HHg.LIZ().getString(R.string.__res_0x7f11b355));
        new SettingKey("block_weibo", bool);
        boolean z = LiveFlavorUtils.isDouyin;
        new SettingKey("block_qzone", Boolean.valueOf(z));
        new SettingKey("block_weixin", Boolean.valueOf(z));
        new SettingKey("block_circle", Boolean.valueOf(z));
        new SettingKey("block_qq", Boolean.valueOf(z));
        new SettingKey("frontier_url", C442650HHg.LIZ().getString(R.string.__res_0x7f11b355));
        new SettingKey("promotion_card_disabled", bool);
        new SettingKey("disable_delay_red_envelope", bool);
        new SettingKey("show_live_in_end_page", bool);
        new SettingKey("disable_live_follow_guide", bool);
        new SettingKey("live_dns_info", new Object() { // from class: X.0PiH

            @SerializedName("pull_stream_host")
            public Map<String, Set<String>> LIZ;

            @SerializedName("push_stream_host")
            public Map<String, Set<String>> LIZIZ;

            @SerializedName("dns_ttl")
            public long LIZJ;

            @SerializedName("enable_http_dns")
            public boolean LIZLLL = true;

            @SerializedName("enable_node_sort")
            public boolean LJ = true;

            @SerializedName("enable_ping")
            public boolean LJFF = true;

            @SerializedName("enable_tt_httpdns")
            public boolean LJI;
        });
        new SettingKey("live_room_luckymoney_delay_seconds", 300);
        new SettingKey("pay_methods_switch", 0);
        new SettingKey("pay_methods_disabled_alert", "");
        new SettingKey("key_enable_intimacy_push", bool);
        new SettingKey("gift_urls", new HashSet());
        new SettingKey("live_camera_type", 1);
    }
}
