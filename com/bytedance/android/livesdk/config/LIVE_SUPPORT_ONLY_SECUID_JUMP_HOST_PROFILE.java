package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_SUPPORT_ONLY_SECUID_JUMP_HOST_PROFILE extends SSettingKey<Boolean> {
    public static final LIVE_SUPPORT_ONLY_SECUID_JUMP_HOST_PROFILE INSTANCE = new LIVE_SUPPORT_ONLY_SECUID_JUMP_HOST_PROFILE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_SUPPORT_ONLY_SECUID_JUMP_HOST_PROFILE() {
        Boolean bool = Boolean.TRUE;
        super("live_support_only_secuid_jump_host_profile", "是否只支持secUid打开宿主个人主页", bool, bool);
    }
}
