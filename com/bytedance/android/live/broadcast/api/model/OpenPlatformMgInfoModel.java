package com.bytedance.android.live.broadcast.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes25.dex */
public final class OpenPlatformMgInfoModel implements Serializable {

    @SerializedName("bid_type")
    @Expose
    public Integer bidType;

    @SerializedName("entrance_from")
    @Expose
    public Integer entranceFrom;

    @SerializedName("panel_from")
    @Expose
    public String panelFrom;

    @SerializedName("mp_id")
    @Expose
    public String appId = "";

    @SerializedName("mp_name")
    @Expose
    public String appName = "";

    @SerializedName("icon_url")
    @Expose
    public String appIcon = "";

    @SerializedName("game_summary")
    @Expose
    public String gameSummary = "";

    @SerializedName("game_type")
    @Expose
    public String gameType = "";

    @SerializedName("task_id")
    @Expose
    public String taskId = "";

    @SerializedName("task_source")
    @Expose
    public String taskSource = "pop";

    public final String getAppIcon() {
        return this.appIcon;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final Integer getBidType() {
        return this.bidType;
    }

    public final Integer getEntranceFrom() {
        return this.entranceFrom;
    }

    public final String getGameSummary() {
        return this.gameSummary;
    }

    public final String getGameType() {
        return this.gameType;
    }

    public final String getPanelFrom() {
        return this.panelFrom;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTaskSource() {
        return this.taskSource;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenPlatformMgInfoModel(appId=");
        sb.append(this.appId);
        sb.append(", appName=");
        sb.append(this.appName);
        sb.append(", appIcon=");
        sb.append(this.appIcon);
        sb.append(", gameSummary=");
        sb.append(this.gameSummary);
        sb.append(", gameType=");
        sb.append(this.gameType);
        sb.append(", taskId=");
        sb.append(this.taskId);
        sb.append(", taskSource=");
        sb.append(this.taskSource);
        sb.append(", entranceFrom=");
        sb.append(this.entranceFrom);
        sb.append(", panelFrom=");
        sb.append(this.panelFrom);
        sb.append(", bidType=");
        sb.append(this.bidType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setAppIcon(String str) {
        this.appIcon = str;
    }

    public final void setAppId(String str) {
        this.appId = str;
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setBidType(Integer num) {
        this.bidType = num;
    }

    public final void setEntranceFrom(Integer num) {
        this.entranceFrom = num;
    }

    public final void setGameSummary(String str) {
        this.gameSummary = str;
    }

    public final void setGameType(String str) {
        this.gameType = str;
    }

    public final void setPanelFrom(String str) {
        this.panelFrom = str;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setTaskSource(String str) {
        this.taskSource = str;
    }
}
