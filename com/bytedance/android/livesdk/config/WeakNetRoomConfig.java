package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes16.dex */
public final class WeakNetRoomConfig {

    @SerializedName("is_on_weak_net")
    public boolean LIZ;

    @SerializedName("wait_times_for_weak_net")
    public List<Long> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(300L, 1500L, Long.valueOf(PageSessionHandleDelay.DEFAULT));

    @SerializedName("split_request_skip")
    public boolean LIZJ;

    public final boolean getSplitRequestSkip() {
        return this.LIZJ;
    }

    public final List<Long> getWaitTimesForWeakNet() {
        return this.LIZIZ;
    }

    public final boolean isOnWeakNet() {
        return this.LIZ;
    }
}
