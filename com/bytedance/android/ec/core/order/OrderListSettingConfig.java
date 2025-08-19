package com.bytedance.android.ec.core.order;

import X.C347260Dcf;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderListSettingConfig implements Serializable {
    public static final C347260Dcf Companion = new Object() { // from class: X.0Dcf
    };

    @SerializedName("big_font_switch")
    public final boolean bigFontSwitch;

    @SerializedName("click_debounce_duration")
    public final int clickDebounceDuration;

    @SerializedName("click_debounce_switch")
    public final boolean clickDebounceSwitch;

    @SerializedName("disable_incremental_facade")
    public final boolean disableIncrementalFacade;

    @SerializedName("drawable_reset_pre_fetch")
    public final boolean drawableResetPreFetch;

    @SerializedName("enable_container_clip_children")
    public final boolean enableContainerClipChildren;

    @SerializedName("enable_first_enter_quick_dispatch")
    public final boolean enableFirstEnterQuickDispatch;

    @SerializedName("enableNewEventChainLogic")
    public final boolean enableNewEventChainLogic;

    @SerializedName("opt_search_skeleton_delay_hide_duration")
    public final long hideSkeletonDelayDuration;

    @SerializedName("bridge_lynx_url")
    public final String lynxBridgeUrl;

    @SerializedName("opt_cart_track")
    public final boolean optCartTrack;

    @SerializedName("order_list_recommend_lynx_url")
    public final String orderListGULUrl;

    @SerializedName("order_search_result_recommend_h5_url")
    public final String orderSearchGULUrl;

    @SerializedName("yata_render_max_duration")
    public final long yataRenderMaxDuration;

    public final Object[] LIZ() {
        return new Object[]{this.orderListGULUrl, this.orderSearchGULUrl, this.lynxBridgeUrl, Boolean.valueOf(this.bigFontSwitch), Boolean.valueOf(this.clickDebounceSwitch), Integer.valueOf(this.clickDebounceDuration), Boolean.valueOf(this.enableNewEventChainLogic), Boolean.valueOf(this.disableIncrementalFacade), Boolean.valueOf(this.enableFirstEnterQuickDispatch), Long.valueOf(this.yataRenderMaxDuration), Boolean.valueOf(this.optCartTrack), Long.valueOf(this.hideSkeletonDelayDuration), Boolean.valueOf(this.enableContainerClipChildren), Boolean.valueOf(this.drawableResetPreFetch)};
    }

    public final OrderListSettingConfig copy(String orderListGULUrl, String orderSearchGULUrl, String lynxBridgeUrl, boolean z, boolean z2, int i, boolean z3, boolean z4, boolean z5, long j, boolean z6, long j2, boolean z7, boolean z8) {
        Intrinsics.checkNotNullParameter(orderListGULUrl, "orderListGULUrl");
        Intrinsics.checkNotNullParameter(orderSearchGULUrl, "orderSearchGULUrl");
        Intrinsics.checkNotNullParameter(lynxBridgeUrl, "lynxBridgeUrl");
        return new OrderListSettingConfig(orderListGULUrl, orderSearchGULUrl, lynxBridgeUrl, z, z2, i, z3, z4, z5, j, z6, j2, z7, z8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OrderListSettingConfig) {
            return CheckNpe.checkEqual(((OrderListSettingConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OrderListSettingConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final boolean getBigFontSwitch() {
        return this.bigFontSwitch;
    }

    public final int getClickDebounceDuration() {
        return this.clickDebounceDuration;
    }

    public final boolean getClickDebounceSwitch() {
        return this.clickDebounceSwitch;
    }

    public final boolean getDisableIncrementalFacade() {
        return this.disableIncrementalFacade;
    }

    public final boolean getDrawableResetPreFetch() {
        return this.drawableResetPreFetch;
    }

    public final boolean getEnableContainerClipChildren() {
        return this.enableContainerClipChildren;
    }

    public final boolean getEnableFirstEnterQuickDispatch() {
        return this.enableFirstEnterQuickDispatch;
    }

    public final boolean getEnableNewEventChainLogic() {
        return this.enableNewEventChainLogic;
    }

    public final long getHideSkeletonDelayDuration() {
        return this.hideSkeletonDelayDuration;
    }

    public final String getLynxBridgeUrl() {
        return this.lynxBridgeUrl;
    }

    public final boolean getOptCartTrack() {
        return this.optCartTrack;
    }

    public final String getOrderListGULUrl() {
        return this.orderListGULUrl;
    }

    public final String getOrderSearchGULUrl() {
        return this.orderSearchGULUrl;
    }

    public final long getYataRenderMaxDuration() {
        return this.yataRenderMaxDuration;
    }

    public OrderListSettingConfig() {
        this("https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/yata_gul_container/app/template.js", "sslocal://webcast_webview?type=fullscreen&url=https%3A%2F%2Fffh.jinritemai.com%2Fforest%2Frender%2Ffe%2Ftemplate%2Fchannel%2Fecommerce_orders_yata%2Fhtml%2Fsearch_gyl.html%3F__pia_manifest__%3D%257B%2522page_name%2522%253A%2522search_gyl%2522%252C%2522public_path%2522%253A%2522https%253A%252F%252Flf-webcast-sourcecdn-tos.bytegecko.com%252Fobj%252Fbyte-gurd-source%252F10181%252Fgecko%252Fresource%252Fecommerce_orders_yata%252F%2522%257D&disable_host_jsb_method=1&disable_thread_spread=1&warmup_pia_worker=1&loader_name=forest&hide_nav_bar=1&status_bar_color=black&trans_status_bar=1&web_bg_color=%23FFFFFF&disable_input_scroll=1&use_pia=1&use_wk_falcon=1", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecommerce_lynx_event_page/lynx/views/app/template.js", false, true, 300, false, false, false, 1000L, false, 2000L, false, true);
    }

    public OrderListSettingConfig(String orderListGULUrl, String orderSearchGULUrl, String lynxBridgeUrl, boolean z, boolean z2, int i, boolean z3, boolean z4, boolean z5, long j, boolean z6, long j2, boolean z7, boolean z8) {
        Intrinsics.checkNotNullParameter(orderListGULUrl, "orderListGULUrl");
        Intrinsics.checkNotNullParameter(orderSearchGULUrl, "orderSearchGULUrl");
        Intrinsics.checkNotNullParameter(lynxBridgeUrl, "lynxBridgeUrl");
        this.orderListGULUrl = orderListGULUrl;
        this.orderSearchGULUrl = orderSearchGULUrl;
        this.lynxBridgeUrl = lynxBridgeUrl;
        this.bigFontSwitch = z;
        this.clickDebounceSwitch = z2;
        this.clickDebounceDuration = i;
        this.enableNewEventChainLogic = z3;
        this.disableIncrementalFacade = z4;
        this.enableFirstEnterQuickDispatch = z5;
        this.yataRenderMaxDuration = j;
        this.optCartTrack = z6;
        this.hideSkeletonDelayDuration = j2;
        this.enableContainerClipChildren = z7;
        this.drawableResetPreFetch = z8;
    }
}
