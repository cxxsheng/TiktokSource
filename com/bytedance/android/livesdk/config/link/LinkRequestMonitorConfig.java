package com.bytedance.android.livesdk.config.link;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* loaded from: classes52.dex */
public final class LinkRequestMonitorConfig {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("black_list")
    public ArrayList<String> LIZIZ = new ArrayList<>();

    @SerializedName("threshold")
    public int LIZJ = 1;

    public final ArrayList<String> getBlackList() {
        return this.LIZIZ;
    }

    public final boolean getEnable() {
        return this.LIZ;
    }

    public final int getThreshold() {
        return this.LIZJ;
    }
}
