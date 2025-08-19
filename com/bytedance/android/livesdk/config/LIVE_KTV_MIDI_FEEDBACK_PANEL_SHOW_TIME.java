package com.bytedance.android.livesdk.config;

import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

/* loaded from: classes52.dex */
public final class LIVE_KTV_MIDI_FEEDBACK_PANEL_SHOW_TIME extends SSettingKey<Long> {
    public static final LIVE_KTV_MIDI_FEEDBACK_PANEL_SHOW_TIME INSTANCE = new LIVE_KTV_MIDI_FEEDBACK_PANEL_SHOW_TIME();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_KTV_MIDI_FEEDBACK_PANEL_SHOW_TIME() {
        Long lValueOf = Long.valueOf(PageSessionHandleDelay.DEFAULT);
        super("live_ktv_midi_feedback_panel_show_time", "midi反馈面板展示时间", lValueOf, lValueOf);
    }
}
