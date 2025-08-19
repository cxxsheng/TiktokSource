package com.bytedance.android.live.ai.impl.services.liveAnomalyDetection;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AnchorAnomalyRequestBody {

    @SerializedName("payload")
    public final String payload;

    @SerializedName("source")
    public final String source;

    @SerializedName("timestamp")
    public final long timestamp;

    public final AnchorAnomalyRequestBody copy(String str, String str2, long j) {
        return new AnchorAnomalyRequestBody(str, str2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorAnomalyRequestBody)) {
            return false;
        }
        AnchorAnomalyRequestBody anchorAnomalyRequestBody = (AnchorAnomalyRequestBody) obj;
        return Intrinsics.areEqual(this.source, anchorAnomalyRequestBody.source) && Intrinsics.areEqual(this.payload, anchorAnomalyRequestBody.payload) && this.timestamp == anchorAnomalyRequestBody.timestamp;
    }

    public int hashCode() {
        String str = this.source;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.payload;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        long j = this.timestamp;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorAnomalyRequestBody(source=");
        sb.append(this.source);
        sb.append(", payload=");
        sb.append(this.payload);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getPayload() {
        return this.payload;
    }

    public final String getSource() {
        return this.source;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public AnchorAnomalyRequestBody(String str, String str2, long j) {
        this.source = str;
        this.payload = str2;
        this.timestamp = j;
    }
}
