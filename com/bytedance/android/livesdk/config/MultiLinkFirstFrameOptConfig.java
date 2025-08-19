package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.backend.BackendSwitchConfig;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes8.dex */
public final class MultiLinkFirstFrameOptConfig {

    @SerializedName("total_enable")
    public boolean totalEnable;

    @SerializedName("init_fast_mode_enable")
    public boolean initFastModeEnable = true;

    @SerializedName("play_modes_intercept_enable")
    public boolean playModesSwitchEnable = true;

    @SerializedName("play_modes_intercept_list")
    public List<Long> playModesInterceptList = CollectionsKt__CollectionsKt.mutableListOf(5L, 7L, 14L, 16L, 29L, 34L);

    @SerializedName("enable_pre_fetch_online_list")
    public boolean enablePreFetchOnlineList = true;

    @SerializedName("enable_pre_adjust_live_player_view")
    public boolean enablePreAdjustLivePlayerView = true;

    @SerializedName("enable_opt_float_window_sei_merge_data")
    public boolean enableOptFloatWindowSeiMergeData = true;

    @SerializedName("enable_opt_message_manager_init")
    public boolean enableOptMessageManagerInit = true;

    @SerializedName("disable_init_enter_room_info")
    public boolean disableInitEnterRoomInfo = true;

    @SerializedName("opt_audience_room_open_status_update_time")
    public boolean optAudienceRoomOpenStatusUpdateTime = true;

    @SerializedName("link_map_size_exception_opt")
    public boolean linkMapSizeExceptionOpt = true;

    public final List<Long> getPlayModeInterceptList() {
        return this.playModesInterceptList;
    }

    public final boolean isInitFastModeEnable() {
        return this.initFastModeEnable;
    }

    public final boolean isPlayModesInterceptEnable() {
        return this.playModesSwitchEnable;
    }

    public final boolean isTotalEnable() {
        return this.totalEnable;
    }

    public final boolean disableInitEnterRoomInfoOpt() {
        if (this.totalEnable && this.disableInitEnterRoomInfo) {
            return true;
        }
        return false;
    }

    public final boolean enableFloatWindowSeiMergeDataOpt() {
        if (this.totalEnable && this.enableOptFloatWindowSeiMergeData) {
            return true;
        }
        return false;
    }

    public final boolean enableInitMessageManagerOpt() {
        if (this.totalEnable && this.enableOptMessageManagerInit) {
            return true;
        }
        return false;
    }

    public final boolean enableLinkMapSizeExceptionOpt() {
        if (this.totalEnable && this.linkMapSizeExceptionOpt) {
            return true;
        }
        return false;
    }

    public final boolean enableOptAudienceRoomOpenStatusUpdateTime() {
        if (this.totalEnable && this.optAudienceRoomOpenStatusUpdateTime) {
            return true;
        }
        return false;
    }

    public final boolean enablePreAdjustRenderView() {
        if (this.totalEnable && this.enablePreAdjustLivePlayerView) {
            return true;
        }
        return false;
    }

    public final boolean enablePreFetchListData() {
        BackendSwitchConfig value;
        if (!this.totalEnable || !this.enablePreFetchOnlineList || (value = LiveInfraSettingKeys.LIVE_ROOM_BACKEND_BUSINESS_SWITCH.getValue()) == null || !value.getMultiLinkListV2()) {
            return false;
        }
        return true;
    }
}
