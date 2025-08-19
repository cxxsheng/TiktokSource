package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class MULTI_LINK_AUDIO_PERMISSION_TASK_DELAY extends SSettingKey<Long> {
    public static final MULTI_LINK_AUDIO_PERMISSION_TASK_DELAY INSTANCE = new MULTI_LINK_AUDIO_PERMISSION_TASK_DELAY();

    public MULTI_LINK_AUDIO_PERMISSION_TASK_DELAY() {
        super("multi_link_audio_permission_task_delay", "多人场景的音频采集白名单机制任务延时配置", 1000L, 1000L);
    }
}
