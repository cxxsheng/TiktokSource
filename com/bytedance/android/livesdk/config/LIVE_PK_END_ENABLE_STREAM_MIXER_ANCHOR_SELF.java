package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_PK_END_ENABLE_STREAM_MIXER_ANCHOR_SELF extends SSettingKey<Boolean> {
    public static final LIVE_PK_END_ENABLE_STREAM_MIXER_ANCHOR_SELF INSTANCE = new LIVE_PK_END_ENABLE_STREAM_MIXER_ANCHOR_SELF();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_PK_END_ENABLE_STREAM_MIXER_ANCHOR_SELF() {
        Boolean bool = Boolean.TRUE;
        super("live_pk_end_enable_stream_mixer_anchor_self", "pk带嘉宾结束时，避免短暂合流画面位置错乱，优化只合主播自己", bool, bool);
    }
}
