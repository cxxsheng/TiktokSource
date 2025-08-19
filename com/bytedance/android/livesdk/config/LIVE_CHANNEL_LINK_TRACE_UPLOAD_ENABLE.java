package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_CHANNEL_LINK_TRACE_UPLOAD_ENABLE extends SettingKey<Boolean> {
    public static final LIVE_CHANNEL_LINK_TRACE_UPLOAD_ENABLE INSTANCE = new LIVE_CHANNEL_LINK_TRACE_UPLOAD_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_CHANNEL_LINK_TRACE_UPLOAD_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_chat_channel_enable_audio_trace_upload", "频道房连麦trace上报", bool, bool);
    }
}
