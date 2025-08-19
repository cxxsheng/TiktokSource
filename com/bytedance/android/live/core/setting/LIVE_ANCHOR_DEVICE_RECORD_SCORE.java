package com.bytedance.android.live.core.setting;

/* loaded from: classes27.dex */
public final class LIVE_ANCHOR_DEVICE_RECORD_SCORE extends SettingKey<Float> {
    public static final LIVE_ANCHOR_DEVICE_RECORD_SCORE INSTANCE = new LIVE_ANCHOR_DEVICE_RECORD_SCORE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ANCHOR_DEVICE_RECORD_SCORE() {
        Float fValueOf = Float.valueOf(7.5f);
        super("live_device_model_record_score", "针对主播端：主播当前机型的录制打分", fValueOf, fValueOf);
    }
}
