package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes8.dex */
public final class LIVE_VOICE_CHAT_ROOM_SWITCH_SCENE_BEFORE_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_VOICE_CHAT_ROOM_SWITCH_SCENE_BEFORE_ENABLE INSTANCE = new LIVE_VOICE_CHAT_ROOM_SWITCH_SCENE_BEFORE_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_VOICE_CHAT_ROOM_SWITCH_SCENE_BEFORE_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_voice_chat_room_switch_scene_before_enable", "语音聊天室布局切换事件监听", bool, bool);
    }
}
