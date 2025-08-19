package com.bytedance.android.live.ai.impl.services.previewShowScorePredict;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PreviewShowScorePredictResultStrategy {

    @SerializedName("predict_type")
    public final Integer predictType;

    @SerializedName("result_map")
    public final Map<String, Object> resultMap;

    @SerializedName("start_predict_timestamp")
    public final long startPredictTimestamp;

    public final PreviewShowScorePredictResultStrategy copy(Integer num, long j, Map<String, ? extends Object> map) {
        return new PreviewShowScorePredictResultStrategy(num, j, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreviewShowScorePredictResultStrategy)) {
            return false;
        }
        PreviewShowScorePredictResultStrategy previewShowScorePredictResultStrategy = (PreviewShowScorePredictResultStrategy) obj;
        return Intrinsics.areEqual(this.predictType, previewShowScorePredictResultStrategy.predictType) && this.startPredictTimestamp == previewShowScorePredictResultStrategy.startPredictTimestamp && Intrinsics.areEqual(this.resultMap, previewShowScorePredictResultStrategy.resultMap);
    }

    public int hashCode() {
        Integer num = this.predictType;
        int iHashCode = num == null ? 0 : num.hashCode();
        long j = this.startPredictTimestamp;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Map<String, Object> map = this.resultMap;
        return i + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewShowScorePredictResultStrategy(predictType=");
        sb.append(this.predictType);
        sb.append(", startPredictTimestamp=");
        sb.append(this.startPredictTimestamp);
        sb.append(", resultMap=");
        sb.append(this.resultMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getPredictType() {
        return this.predictType;
    }

    public final Map<String, Object> getResultMap() {
        return this.resultMap;
    }

    public final long getStartPredictTimestamp() {
        return this.startPredictTimestamp;
    }

    public PreviewShowScorePredictResultStrategy() {
        this(null, 0L, null);
    }

    public PreviewShowScorePredictResultStrategy(Integer num, long j, Map<String, ? extends Object> map) {
        this.predictType = num;
        this.startPredictTimestamp = j;
        this.resultMap = map;
    }
}
