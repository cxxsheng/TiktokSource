package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* loaded from: classes8.dex */
public final class LIVE_AUDIENCE_DEVICE_OVERALL_SCORE extends SettingKey<Float> {
    public static final LIVE_AUDIENCE_DEVICE_OVERALL_SCORE INSTANCE;

    static {
        LIVE_AUDIENCE_DEVICE_OVERALL_SCORE live_audience_device_overall_score = new LIVE_AUDIENCE_DEVICE_OVERALL_SCORE();
        INSTANCE = live_audience_device_overall_score;
        live_audience_device_overall_score.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_AUDIENCE_DEVICE_OVERALL_SCORE() {
        Float fValueOf = Float.valueOf(7.5f);
        super("live_device_model_overall_score", "针对观众端：观众当前机型的综合打分", fValueOf, fValueOf);
    }
}
