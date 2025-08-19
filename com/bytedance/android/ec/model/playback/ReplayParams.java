package com.bytedance.android.ec.model.playback;

import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ReplayParams implements Serializable {
    public Boolean isFromLive;
    public Boolean isFromProductDetail;
    public String newSourceType;
    public JSONObject replayBackQueryEntranceInfo;
    public String targetEntranceInfo;

    public final String getNewSourceType() {
        return this.newSourceType;
    }

    public final JSONObject getReplayBackQueryEntranceInfo() {
        return this.replayBackQueryEntranceInfo;
    }

    public final String getTargetEntranceInfo() {
        return this.targetEntranceInfo;
    }

    public final Boolean isFromLive() {
        return this.isFromLive;
    }

    public final Boolean isFromProductDetail() {
        return this.isFromProductDetail;
    }

    public ReplayParams() {
        Boolean bool = Boolean.FALSE;
        this.isFromProductDetail = bool;
        this.isFromLive = bool;
    }

    public final void setFromLive(Boolean bool) {
        this.isFromLive = bool;
    }

    public final void setFromProductDetail(Boolean bool) {
        this.isFromProductDetail = bool;
    }

    public final void setNewSourceType(String str) {
        this.newSourceType = str;
    }

    public final void setReplayBackQueryEntranceInfo(JSONObject jSONObject) {
        this.replayBackQueryEntranceInfo = jSONObject;
    }

    public final void setTargetEntranceInfo(String str) {
        this.targetEntranceInfo = str;
    }
}
