package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.linkmic_audience.LeaveResponse.UserInfoDuringLinkmic")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class UserInfoDuringLinkmic extends FlexModelBase<IUserInfoDuringLinkmic> implements IUserInfoDuringLinkmic {

    @SerializedName("add_followers_count")
    public long addFollowerCount;

    @SerializedName("add_fan_ticket_str")
    public String fanTicket;

    @SerializedName("score_more_than")
    public long scoreBeyond;

    @Override // com.bytedance.android.livesdk.chatroom.model.IUserInfoDuringLinkmic
    public long getAddFollowerCount() {
        return this.addFollowerCount;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUserInfoDuringLinkmic
    public String getFanTicket() {
        return this.fanTicket;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUserInfoDuringLinkmic
    public long getScoreBeyond() {
        return this.scoreBeyond;
    }

    public UserInfoDuringLinkmic() {
        super(IUserInfoDuringLinkmic.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserInfoDuringLinkmic{addFollowerCount=");
        sb.append(this.addFollowerCount);
        sb.append(", fanTicket='");
        sb.append(this.fanTicket);
        sb.append('\'');
        sb.append(", scoreBeyond=");
        sb.append(this.scoreBeyond);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUserInfoDuringLinkmic
    public void setAddFollowerCount(long j) {
        this.addFollowerCount = j;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUserInfoDuringLinkmic
    public void setFanTicket(String str) {
        this.fanTicket = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUserInfoDuringLinkmic
    public void setScoreBeyond(long j) {
        this.scoreBeyond = j;
    }
}
