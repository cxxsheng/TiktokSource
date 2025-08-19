package com.bytedance.android.livesdk.config;

import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes8.dex */
public final class InteractiveSongMvCheckConfig {

    @SerializedName("sei_examine_max_diff")
    public final long LIZ = PageSessionHandleDelay.DEFAULT;

    @SerializedName("sei_examine_timer_diff")
    public final long LIZIZ = PageSessionHandleDelay.DEFAULT;

    @SerializedName("sei_send_timer_diff")
    public final long LIZJ = 1000;

    @SerializedName("adjust_min_offset_diff")
    public final long LIZLLL = 1000;

    @SerializedName("adjust_max_offset_diff")
    public final long LJ = 5000;

    @SerializedName("adjust_min_time_diff")
    public final long LJFF = 5000;

    @SerializedName("adjust_max_time_diff")
    public final long LJI = 20000;

    public final long getAdjustMaxOffsetDiff() {
        return this.LJ;
    }

    public final long getAdjustMaxTimeDiff() {
        return this.LJI;
    }

    public final long getAdjustMinOffsetDiff() {
        return this.LIZLLL;
    }

    public final long getAdjustMinTimeDiff() {
        return this.LJFF;
    }

    public final long getSeiExamineTimerDiff() {
        return this.LIZIZ;
    }

    public final long getSeiSendTimerDiff() {
        return this.LIZJ;
    }
}
