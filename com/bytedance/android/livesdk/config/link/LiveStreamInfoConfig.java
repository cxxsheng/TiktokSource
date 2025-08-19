package com.bytedance.android.livesdk.config.link;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes8.dex */
public final class LiveStreamInfoConfig {

    @SerializedName("receiver_handle_enabled")
    public boolean LIZIZ;

    @SerializedName("interactive_scene")
    public List<String> LIZLLL;

    @SerializedName("type")
    public int LIZ = 1;

    @SerializedName("send_interval")
    public int LIZJ = 1;

    public final List<String> getInteractive_scene() {
        return this.LIZLLL;
    }

    public final boolean getReceiver_handle_enabled() {
        return this.LIZIZ;
    }

    public final int getSend_interval() {
        return this.LIZJ;
    }

    public final int getType() {
        return this.LIZ;
    }
}
