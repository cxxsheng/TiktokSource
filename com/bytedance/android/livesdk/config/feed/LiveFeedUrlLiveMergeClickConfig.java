package com.bytedance.android.livesdk.config.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveFeedUrlLiveMergeClickConfig {

    @SerializedName("icon_url")
    public String iconUrl;

    @SerializedName("live_feed_url")
    public String liveFeedUrl;

    public final LiveFeedUrlLiveMergeClickConfig copy(String str, String str2) {
        return new LiveFeedUrlLiveMergeClickConfig(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveFeedUrlLiveMergeClickConfig)) {
            return false;
        }
        LiveFeedUrlLiveMergeClickConfig liveFeedUrlLiveMergeClickConfig = (LiveFeedUrlLiveMergeClickConfig) obj;
        return Intrinsics.areEqual(this.iconUrl, liveFeedUrlLiveMergeClickConfig.iconUrl) && Intrinsics.areEqual(this.liveFeedUrl, liveFeedUrlLiveMergeClickConfig.liveFeedUrl);
    }

    public int hashCode() {
        String str = this.iconUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.liveFeedUrl;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveFeedUrlLiveMergeClickConfig(iconUrl=");
        sb.append(this.iconUrl);
        sb.append(", liveFeedUrl=");
        sb.append(this.liveFeedUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getLiveFeedUrl() {
        return this.liveFeedUrl;
    }

    public LiveFeedUrlLiveMergeClickConfig() {
        this(null, null);
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setLiveFeedUrl(String str) {
        this.liveFeedUrl = str;
    }

    public LiveFeedUrlLiveMergeClickConfig(String str, String str2) {
        this.iconUrl = str;
        this.liveFeedUrl = str2;
    }
}
