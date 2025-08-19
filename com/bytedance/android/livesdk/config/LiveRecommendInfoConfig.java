package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes16.dex */
public final class LiveRecommendInfoConfig {

    @SerializedName("enable")
    public boolean LIZ = true;

    @SerializedName("event_list")
    public List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("black_list")
    public List<String> LIZJ = CollectionsKt__CollectionsKt.emptyList();

    public final List<String> getBlackList() {
        return this.LIZJ;
    }

    public final boolean getEnable() {
        return this.LIZ;
    }

    public final List<String> getEventList() {
        return this.LIZIZ;
    }
}
