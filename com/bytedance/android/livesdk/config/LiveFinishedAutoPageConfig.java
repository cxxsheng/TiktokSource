package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes52.dex */
public final class LiveFinishedAutoPageConfig {

    @SerializedName("times")
    public int LIZ = 3;

    @SerializedName("enable_auto_page")
    public boolean LIZIZ = true;

    @SerializedName("source_list")
    public List<String> LIZJ;

    @SerializedName("first_skip_list")
    public List<String> LIZLLL;

    public final boolean getEnableAutoPage() {
        return this.LIZIZ;
    }

    public final List<String> getFirstSkipList() {
        return this.LIZLLL;
    }

    public final List<String> getSourceList() {
        return this.LIZJ;
    }

    public final int getTimes() {
        return this.LIZ;
    }
}
