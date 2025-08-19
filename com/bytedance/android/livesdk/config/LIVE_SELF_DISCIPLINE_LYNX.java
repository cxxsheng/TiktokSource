package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_SELF_DISCIPLINE_LYNX extends SSettingKey<SelfDisciplineLynxConfig> {
    public static final LIVE_SELF_DISCIPLINE_LYNX INSTANCE = new LIVE_SELF_DISCIPLINE_LYNX();

    public LIVE_SELF_DISCIPLINE_LYNX() {
        super("live_attention_room_lynx", "自律模式Lynx资源配置", new SelfDisciplineLynxConfig(), new SelfDisciplineLynxConfig());
    }
}
