package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes13.dex */
public final class LiveTeaDynamicConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("event_allow_list")
    public List<String> eventAllowList;
    public boolean isTrackAll;

    @SerializedName("param_block_list")
    public List<String> paramBlockList;

    public final boolean getEnable() {
        return this.enable;
    }

    public final List<String> getEventAllowList() {
        return this.eventAllowList;
    }

    public final List<String> getParamBlockList() {
        return this.paramBlockList;
    }

    public final boolean isTrackAll() {
        return this.isTrackAll;
    }

    public LiveTeaDynamicConfig() {
        boolean z;
        List<String> list = this.eventAllowList;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        this.isTrackAll = z;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEventAllowList(List<String> list) {
        this.eventAllowList = list;
    }

    public final void setParamBlockList(List<String> list) {
        this.paramBlockList = list;
    }

    public final void setTrackAll(boolean z) {
        this.isTrackAll = z;
    }
}
