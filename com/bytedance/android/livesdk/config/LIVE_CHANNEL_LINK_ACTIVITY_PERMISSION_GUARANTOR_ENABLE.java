package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_CHANNEL_LINK_ACTIVITY_PERMISSION_GUARANTOR_ENABLE extends SettingKey<Boolean> {
    public static final LIVE_CHANNEL_LINK_ACTIVITY_PERMISSION_GUARANTOR_ENABLE INSTANCE = new LIVE_CHANNEL_LINK_ACTIVITY_PERMISSION_GUARANTOR_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_CHANNEL_LINK_ACTIVITY_PERMISSION_GUARANTOR_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_chat_channel_activity_permisstion_guarantor_enable", "频道房连麦音视频权限释放白名单页面机制开关", bool, bool);
    }
}
