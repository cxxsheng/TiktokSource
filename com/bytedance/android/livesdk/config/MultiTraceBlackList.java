package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public final class MultiTraceBlackList {

    @SerializedName("business_black_list")
    public List<String> LIZ = new ArrayList();

    @SerializedName("event_black_list")
    public List<String> LIZIZ = new ArrayList();

    @SerializedName("step_black_list")
    public List<String> LIZJ = new ArrayList();

    public final List<String> getBusinessBlackList() {
        return this.LIZ;
    }

    public final List<String> getEventBlackList() {
        return this.LIZIZ;
    }

    public final List<String> getStepBlackList() {
        return this.LIZJ;
    }
}
