package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes8.dex */
public final class LIVE_VOICE_CHAT_ANCHOR_SWITCH_SCENE_UPDATE_KTV_OPEN_TWICE_OPTIMIZE extends SSettingKey<Boolean> {
    public static final LIVE_VOICE_CHAT_ANCHOR_SWITCH_SCENE_UPDATE_KTV_OPEN_TWICE_OPTIMIZE INSTANCE = new LIVE_VOICE_CHAT_ANCHOR_SWITCH_SCENE_UPDATE_KTV_OPEN_TWICE_OPTIMIZE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_VOICE_CHAT_ANCHOR_SWITCH_SCENE_UPDATE_KTV_OPEN_TWICE_OPTIMIZE() {
        Boolean bool = Boolean.TRUE;
        super("live_voice_chat_anchor_switch_scene_update_ktv_open_twice_optimize", "[兜底]避免语音聊天室/KTV接收swtich_scene消息时更新KTV开启状态两次", bool, bool);
    }
}
