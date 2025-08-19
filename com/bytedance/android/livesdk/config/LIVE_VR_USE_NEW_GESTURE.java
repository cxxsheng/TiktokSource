package com.bytedance.android.livesdk.config;

/* loaded from: classes34.dex */
public final class LIVE_VR_USE_NEW_GESTURE extends SSettingKey<Boolean> {
    public static final LIVE_VR_USE_NEW_GESTURE INSTANCE = new LIVE_VR_USE_NEW_GESTURE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_VR_USE_NEW_GESTURE() {
        Boolean bool = Boolean.FALSE;
        super("live_vr_use_new_gesture", "VR直播间是否开启清屏模式支持手势拖拽 && 非清屏模式（VR模式除外）关闭手势拖拽", bool, bool);
    }
}
