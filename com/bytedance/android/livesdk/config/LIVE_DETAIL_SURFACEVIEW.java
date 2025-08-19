package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_DETAIL_SURFACEVIEW extends SSettingKey<Boolean> {
    public static final LIVE_DETAIL_SURFACEVIEW INSTANCE = new LIVE_DETAIL_SURFACEVIEW();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_DETAIL_SURFACEVIEW() {
        Boolean bool = Boolean.FALSE;
        super("live_detail_surfaceview", "混滑容器支持surfaceview", bool, bool, "true:使用surfaceview", "false:不使用surfaceview");
    }
}
