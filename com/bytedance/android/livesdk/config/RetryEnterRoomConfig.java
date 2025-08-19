package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes16.dex */
public final class RetryEnterRoomConfig {

    @SerializedName("is_on")
    public boolean LIZ;

    @SerializedName("wait_times")
    public List<Long> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(100L, 500L, 1000L);

    public final List<Long> getWaitTimes() {
        return this.LIZIZ;
    }

    public final boolean isOn() {
        return this.LIZ;
    }
}
