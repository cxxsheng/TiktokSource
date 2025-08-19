package com.bytedance.android.livesdk.config;

/* loaded from: classes.dex */
public final class LIVE_OPEN_PLATFORM_AUDIENCE_VERSION_CHECK_SWITCH extends SSettingKey<Boolean> {
    public static final LIVE_OPEN_PLATFORM_AUDIENCE_VERSION_CHECK_SWITCH INSTANCE = new LIVE_OPEN_PLATFORM_AUDIENCE_VERSION_CHECK_SWITCH();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_OPEN_PLATFORM_AUDIENCE_VERSION_CHECK_SWITCH() {
        Boolean bool = Boolean.FALSE;
        super("live_open_platform_audience_version_check_switch", "直播开平观众端，审核版本小程序的 schema 校验", bool, bool);
    }
}
