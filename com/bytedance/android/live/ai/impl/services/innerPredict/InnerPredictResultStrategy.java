package com.bytedance.android.live.ai.impl.services.innerPredict;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class InnerPredictResultStrategy {

    @SerializedName("predict_type")
    public final String predictType;

    @SerializedName("result_map")
    public final Map<String, Object> resultMap;

    @SerializedName("start_predict_timestamp")
    public final long startPredictTimestamp;

    public final InnerPredictResultStrategy copy(String str, long j, Map<String, ? extends Object> map) {
        return new InnerPredictResultStrategy(str, j, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InnerPredictResultStrategy)) {
            return false;
        }
        InnerPredictResultStrategy innerPredictResultStrategy = (InnerPredictResultStrategy) obj;
        return Intrinsics.areEqual(this.predictType, innerPredictResultStrategy.predictType) && this.startPredictTimestamp == innerPredictResultStrategy.startPredictTimestamp && Intrinsics.areEqual(this.resultMap, innerPredictResultStrategy.resultMap);
    }

    public int hashCode() {
        String str = this.predictType;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.startPredictTimestamp;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Map<String, Object> map = this.resultMap;
        return i + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InnerPredictResultStrategy(predictType=");
        sb.append(this.predictType);
        sb.append(", startPredictTimestamp=");
        sb.append(this.startPredictTimestamp);
        sb.append(", resultMap=");
        sb.append(this.resultMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getPredictType() {
        return this.predictType;
    }

    public final Map<String, Object> getResultMap() {
        return this.resultMap;
    }

    public final long getStartPredictTimestamp() {
        return this.startPredictTimestamp;
    }

    public InnerPredictResultStrategy() {
        this(null, 0L, null);
    }

    public InnerPredictResultStrategy(String str, long j, Map<String, ? extends Object> map) {
        this.predictType = str;
        this.startPredictTimestamp = j;
        this.resultMap = map;
    }
}
