package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class ENABLE_GUEST_LINK_AUTO_SILENCE_SETTING extends SSettingKey<Boolean> {
    public static final ENABLE_GUEST_LINK_AUTO_SILENCE_SETTING INSTANCE = new ENABLE_GUEST_LINK_AUTO_SILENCE_SETTING();

    /* JADX WARN: Illegal instructions before constructor call */
    public ENABLE_GUEST_LINK_AUTO_SILENCE_SETTING() {
        Boolean bool = Boolean.TRUE;
        super("enable_guest_link_auto_silence_setting", "聊天室设置面板是否展示观众连线默认静音设置项", bool, bool);
    }
}
