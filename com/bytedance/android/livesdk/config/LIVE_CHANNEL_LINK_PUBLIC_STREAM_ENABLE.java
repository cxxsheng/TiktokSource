package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_CHANNEL_LINK_PUBLIC_STREAM_ENABLE extends SettingKey<Boolean> {
    public static final LIVE_CHANNEL_LINK_PUBLIC_STREAM_ENABLE INSTANCE = new LIVE_CHANNEL_LINK_PUBLIC_STREAM_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_CHANNEL_LINK_PUBLIC_STREAM_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_chat_channel_public_stream_enable", "频道房语音功能是否开启公共流", bool, bool);
    }
}
