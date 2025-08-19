package com.bytedance.android.livesdk.config.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LiveFeedAdParams {

    @SerializedName("ad_id")
    public final String adId;

    @SerializedName("coupon_api_params")
    public final JsonObject couponApiParams;

    @SerializedName("creative_id")
    public final String creativeId;

    @SerializedName("ecpm")
    public final Double ecpm;

    @SerializedName("live_sdk_info_extra")
    public final String liveSDKInfoExtra;

    @SerializedName("log_extra")
    public final String logExtra;

    public final LiveFeedAdParams copy(String str, String str2, String str3, String str4, Double d, JsonObject jsonObject) {
        return new LiveFeedAdParams(str, str2, str3, str4, d, jsonObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveFeedAdParams)) {
            return false;
        }
        LiveFeedAdParams liveFeedAdParams = (LiveFeedAdParams) obj;
        return Intrinsics.areEqual(this.adId, liveFeedAdParams.adId) && Intrinsics.areEqual(this.creativeId, liveFeedAdParams.creativeId) && Intrinsics.areEqual(this.logExtra, liveFeedAdParams.logExtra) && Intrinsics.areEqual(this.liveSDKInfoExtra, liveFeedAdParams.liveSDKInfoExtra) && Intrinsics.areEqual((Object) this.ecpm, (Object) liveFeedAdParams.ecpm) && Intrinsics.areEqual(this.couponApiParams, liveFeedAdParams.couponApiParams);
    }

    public int hashCode() {
        String str = this.adId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.creativeId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.logExtra;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.liveSDKInfoExtra;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d = this.ecpm;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        JsonObject jsonObject = this.couponApiParams;
        return iHashCode5 + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveFeedAdParams(adId=");
        sb.append(this.adId);
        sb.append(", creativeId=");
        sb.append(this.creativeId);
        sb.append(", logExtra=");
        sb.append(this.logExtra);
        sb.append(", liveSDKInfoExtra=");
        sb.append(this.liveSDKInfoExtra);
        sb.append(", ecpm=");
        sb.append(this.ecpm);
        sb.append(", couponApiParams=");
        sb.append(this.couponApiParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAdId() {
        return this.adId;
    }

    public final JsonObject getCouponApiParams() {
        return this.couponApiParams;
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final Double getEcpm() {
        return this.ecpm;
    }

    public final String getLiveSDKInfoExtra() {
        return this.liveSDKInfoExtra;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public LiveFeedAdParams() {
        this("", "", "", "", null, null);
    }

    public LiveFeedAdParams(String str, String str2, String str3, String str4, Double d, JsonObject jsonObject) {
        this.adId = str;
        this.creativeId = str2;
        this.logExtra = str3;
        this.liveSDKInfoExtra = str4;
        this.ecpm = d;
        this.couponApiParams = jsonObject;
    }
}
