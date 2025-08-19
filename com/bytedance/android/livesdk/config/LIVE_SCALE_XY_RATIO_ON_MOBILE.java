package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_SCALE_XY_RATIO_ON_MOBILE extends SSettingKey<Boolean> {
    public static final LIVE_SCALE_XY_RATIO_ON_MOBILE INSTANCE = new LIVE_SCALE_XY_RATIO_ON_MOBILE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_SCALE_XY_RATIO_ON_MOBILE() {
        Boolean bool = Boolean.TRUE;
        super("live_scale_xy_ratio_on_mobile", "直播ViewCropper在移动端仅使用scaleXY进行等比例缩放", bool, bool);
    }
}
