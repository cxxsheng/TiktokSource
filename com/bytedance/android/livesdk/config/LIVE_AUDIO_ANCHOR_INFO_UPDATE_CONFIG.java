package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_AUDIO_ANCHOR_INFO_UPDATE_CONFIG extends SSettingKey<Boolean> {
    public static final LIVE_AUDIO_ANCHOR_INFO_UPDATE_CONFIG INSTANCE = new LIVE_AUDIO_ANCHOR_INFO_UPDATE_CONFIG();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_AUDIO_ANCHOR_INFO_UPDATE_CONFIG() {
        Boolean bool = Boolean.TRUE;
        super("live_audio_anchor_info_update_config", "语音聊天室1V8，主播信息更新回调", bool, bool);
    }
}
