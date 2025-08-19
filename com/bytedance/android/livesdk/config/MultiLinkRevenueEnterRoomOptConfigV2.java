package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class MultiLinkRevenueEnterRoomOptConfigV2 {

    @SerializedName("start_event_opt")
    public boolean startEventOpt = true;

    @SerializedName("start_event_opt_version")
    public long startEventOptVersion;

    public final boolean getStartEventOpt() {
        return this.startEventOpt;
    }

    public final long getStartEventOptVersion() {
        return this.startEventOptVersion;
    }

    public final void setStartEventOpt(boolean z) {
        this.startEventOpt = z;
    }

    public final void setStartEventOptVersion(long j) {
        this.startEventOptVersion = j;
    }
}
