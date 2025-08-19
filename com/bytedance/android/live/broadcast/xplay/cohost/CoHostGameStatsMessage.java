package com.bytedance.android.live.broadcast.xplay.cohost;

import com.bytedance.android.live.broadcast.xplay.BaseMessageData;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class CoHostGameStatsMessage extends BaseMessageData {

    @SerializedName("restart_xplay")
    public boolean LIZ;

    public final boolean isRestart() {
        return this.LIZ;
    }
}
