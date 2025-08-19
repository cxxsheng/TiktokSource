package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_KTV_MIDI_LYRIC_LOAD_TIME_OUT_DURATION extends SSettingKey<Long> {
    public static final LIVE_KTV_MIDI_LYRIC_LOAD_TIME_OUT_DURATION INSTANCE = new LIVE_KTV_MIDI_LYRIC_LOAD_TIME_OUT_DURATION();

    public LIVE_KTV_MIDI_LYRIC_LOAD_TIME_OUT_DURATION() {
        super("live_ktv_midi_lyric_load_time_out_duration", "KTV歌词和midi加载超时时长 (单位 ms)", 5000L, 5000L);
    }
}
