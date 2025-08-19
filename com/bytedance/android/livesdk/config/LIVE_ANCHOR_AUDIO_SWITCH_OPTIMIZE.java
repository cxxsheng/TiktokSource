package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_ANCHOR_AUDIO_SWITCH_OPTIMIZE extends SSettingKey<Boolean> {
    public static final LIVE_ANCHOR_AUDIO_SWITCH_OPTIMIZE INSTANCE = new LIVE_ANCHOR_AUDIO_SWITCH_OPTIMIZE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ANCHOR_AUDIO_SWITCH_OPTIMIZE() {
        Boolean bool = Boolean.TRUE;
        super("live_anchor_audio_switch_optimize", "主播switchAudio流程优化开关", bool, bool);
    }
}
