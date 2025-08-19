package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes8.dex */
public final class LIVE_LINK_MIC_GUIDE_AUDIENCE_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_LINK_MIC_GUIDE_AUDIENCE_ENABLE INSTANCE = new LIVE_LINK_MIC_GUIDE_AUDIENCE_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_LINK_MIC_GUIDE_AUDIENCE_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_link_mic_guide_audience_enable", "语音直播间观众侧上麦引导开关", bool, bool);
    }
}
