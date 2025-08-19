package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_AUDIO_ANCHOR_SEND_NO_LINK_SEI extends SettingKey<Boolean> {
    public static final LIVE_AUDIO_ANCHOR_SEND_NO_LINK_SEI INSTANCE = new LIVE_AUDIO_ANCHOR_SEND_NO_LINK_SEI();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_AUDIO_ANCHOR_SEND_NO_LINK_SEI() {
        Boolean bool = Boolean.TRUE;
        super("live_audio_anchor_send_no_link_sei", "语音聊天室无人连线sei发送控制开关", bool, bool);
    }
}
