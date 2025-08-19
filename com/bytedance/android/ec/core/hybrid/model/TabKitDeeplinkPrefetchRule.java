package com.bytedance.android.ec.core.hybrid.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TabKitDeeplinkPrefetchRule implements Serializable {

    @SerializedName("biz_tag")
    public final String bizTag;

    @SerializedName("prefetch_channel_tag")
    public final String prefetchChannelTag;

    @SerializedName("strategy")
    public final int strategy;

    public final TabKitDeeplinkPrefetchRule copy(int i, String str, String str2) {
        return new TabKitDeeplinkPrefetchRule(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TabKitDeeplinkPrefetchRule)) {
            return false;
        }
        TabKitDeeplinkPrefetchRule tabKitDeeplinkPrefetchRule = (TabKitDeeplinkPrefetchRule) obj;
        return this.strategy == tabKitDeeplinkPrefetchRule.strategy && Intrinsics.areEqual(this.bizTag, tabKitDeeplinkPrefetchRule.bizTag) && Intrinsics.areEqual(this.prefetchChannelTag, tabKitDeeplinkPrefetchRule.prefetchChannelTag);
    }

    public int hashCode() {
        int i = this.strategy * 31;
        String str = this.bizTag;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.prefetchChannelTag;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabKitDeeplinkPrefetchRule(strategy=");
        sb.append(this.strategy);
        sb.append(", bizTag=");
        sb.append(this.bizTag);
        sb.append(", prefetchChannelTag=");
        sb.append(this.prefetchChannelTag);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBizTag() {
        return this.bizTag;
    }

    public final String getPrefetchChannelTag() {
        return this.prefetchChannelTag;
    }

    public final int getStrategy() {
        return this.strategy;
    }

    public TabKitDeeplinkPrefetchRule() {
        this(0, null, null);
    }

    public TabKitDeeplinkPrefetchRule(int i, String str, String str2) {
        this.strategy = i;
        this.bizTag = str;
        this.prefetchChannelTag = str2;
    }
}
