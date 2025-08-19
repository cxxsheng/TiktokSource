package com.bytedance.android.live.ai.api.model;

import X.C17N1;
import X.C21146617iP;
import X.C658270Pl8;
import X.InterfaceC20992016yZ;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RechargeCacheConfig {

    @SerializedName("enable_cache")
    public boolean enableCache;

    @SerializedName("enable_select_cache_diamond_replace")
    public boolean enableCacheDiamondReplace;

    @SerializedName("enable_pre_fetch")
    public boolean enablePreFetch;

    @SerializedName("enable_recharge_btn_click")
    public boolean enableRechargeBtnClick;

    @SerializedName("panel_height_adjust")
    public boolean panelHeightAdjust;

    @SerializedName("cj_default_render_data")
    public String renderData = "";

    @SerializedName("pre_fetch_delay")
    public long preFetchDelay = 6000;

    @SerializedName("pre_fetch_gap_day")
    public int preFetchGapDay = 1;

    @SerializedName("diamond_cache_gap_day")
    public int diamondCacheGapDay = 3;

    @SerializedName("diamond_api_weak_network_opt_delay")
    public long diamondWeakNetworkOptDelay = 2000;

    public final int getDiamondCacheGapDay() {
        return this.diamondCacheGapDay;
    }

    public final long getDiamondWeakNetworkOptDelay() {
        return this.diamondWeakNetworkOptDelay;
    }

    public final boolean getEnableCache() {
        return this.enableCache;
    }

    public final boolean getEnableCacheDiamondReplace() {
        return this.enableCacheDiamondReplace;
    }

    public final boolean getEnablePreFetch() {
        return this.enablePreFetch;
    }

    public final boolean getEnableRechargeBtnClick() {
        return this.enableRechargeBtnClick;
    }

    public final boolean getPanelHeightAdjust() {
        return this.panelHeightAdjust;
    }

    public final long getPreFetchDelay() {
        return this.preFetchDelay;
    }

    public final int getPreFetchGapDay() {
        return this.preFetchGapDay;
    }

    public final String getRenderData() {
        return this.renderData;
    }

    public final boolean enableDiamondApiCache() {
        Boolean bool = (Boolean) ((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getClientABValue(C21146617iP.LJIILJJIL);
        if (!this.enableCache && !bool.booleanValue()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean enableCacheWithStrategy() {
        Boolean bool = (Boolean) ((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getClientABValue(C21146617iP.LJIILJJIL);
        if ((this.enableCache || bool.booleanValue()) && !((Boolean) C17N1.LIZLLL.getValue(null, C17N1.LIZ[2])).booleanValue()) {
            return true;
        }
        return false;
    }

    public final void setDiamondCacheGapDay(int i) {
        this.diamondCacheGapDay = i;
    }

    public final void setDiamondWeakNetworkOptDelay(long j) {
        this.diamondWeakNetworkOptDelay = j;
    }

    public final void setEnableCache(boolean z) {
        this.enableCache = z;
    }

    public final void setEnableCacheDiamondReplace(boolean z) {
        this.enableCacheDiamondReplace = z;
    }

    public final void setEnablePreFetch(boolean z) {
        this.enablePreFetch = z;
    }

    public final void setEnableRechargeBtnClick(boolean z) {
        this.enableRechargeBtnClick = z;
    }

    public final void setPanelHeightAdjust(boolean z) {
        this.panelHeightAdjust = z;
    }

    public final void setPreFetchDelay(long j) {
        this.preFetchDelay = j;
    }

    public final void setPreFetchGapDay(int i) {
        this.preFetchGapDay = i;
    }

    public final void setRenderData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.renderData = str;
    }
}
