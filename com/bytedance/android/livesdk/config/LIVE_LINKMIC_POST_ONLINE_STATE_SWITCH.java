package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_LINKMIC_POST_ONLINE_STATE_SWITCH extends SSettingKey<Boolean> {
    public static final LIVE_LINKMIC_POST_ONLINE_STATE_SWITCH INSTANCE = new LIVE_LINKMIC_POST_ONLINE_STATE_SWITCH();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_LINKMIC_POST_ONLINE_STATE_SWITCH() {
        Boolean bool = Boolean.TRUE;
        super("live_linkmic_post_online_state_switch", "去除joinChannelSuceess时直接改为在线状态", bool, bool);
    }
}
