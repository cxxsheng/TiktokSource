package com.bytedance.android.live.ai.impl.services.liveProfileCardPreload;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ProfileCardPreloadPredictResultStrategy {

    @SerializedName("result_map")
    public final Map<String, Object> resultMap;

    @SerializedName("start_predict_timestamp")
    public final long startPredictTimestamp;

    public final ProfileCardPreloadPredictResultStrategy copy(long j, Map<String, ? extends Object> map) {
        return new ProfileCardPreloadPredictResultStrategy(j, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileCardPreloadPredictResultStrategy)) {
            return false;
        }
        ProfileCardPreloadPredictResultStrategy profileCardPreloadPredictResultStrategy = (ProfileCardPreloadPredictResultStrategy) obj;
        return this.startPredictTimestamp == profileCardPreloadPredictResultStrategy.startPredictTimestamp && Intrinsics.areEqual(this.resultMap, profileCardPreloadPredictResultStrategy.resultMap);
    }

    public int hashCode() {
        long j = this.startPredictTimestamp;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        Map<String, Object> map = this.resultMap;
        return i + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileCardPreloadPredictResultStrategy(startPredictTimestamp=");
        sb.append(this.startPredictTimestamp);
        sb.append(", resultMap=");
        sb.append(this.resultMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> getResultMap() {
        return this.resultMap;
    }

    public final long getStartPredictTimestamp() {
        return this.startPredictTimestamp;
    }

    public ProfileCardPreloadPredictResultStrategy() {
        this(0L, null);
    }

    public ProfileCardPreloadPredictResultStrategy(long j, Map<String, ? extends Object> map) {
        this.startPredictTimestamp = j;
        this.resultMap = map;
    }
}
