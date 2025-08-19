package com.bytedance.android.livesdk.config.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveFeedDynamicConfig {

    @SerializedName("live_feed_dynamic_drawer")
    public final List<LiveFeedDynamic> dynamicDrawer;

    @SerializedName("live_feed_dynamic_innerflow")
    public final List<LiveFeedDynamic> dynamicInnerFlow;

    @SerializedName("live_feed_dynamic_outflow")
    public final List<LiveFeedDynamic> dynamicOutFlow;

    @SerializedName("enable")
    public final boolean enable;

    public final LiveFeedDynamicConfig copy(boolean z, List<LiveFeedDynamic> list, List<LiveFeedDynamic> list2, List<LiveFeedDynamic> list3) {
        return new LiveFeedDynamicConfig(z, list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveFeedDynamicConfig)) {
            return false;
        }
        LiveFeedDynamicConfig liveFeedDynamicConfig = (LiveFeedDynamicConfig) obj;
        return this.enable == liveFeedDynamicConfig.enable && Intrinsics.areEqual(this.dynamicOutFlow, liveFeedDynamicConfig.dynamicOutFlow) && Intrinsics.areEqual(this.dynamicInnerFlow, liveFeedDynamicConfig.dynamicInnerFlow) && Intrinsics.areEqual(this.dynamicDrawer, liveFeedDynamicConfig.dynamicDrawer);
    }

    public int hashCode() {
        int i = (this.enable ? 1231 : 1237) * 31;
        List<LiveFeedDynamic> list = this.dynamicOutFlow;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<LiveFeedDynamic> list2 = this.dynamicInnerFlow;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<LiveFeedDynamic> list3 = this.dynamicDrawer;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveFeedDynamicConfig(enable=");
        sb.append(this.enable);
        sb.append(", dynamicOutFlow=");
        sb.append(this.dynamicOutFlow);
        sb.append(", dynamicInnerFlow=");
        sb.append(this.dynamicInnerFlow);
        sb.append(", dynamicDrawer=");
        sb.append(this.dynamicDrawer);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<LiveFeedDynamic> getDynamicDrawer() {
        return this.dynamicDrawer;
    }

    public final List<LiveFeedDynamic> getDynamicInnerFlow() {
        return this.dynamicInnerFlow;
    }

    public final List<LiveFeedDynamic> getDynamicOutFlow() {
        return this.dynamicOutFlow;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public LiveFeedDynamicConfig() {
        this(true, null, null, null);
    }

    public LiveFeedDynamicConfig(boolean z, List<LiveFeedDynamic> list, List<LiveFeedDynamic> list2, List<LiveFeedDynamic> list3) {
        this.enable = z;
        this.dynamicOutFlow = list;
        this.dynamicInnerFlow = list2;
        this.dynamicDrawer = list3;
    }
}
