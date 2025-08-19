package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class INTERACT_KEEP_AUDIO_PERMISSION_WHITE_ACTIVITY extends SSettingKey<String[]> {
    public static final INTERACT_KEEP_AUDIO_PERMISSION_WHITE_ACTIVITY INSTANCE = new INTERACT_KEEP_AUDIO_PERMISSION_WHITE_ACTIVITY();

    public INTERACT_KEEP_AUDIO_PERMISSION_WHITE_ACTIVITY() {
        super("interact_keep_audio_permisson_white_activity", "跳转目标activity，保持音频的白名单页面", new String[]{"CloudGameActivity", "PortraitCloudGameActivity"}, new String[]{"CloudGameActivity", "PortraitCloudGameActivity"});
    }
}
