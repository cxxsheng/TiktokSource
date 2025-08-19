package com.bytedance.android.livesdk.config.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LiveFeedHybridAdParams {

    @SerializedName("ad_id")
    public final String adId;

    @SerializedName("creative_id")
    public final String creativeId;

    @SerializedName("log_extra")
    public final String logExtra;

    public final LiveFeedHybridAdParams copy(String str, String str2, String str3) {
        return new LiveFeedHybridAdParams(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveFeedHybridAdParams)) {
            return false;
        }
        LiveFeedHybridAdParams liveFeedHybridAdParams = (LiveFeedHybridAdParams) obj;
        return Intrinsics.areEqual(this.adId, liveFeedHybridAdParams.adId) && Intrinsics.areEqual(this.creativeId, liveFeedHybridAdParams.creativeId) && Intrinsics.areEqual(this.logExtra, liveFeedHybridAdParams.logExtra);
    }

    public int hashCode() {
        String str = this.adId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.creativeId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.logExtra;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveFeedHybridAdParams(adId=");
        sb.append(this.adId);
        sb.append(", creativeId=");
        sb.append(this.creativeId);
        sb.append(", logExtra=");
        sb.append(this.logExtra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAdId() {
        return this.adId;
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public LiveFeedHybridAdParams() {
        this("", "", "");
    }

    public LiveFeedHybridAdParams(String str, String str2, String str3) {
        this.adId = str;
        this.creativeId = str2;
        this.logExtra = str3;
    }
}
