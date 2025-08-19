package com.bytedance.android.ec.core.order;

import X.C362010E1c;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCacheConfig implements Serializable {
    public static final C362010E1c Companion = new Object() { // from class: X.0E1c
    };
    public static final List<String> DEFAULT_BLACK_LIST = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"after_render", "order_list_footer", "order_list_header_sticky", "order_list_scroll", "lower_price_recomendation"});

    @SerializedName("cache_duration")
    public final int cacheDuration;

    @SerializedName("cache_opt")
    public final boolean cacheOpt;

    @SerializedName("cache_order_count")
    public final int cacheOrderCount;

    @SerializedName("node_black_list")
    public final List<String> nodeBlackList;

    @SerializedName("on")
    public final boolean on;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.cacheDuration), Boolean.valueOf(this.cacheOpt), Integer.valueOf(this.cacheOrderCount), this.nodeBlackList, Boolean.valueOf(this.on)};
    }

    public final OrderCacheConfig copy(int i, boolean z, int i2, List<String> nodeBlackList, boolean z2) {
        Intrinsics.checkNotNullParameter(nodeBlackList, "nodeBlackList");
        return new OrderCacheConfig(i, z, i2, nodeBlackList, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OrderCacheConfig) {
            return CheckNpe.checkEqual(((OrderCacheConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OrderCacheConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public final int getCacheDuration() {
        return this.cacheDuration;
    }

    public final boolean getCacheOpt() {
        return this.cacheOpt;
    }

    public final int getCacheOrderCount() {
        return this.cacheOrderCount;
    }

    public final List<String> getNodeBlackList() {
        return this.nodeBlackList;
    }

    public final boolean getOn() {
        return this.on;
    }

    public OrderCacheConfig() {
        this(86400, false, 3, DEFAULT_BLACK_LIST, false);
    }

    public OrderCacheConfig(int i, boolean z, int i2, List<String> nodeBlackList, boolean z2) {
        Intrinsics.checkNotNullParameter(nodeBlackList, "nodeBlackList");
        this.cacheDuration = i;
        this.cacheOpt = z;
        this.cacheOrderCount = i2;
        this.nodeBlackList = nodeBlackList;
        this.on = z2;
    }
}
