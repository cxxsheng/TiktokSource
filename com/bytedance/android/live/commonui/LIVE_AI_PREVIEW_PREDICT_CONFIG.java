package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdkapi.model.LivePreviewPredictConfig;

/* loaded from: classes16.dex */
public final class LIVE_AI_PREVIEW_PREDICT_CONFIG extends SettingKey<LivePreviewPredictConfig> {
    public static final LIVE_AI_PREVIEW_PREDICT_CONFIG INSTANCE = new LIVE_AI_PREVIEW_PREDICT_CONFIG();

    public LIVE_AI_PREVIEW_PREDICT_CONFIG() {
        super("live_ai_preview_predict_config", "直播端智能预览流预测配置", new LivePreviewPredictConfig(), new LivePreviewPredictConfig());
    }
}
