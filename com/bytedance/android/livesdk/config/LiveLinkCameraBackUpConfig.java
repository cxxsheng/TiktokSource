package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class LiveLinkCameraBackUpConfig {

    @SerializedName("total_switch")
    public boolean LIZ = true;

    @SerializedName("mix_stream_switch")
    public boolean LIZIZ = true;

    @SerializedName("msg_update_switch")
    public boolean LIZJ = true;

    @SerializedName("msg_update_switch_for_anchor")
    public boolean LIZLLL = true;

    @SerializedName("audience_check_linkers_switch")
    public boolean LJ = true;

    @SerializedName("report_ack_msg_switch")
    public boolean LJFF = true;

    @SerializedName("max_diff_count")
    public int LJI = 3;

    public final int getMaxDiffCount() {
        return Math.max(this.LJI, 0);
    }

    public final boolean supportAudienceCheckLinker() {
        if (this.LIZ && this.LJ) {
            return true;
        }
        return false;
    }

    public final boolean supportMixStreamOpt() {
        if (this.LIZ && this.LIZIZ) {
            return true;
        }
        return false;
    }

    public final boolean supportMsgUpdateForAnchor() {
        if (this.LIZ && this.LIZLLL) {
            return true;
        }
        return false;
    }

    public final boolean supportMsgUpdateForAudience() {
        if (this.LIZ && this.LIZJ) {
            return true;
        }
        return false;
    }

    public final boolean supportReportAckMessage() {
        if (this.LIZ && this.LJFF) {
            return true;
        }
        return false;
    }
}
