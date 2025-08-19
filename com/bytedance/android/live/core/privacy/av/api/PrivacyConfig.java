package com.bytedance.android.live.core.privacy.av.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes25.dex */
public final class PrivacyConfig {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("support_upload_alog_when_error")
    public boolean LIZIZ;

    @SerializedName("support_upload_trace")
    public boolean LIZLLL;

    @SerializedName("support_upload_monitor")
    public boolean LIZJ = true;

    @SerializedName("delay_upload_alog_time")
    public int LJ = 30000;

    @SerializedName("default_check_time")
    public int LJFF = ReportExperiment.REPORT_RANDOM_MAX;

    @SerializedName("disable_checker_biz")
    public List<String> LJI = new ArrayList() { // from class: com.bytedance.android.live.core.privacy.av.api.PrivacyConfig.1
    };

    @SerializedName("supported_upload_to_trace_event_type")
    public List<String> LJII = new ArrayList() { // from class: com.bytedance.android.live.core.privacy.av.api.PrivacyConfig.2
        {
            add("av_status_change");
            add("trigger_detection");
            add("page_life_cycle");
            add("av_operation");
        }
    };

    public final int LIZ() {
        return this.LJFF;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final List<String> LIZJ() {
        return this.LJI;
    }

    public final List<String> LIZLLL() {
        return this.LJII;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public final boolean LJFF() {
        return this.LIZIZ;
    }

    public final boolean LJI() {
        return this.LIZJ;
    }

    public final boolean LJII() {
        return this.LIZLLL;
    }
}
