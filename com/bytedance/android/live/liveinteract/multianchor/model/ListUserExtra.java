package com.bytedance.android.live.liveinteract.multianchor.model;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ListUserExtra extends FlexModelBase<IListUserExtraBridge> implements IListUserExtraBridge {

    @SerializedName(Constants.APP_ID)
    public long appId;

    @SerializedName("client_version")
    public long clientVersion;

    @SerializedName("current_time")
    public long currentTime;

    @SerializedName("device_platform")
    public String devicePlatform;

    @SerializedName("expected_leave_time")
    public long expectLeaveTime;

    @SerializedName("fan_ticket")
    public long fanTicket;

    @SerializedName("fan_ticket_fuzzy_str")
    public String fanTicketFuzzyStr;

    @SerializedName("fan_ticket_real_str")
    public String fanTicketRealStr;

    @SerializedName("host_permission")
    public boolean isHost;

    @SerializedName("join_channel_time")
    public long joinChannelTime;

    @SerializedName("list_user_role")
    public int listUserRole;

    @SerializedName("rank_contributor_open_ids")
    public List<String> rankContributorOpenIds;

    @SerializedName("rank_contributor_ids")
    public List<Long> rankUserIds;

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge
    public long getAppId() {
        return this.appId;
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge
    public long getClientVersion() {
        return this.clientVersion;
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge
    public long getCurrentTime() {
        return this.currentTime;
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge
    public String getDevicePlatform() {
        return this.devicePlatform;
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge
    public long getExpectLeaveTime() {
        return this.expectLeaveTime;
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge
    public long getFanTicket() {
        return this.fanTicket;
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge
    public String getFanTicketFuzzyStr() {
        return this.fanTicketFuzzyStr;
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge
    public String getFanTicketRealStr() {
        return this.fanTicketRealStr;
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge
    public long getJoinChannelTime() {
        return this.joinChannelTime;
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge
    public int getListUserRole() {
        return this.listUserRole;
    }

    public List<Long> getRankUserIds() {
        return this.rankUserIds;
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge
    public boolean isHost() {
        return this.isHost;
    }

    public ListUserExtra() {
        super(IListUserExtraBridge.class);
    }

    public List<String> getRankUserIdStrList() {
        return UserIdCompat.CC.userIds(this.rankUserIds, this.rankContributorOpenIds);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ListUserExtra{fanTicket=");
        sb.append(this.fanTicket);
        sb.append(", isHost=");
        sb.append(this.isHost);
        sb.append(", joinChannelTime=");
        sb.append(this.joinChannelTime);
        sb.append(", expectLeaveTime=");
        sb.append(this.expectLeaveTime);
        sb.append(", currentTime=");
        sb.append(this.currentTime);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
