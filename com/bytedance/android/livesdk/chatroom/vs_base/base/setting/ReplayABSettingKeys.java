package com.bytedance.android.livesdk.chatroom.vs_base.base.setting;

import X.AnonymousClass0768;
import X.C06JZ;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdkapi.model.ReplayEnterOptimize;

/* loaded from: classes34.dex */
public interface ReplayABSettingKeys {
    public static final SettingKey<Boolean> LIVE_REPLAY_DANMU_USE_SURFACEVIEW;
    public static final SettingKey<ReplayEnterOptimize> LIVE_REPLAY_ENTER_OPTIMIZE;
    public static final SettingKey<Boolean> LIVE_REPLAY_PLAYER_USE_SURFACEVIEW;
    public static final SettingKey<AnonymousClass0768> LIVE_REPLAY_SHOW_PRELOAD_EPISODE_CONFIG;
    public static final SettingKey<Boolean> LIVE_REPLAY_VIDEO_ENABLE_PRE_PLAY;
    public static final SettingKey<C06JZ> REPLAY_GESTURE_CONFIG;

    static {
        Boolean bool = Boolean.FALSE;
        LIVE_REPLAY_PLAYER_USE_SURFACEVIEW = new SettingKey<>("live_replay_player_use_surfaceview", "回放是否启用SurfaceView", bool, bool, true);
        LIVE_REPLAY_ENTER_OPTIMIZE = new SettingKey<>("live_replay_enter_optimize", "回放进房首帧优化", new ReplayEnterOptimize(), new ReplayEnterOptimize());
        LIVE_REPLAY_SHOW_PRELOAD_EPISODE_CONFIG = new SettingKey<>("live_vs_show_preload_episode_config", new AnonymousClass0768(), "vs show 时预拉取 Episode 和缓存视频");
        LIVE_REPLAY_DANMU_USE_SURFACEVIEW = new SettingKey<>("live_vs_episode_danmu_use_surfaceview", "回放弹幕使用surfaceview，和录播共用一个key", bool, bool, true);
        LIVE_REPLAY_VIDEO_ENABLE_PRE_PLAY = new SettingKey<>("live_replay_video_enable_pre_play", "起播时机提前", bool, bool);
        REPLAY_GESTURE_CONFIG = new SettingKey<>("replay_gesture_config", "回放播控优化控制开关", new C06JZ(), new C06JZ());
    }
}
