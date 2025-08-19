package com.bytedance.android.live.broadcast.api.model;

import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes25.dex */
public class PermissionResult {
    public static final String[] AUTH_TYPES = {"others", "enterprise"};

    @SerializedName("announcement")
    public AnnouncementInfo announcementInfo;

    @SerializedName("authentication_type")
    public int authType;

    @SerializedName("broadcast_config")
    public ScheduledSettingInfo broadcastConfig;

    @SerializedName("buy_subscribe_switch")
    public int canBuyVIP;

    @SerializedName("shop_playback")
    public boolean commerceReplay;

    @SerializedName("shop_request_explain")
    public boolean commerceRequestExplain;

    @SerializedName("show_gift_setting_switch")
    public int giftSettingSwitch;

    @SerializedName("group_chat")
    public int groupChat;

    @SerializedName("highlight")
    public int highlight;

    @SerializedName("live_commercial")
    public boolean liveCommercial;

    @SerializedName("play_back")
    public int playBack;

    @SerializedName("realtime_playback")
    public boolean realTimePlayback;

    @SerializedName("record")
    public int record;

    @SerializedName("last_room")
    public LastRoomInfo roomInfo;

    @SerializedName("show_live_life_entry")
    public int showGroupPurchaseEntry;

    @SerializedName("stamps")
    public List<Integer> stamps;

    @SerializedName("welfare_info")
    public WelfarePermissionInfo welfarePermissionInfo;

    public int getGiftSettingSwitch() {
        return this.giftSettingSwitch;
    }

    public int getHighlight() {
        return this.highlight;
    }

    public int getPlayBack() {
        return this.playBack;
    }

    public int getRecord() {
        return this.record;
    }

    public boolean hasCommercialPermission() {
        return this.liveCommercial;
    }

    public boolean shouldShowGroupPurchaseEntry() {
        if (this.showGroupPurchaseEntry == 1) {
            return true;
        }
        return false;
    }

    public String getAuthTypeExcludeDefault() {
        int i = this.authType;
        if (i > 0) {
            String[] strArr = AUTH_TYPES;
            if (i < strArr.length) {
                return strArr[i];
            }
            return null;
        }
        return null;
    }

    public String getAuthTypeStr() {
        int i = this.authType;
        if (i >= 0) {
            String[] strArr = AUTH_TYPES;
            if (i < strArr.length) {
                return strArr[i];
            }
            return null;
        }
        return null;
    }

    public boolean hasLastRoomInfo() {
        LastRoomInfo lastRoomInfo = this.roomInfo;
        if (lastRoomInfo != null && !lastRoomInfo.isEmpty()) {
            return true;
        }
        return false;
    }

    public boolean hasSettingPermission() {
        if (this.playBack == 0 && this.record == 0 && this.broadcastConfig == null) {
            return false;
        }
        return true;
    }

    public boolean hasMiniAppPermission() {
        List<Integer> list = this.stamps;
        if (list != null && list.contains(4)) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PermissionResult{playBack=");
        sb.append(this.playBack);
        sb.append(", record=");
        sb.append(this.record);
        sb.append(", highlight=");
        sb.append(this.highlight);
        sb.append(", broadcastConfig=");
        sb.append(this.broadcastConfig);
        sb.append(", roomInfo=");
        sb.append(this.roomInfo);
        sb.append(", liveCommercial=");
        sb.append(this.liveCommercial);
        sb.append(", commerceReplay=");
        sb.append(this.commerceReplay);
        sb.append(", commerceRequestExplain=");
        sb.append(this.commerceRequestExplain);
        sb.append(", stamps=");
        sb.append(this.stamps);
        sb.append(", groupChat=");
        sb.append(this.groupChat);
        sb.append(", giftSettingSwitch=");
        sb.append(this.giftSettingSwitch);
        sb.append(", authType=");
        sb.append(this.authType);
        sb.append(", announcementInfo=");
        sb.append(this.announcementInfo);
        sb.append(", welfarePermissionInfo=");
        sb.append(this.welfarePermissionInfo);
        sb.append(", canBuyVIP=");
        sb.append(this.canBuyVIP);
        sb.append(", showGroupPurchaseEntry=");
        sb.append(this.showGroupPurchaseEntry);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setGiftSettingSwitch(int i) {
        this.giftSettingSwitch = i;
    }

    public void setHighlight(int i) {
        this.highlight = i;
    }

    public void setPlayBack(int i) {
        this.playBack = i;
    }

    public void setRecord(int i) {
        this.record = i;
    }
}
