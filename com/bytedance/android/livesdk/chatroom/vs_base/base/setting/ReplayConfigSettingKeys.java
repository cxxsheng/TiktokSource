package com.bytedance.android.livesdk.chatroom.vs_base.base.setting;

import X.C075A;
import X.C1908807Sx;
import X.C907880Zcl;
import com.bytedance.android.live.core.setting.SettingKey;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes34.dex */
public interface ReplayConfigSettingKeys {
    public static final SettingKey<Boolean> LIVE_PAID_REPLAY_BAN_SCREEN_RECORD;
    public static final SettingKey<String> LIVE_REPLAY_HDR_GUILD_WEBP;
    public static final SettingKey<String> LIVE_REPLAY_HDR_SUCCESS_WEBP;
    public static final SettingKey<Boolean> LIVE_REPLAY_PERFORMANCE_TEST;
    public static final SettingKey<Boolean> LIVE_REPLAY_VIDEO_RESIZE_ENABLE;
    public static final SettingKey<Integer> REPLAY_COMMENT_WORDS_COUNT_LIMIT;
    public static final SettingKey<Boolean> REPLAY_ENABLE_VIDEO_DOWNLOAD_ENTRANCE;
    public static final SettingKey<Float> REPLAY_FAST_FORWARD_SPEED;
    public static final SettingKey<String> REPLAY_LOADING_BG;
    public static final SettingKey<Boolean> REPLAY_PAID_ANDROID_DOU_PRICE;
    public static final SettingKey<C075A> REPLAY_PAID_CONFIG;
    public static final SettingKey<Boolean> REPLAY_SCHEDULE_CLOSE_TEST;
    public static final SettingKey<Boolean> REPLAY_SHOW_SHADOW_PLAYER_BACKGROUND;
    public static final SettingKey<C907880Zcl> LIVE_REPLAY_DEFAULT_RESOLUTION = new SettingKey<>("live_replay_default_resolution", "vs回放默认清晰度", new C907880Zcl(), new C907880Zcl());
    public static final SettingKey<C1908807Sx> REPLAY_DANMAKU_CONFIG = new SettingKey<>("live_playback_danmaku_config", "横屏弹幕模式下弹幕设置", new C1908807Sx(), new C1908807Sx());

    static {
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = Boolean.FALSE;
        LIVE_PAID_REPLAY_BAN_SCREEN_RECORD = new SettingKey<>("live_playback_paidLive_ban_screenRecord", "付费回放是否禁止录屏", bool, bool2);
        Integer numValueOf = Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT);
        REPLAY_COMMENT_WORDS_COUNT_LIMIT = new SettingKey<>("live_playback_comment_words_count_limit", "评论最大字数限制", numValueOf, numValueOf);
        LIVE_REPLAY_PERFORMANCE_TEST = new SettingKey<>("live_replay_performance_test", "回放性能测试开关", bool2, bool);
        REPLAY_ENABLE_VIDEO_DOWNLOAD_ENTRANCE = new SettingKey<>("replay_enable_video_download_entrance", "回放是否打开缓存入口", bool, bool);
        REPLAY_SCHEDULE_CLOSE_TEST = new SettingKey<>("replay_schedule_close_test", "定时关闭开启测试选项", bool2, bool2);
        LIVE_REPLAY_VIDEO_RESIZE_ENABLE = new SettingKey<>("live_replay_video_resize_enable", "横屏场景，播放器缩放时切流触发surfacechange开关", bool, bool);
        REPLAY_LOADING_BG = new SettingKey<>("replay_loading_bg", "回放横屏加载背景", "https://$objectTosPath/obj/live-android/ttlive_replay_loading_bg.jpg", "https://$objectTosPath/obj/live-android/ttlive_replay_loading_bg.jpg", false);
        LIVE_REPLAY_HDR_GUILD_WEBP = new SettingKey<>("live_replay_hdr_guild_webp", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/hdr_guide_4.webp", "HDR清晰度的开始介绍动画");
        LIVE_REPLAY_HDR_SUCCESS_WEBP = new SettingKey<>("live_replay_hdr_success_webp", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/hdr_success_4.webp", "HDR清晰度的切换完成动画动画");
        REPLAY_SHOW_SHADOW_PLAYER_BACKGROUND = new SettingKey<>("replay_show_shadow_player_background", "展示虚拟播放器背景", bool2, bool2);
        REPLAY_PAID_CONFIG = new SettingKey<>("replay_paid_config", "付费回放相关配置", new C075A(), new C075A());
        REPLAY_PAID_ANDROID_DOU_PRICE = new SettingKey<>("replay_paid_android_dou_price", "付费直播客户端展示价格入口显示抖币/钻石", bool, bool);
        Float fValueOf = Float.valueOf(3.0f);
        REPLAY_FAST_FORWARD_SPEED = new SettingKey<>("replay_fast_forward_speed", "回放快进倍速", fValueOf, fValueOf);
    }
}
