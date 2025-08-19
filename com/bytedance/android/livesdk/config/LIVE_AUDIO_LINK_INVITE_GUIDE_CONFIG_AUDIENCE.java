package com.bytedance.android.livesdk.config;

import X.C0CDO;

/* loaded from: classes8.dex */
public final class LIVE_AUDIO_LINK_INVITE_GUIDE_CONFIG_AUDIENCE extends SSettingKey<C0CDO> {
    public static final LIVE_AUDIO_LINK_INVITE_GUIDE_CONFIG_AUDIENCE INSTANCE = new LIVE_AUDIO_LINK_INVITE_GUIDE_CONFIG_AUDIENCE();

    public LIVE_AUDIO_LINK_INVITE_GUIDE_CONFIG_AUDIENCE() {
        super("live_interact_invitation_guide_config_audience", "观众端聊天室上麦之后邀请引导配置", new C0CDO(1, 60), new C0CDO(1, 60));
    }
}
