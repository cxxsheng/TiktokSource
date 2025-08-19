package com.bytedance.android.livelite.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveFeedDynamic {

    @SerializedName("can_draw")
    public final boolean canDraw;

    @SerializedName("enter_source")
    public final String enterSource;

    @SerializedName("live_feed_url")
    public final String liveFeedUrl;

    public final LiveFeedDynamic copy(String str, String str2, boolean z) {
        return new LiveFeedDynamic(str, str2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveFeedDynamic)) {
            return false;
        }
        LiveFeedDynamic liveFeedDynamic = (LiveFeedDynamic) obj;
        return Intrinsics.areEqual(this.enterSource, liveFeedDynamic.enterSource) && Intrinsics.areEqual(this.liveFeedUrl, liveFeedDynamic.liveFeedUrl) && this.canDraw == liveFeedDynamic.canDraw;
    }

    public int hashCode() {
        String str = this.enterSource;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.liveFeedUrl;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.canDraw ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveFeedDynamic(enterSource=");
        sb.append(this.enterSource);
        sb.append(", liveFeedUrl=");
        sb.append(this.liveFeedUrl);
        sb.append(", canDraw=");
        sb.append(this.canDraw);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCanDraw() {
        return this.canDraw;
    }

    public final String getEnterSource() {
        return this.enterSource;
    }

    public final String getLiveFeedUrl() {
        return this.liveFeedUrl;
    }

    public LiveFeedDynamic() {
        this("", "", true);
    }

    public LiveFeedDynamic(String str, String str2, boolean z) {
        this.enterSource = str;
        this.liveFeedUrl = str2;
        this.canDraw = z;
    }
}
