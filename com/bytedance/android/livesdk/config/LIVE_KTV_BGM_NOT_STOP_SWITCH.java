package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_KTV_BGM_NOT_STOP_SWITCH extends SSettingKey<Boolean> {
    public static final LIVE_KTV_BGM_NOT_STOP_SWITCH INSTANCE = new LIVE_KTV_BGM_NOT_STOP_SWITCH();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_KTV_BGM_NOT_STOP_SWITCH() {
        Boolean bool = Boolean.TRUE;
        super("live_ktv_bgm_not_stop_switch", "解决ktv bgm 未停止兜底开关", bool, bool);
    }
}
