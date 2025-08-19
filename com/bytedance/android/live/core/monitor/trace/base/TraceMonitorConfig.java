package com.bytedance.android.live.core.monitor.trace.base;

import X.C2236981CaD;
import X.C2237051CaK;
import X.C2237061CaL;
import X.C2237131CaS;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class TraceMonitorConfig {
    public static final C2237131CaS Companion = new Object() { // from class: X.1CaS
    };

    @SerializedName("async_upload")
    public boolean asyncUpload;

    @SerializedName("upload_strategy_batch_config")
    public C2237051CaK batchConfig;

    @SerializedName("upload_strategy_batch_config_v2")
    public C2237061CaL batchConfigV2;

    @SerializedName("business_type_blocklist")
    public List<String> businessBlockList;

    @SerializedName("default_expire")
    public int defaultExpire;

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("event_type_blocklist")
    public List<String> eventBlockList;

    @SerializedName("filter_rules")
    public List<C2236981CaD> filterRules;

    @SerializedName("max_packet_size")
    public int maxPacketSize;

    @SerializedName("product_id_blocklist")
    public List<String> productIdBlockList;

    @SerializedName("upload_route_strategy")
    public int uploadRouteStrategy;

    @SerializedName("upload_strategy")
    public int uploadStrategy;

    public final TraceMonitorConfig copy(boolean z, int i, C2237051CaK c2237051CaK, C2237061CaL c2237061CaL, int i2, List<C2236981CaD> list, List<String> list2, List<String> list3, List<String> list4, int i3, int i4, boolean z2) {
        return new TraceMonitorConfig(z, i, c2237051CaK, c2237061CaL, i2, list, list2, list3, list4, i3, i4, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TraceMonitorConfig)) {
            return false;
        }
        TraceMonitorConfig traceMonitorConfig = (TraceMonitorConfig) obj;
        return this.enable == traceMonitorConfig.enable && this.uploadStrategy == traceMonitorConfig.uploadStrategy && Intrinsics.areEqual(this.batchConfig, traceMonitorConfig.batchConfig) && Intrinsics.areEqual(this.batchConfigV2, traceMonitorConfig.batchConfigV2) && this.defaultExpire == traceMonitorConfig.defaultExpire && Intrinsics.areEqual(this.filterRules, traceMonitorConfig.filterRules) && Intrinsics.areEqual(this.eventBlockList, traceMonitorConfig.eventBlockList) && Intrinsics.areEqual(this.businessBlockList, traceMonitorConfig.businessBlockList) && Intrinsics.areEqual(this.productIdBlockList, traceMonitorConfig.productIdBlockList) && this.uploadRouteStrategy == traceMonitorConfig.uploadRouteStrategy && this.maxPacketSize == traceMonitorConfig.maxPacketSize && this.asyncUpload == traceMonitorConfig.asyncUpload;
    }

    public int hashCode() {
        int i = (((this.enable ? 1231 : 1237) * 31) + this.uploadStrategy) * 31;
        C2237051CaK c2237051CaK = this.batchConfig;
        int iHashCode = (i + (c2237051CaK == null ? 0 : c2237051CaK.hashCode())) * 31;
        C2237061CaL c2237061CaL = this.batchConfigV2;
        int iHashCode2 = (((iHashCode + (c2237061CaL == null ? 0 : c2237061CaL.hashCode())) * 31) + this.defaultExpire) * 31;
        List<C2236981CaD> list = this.filterRules;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.eventBlockList;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.businessBlockList;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.productIdBlockList;
        return ((((((iHashCode5 + (list4 != null ? list4.hashCode() : 0)) * 31) + this.uploadRouteStrategy) * 31) + this.maxPacketSize) * 31) + (this.asyncUpload ? 1231 : 1237);
    }

    public String toString() {
        return "TraceMonitorConfig(enable=" + this.enable + ", uploadStrategy=" + this.uploadStrategy + ", batchConfig=" + this.batchConfig + ", batchConfigV2=" + this.batchConfigV2 + ", defaultExpire=" + this.defaultExpire + ", filterRules=" + this.filterRules + ", eventBlockList=" + this.eventBlockList + ", businessBlockList=" + this.businessBlockList + ", productIdBlockList=" + this.productIdBlockList + ", uploadRouteStrategy=" + this.uploadRouteStrategy + ", maxPacketSize=" + this.maxPacketSize + ", asyncUpload=" + this.asyncUpload + ')';
    }

    public final boolean getAsyncUpload() {
        return this.asyncUpload;
    }

    public final C2237051CaK getBatchConfig() {
        return this.batchConfig;
    }

    public final C2237061CaL getBatchConfigV2() {
        return this.batchConfigV2;
    }

    public final List<String> getBusinessBlockList() {
        return this.businessBlockList;
    }

    public final int getDefaultExpire() {
        return this.defaultExpire;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final List<String> getEventBlockList() {
        return this.eventBlockList;
    }

    public final List<C2236981CaD> getFilterRules() {
        return this.filterRules;
    }

    public final int getMaxPacketSize() {
        return this.maxPacketSize;
    }

    public final List<String> getProductIdBlockList() {
        return this.productIdBlockList;
    }

    public final int getUploadRouteStrategy() {
        return this.uploadRouteStrategy;
    }

    public final int getUploadStrategy() {
        return this.uploadStrategy;
    }

    public TraceMonitorConfig() {
        this(false, 0, new C2237051CaK(0, 0), new C2237061CaL(0, 81920), 30, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), 1, 40960, true);
    }

    public final void setAsyncUpload(boolean z) {
        this.asyncUpload = z;
    }

    public final void setBatchConfig(C2237051CaK c2237051CaK) {
        this.batchConfig = c2237051CaK;
    }

    public final void setBatchConfigV2(C2237061CaL c2237061CaL) {
        this.batchConfigV2 = c2237061CaL;
    }

    public final void setBusinessBlockList(List<String> list) {
        this.businessBlockList = list;
    }

    public final void setDefaultExpire(int i) {
        this.defaultExpire = i;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEventBlockList(List<String> list) {
        this.eventBlockList = list;
    }

    public final void setFilterRules(List<C2236981CaD> list) {
        this.filterRules = list;
    }

    public final void setMaxPacketSize(int i) {
        this.maxPacketSize = i;
    }

    public final void setProductIdBlockList(List<String> list) {
        this.productIdBlockList = list;
    }

    public final void setUploadRouteStrategy(int i) {
        this.uploadRouteStrategy = i;
    }

    public final void setUploadStrategy(int i) {
        this.uploadStrategy = i;
    }

    public TraceMonitorConfig(boolean z, int i, C2237051CaK c2237051CaK, C2237061CaL c2237061CaL, int i2, List<C2236981CaD> list, List<String> list2, List<String> list3, List<String> list4, int i3, int i4, boolean z2) {
        this.enable = z;
        this.uploadStrategy = i;
        this.batchConfig = c2237051CaK;
        this.batchConfigV2 = c2237061CaL;
        this.defaultExpire = i2;
        this.filterRules = list;
        this.eventBlockList = list2;
        this.businessBlockList = list3;
        this.productIdBlockList = list4;
        this.uploadRouteStrategy = i3;
        this.maxPacketSize = i4;
        this.asyncUpload = z2;
    }
}
