package com.bytedance.android.ec.model.playback;

import X.C0OGC;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ExplainPlaybackExtraData implements Serializable {
    public static final C0OGC Companion = new Object() { // from class: X.0OGC
    };
    public static final long serialVersionUID = 1;

    @SerializedName("logid")
    public final String logId;

    @SerializedName("now")
    public final long serverTime;

    public final String getLogId() {
        return this.logId;
    }

    public final long getServerTime() {
        return this.serverTime;
    }
}
