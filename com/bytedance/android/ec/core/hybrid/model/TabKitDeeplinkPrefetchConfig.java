package com.bytedance.android.ec.core.hybrid.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TabKitDeeplinkPrefetchConfig implements Serializable {

    @SerializedName("enable_cf_short_link_prefetch")
    public final boolean enableCFShortLinkPrefetch;

    @SerializedName("enable_cf_short_link_transform")
    public final boolean enableCFShortLinkTransform;

    @SerializedName("rules")
    public final List<TabKitDeeplinkPrefetchRule> rules;

    @SerializedName("short_link_preload_gecko_resource")
    public final List<String> shortLinkPreloadGeckoResource;

    public final TabKitDeeplinkPrefetchConfig copy(boolean z, boolean z2, List<String> list, List<TabKitDeeplinkPrefetchRule> list2) {
        return new TabKitDeeplinkPrefetchConfig(z, z2, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TabKitDeeplinkPrefetchConfig)) {
            return false;
        }
        TabKitDeeplinkPrefetchConfig tabKitDeeplinkPrefetchConfig = (TabKitDeeplinkPrefetchConfig) obj;
        return this.enableCFShortLinkTransform == tabKitDeeplinkPrefetchConfig.enableCFShortLinkTransform && this.enableCFShortLinkPrefetch == tabKitDeeplinkPrefetchConfig.enableCFShortLinkPrefetch && Intrinsics.areEqual(this.shortLinkPreloadGeckoResource, tabKitDeeplinkPrefetchConfig.shortLinkPreloadGeckoResource) && Intrinsics.areEqual(this.rules, tabKitDeeplinkPrefetchConfig.rules);
    }

    public int hashCode() {
        int i = (((this.enableCFShortLinkTransform ? 1231 : 1237) * 31) + (this.enableCFShortLinkPrefetch ? 1231 : 1237)) * 31;
        List<String> list = this.shortLinkPreloadGeckoResource;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<TabKitDeeplinkPrefetchRule> list2 = this.rules;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabKitDeeplinkPrefetchConfig(enableCFShortLinkTransform=");
        sb.append(this.enableCFShortLinkTransform);
        sb.append(", enableCFShortLinkPrefetch=");
        sb.append(this.enableCFShortLinkPrefetch);
        sb.append(", shortLinkPreloadGeckoResource=");
        sb.append(this.shortLinkPreloadGeckoResource);
        sb.append(", rules=");
        sb.append(this.rules);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getEnableCFShortLinkPrefetch() {
        return this.enableCFShortLinkPrefetch;
    }

    public final boolean getEnableCFShortLinkTransform() {
        return this.enableCFShortLinkTransform;
    }

    public final List<TabKitDeeplinkPrefetchRule> getRules() {
        return this.rules;
    }

    public final List<String> getShortLinkPreloadGeckoResource() {
        return this.shortLinkPreloadGeckoResource;
    }

    public TabKitDeeplinkPrefetchConfig() {
        this(false, false, null, null);
    }

    public TabKitDeeplinkPrefetchConfig(boolean z, boolean z2, List<String> list, List<TabKitDeeplinkPrefetchRule> list2) {
        this.enableCFShortLinkTransform = z;
        this.enableCFShortLinkPrefetch = z2;
        this.shortLinkPreloadGeckoResource = list;
        this.rules = list2;
    }
}
