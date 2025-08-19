package com.bytedance.android.livesdk;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveInnerSlideStutterConfig;

/* loaded from: classes23.dex */
public final class LiveConfigSettingKeysCollection$LIVE_INNER_SLIDE_STUTTER_OPT extends SettingKey<LiveInnerSlideStutterConfig> {
    public static final LiveConfigSettingKeysCollection$LIVE_INNER_SLIDE_STUTTER_OPT INSTANCE = new LiveConfigSettingKeysCollection$LIVE_INNER_SLIDE_STUTTER_OPT();

    public LiveConfigSettingKeysCollection$LIVE_INNER_SLIDE_STUTTER_OPT() {
        super("live_inner_slide_stutter_opt", "内流场景切换直播间卡顿优化", new LiveInnerSlideStutterConfig(), new LiveInnerSlideStutterConfig(), true);
    }
}
