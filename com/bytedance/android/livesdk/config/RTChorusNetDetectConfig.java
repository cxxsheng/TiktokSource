package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes8.dex */
public final class RTChorusNetDetectConfig {

    @SerializedName("detect_count")
    public int LIZ = 2;

    @SerializedName("rtt_threshold")
    public int LIZIZ = CameraPositionSearchWaitTime.DEFAULT;

    @SerializedName("min_people")
    public int LIZJ = 3;

    @SerializedName("assign_lead_need_detect")
    public boolean LIZLLL = true;

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final boolean getAssignLeadDetect() {
        return this.LIZLLL;
    }
}
