package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.linkmic_audience.LeaveResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LeaveChannelResponse extends FlexModelBase<ILeaveChannelResponse> implements ILeaveChannelResponse {

    @SerializedName("control_type")
    public int controlType;

    @SerializedName("link_duration")
    public long link_duration;

    @SerializedName("paid_count")
    public long paid_count;

    @SerializedName("total_apply")
    public long totalApplyNum;

    @SerializedName("total_linked")
    public long totalLinkedNum;

    @SerializedName("userinfo_during_linkmic")
    public UserInfoDuringLinkmic userInfoDuringLinkmic;

    @Override // com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse
    public int getControlType() {
        return this.controlType;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse
    public long getLink_duration() {
        return this.link_duration;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse
    public long getPaid_count() {
        return this.paid_count;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse
    public long getTotalApplyNum() {
        return this.totalApplyNum;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse
    public long getTotalLinkedNum() {
        return this.totalLinkedNum;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse
    public UserInfoDuringLinkmic getUserInfoDuringLinkmic() {
        return this.userInfoDuringLinkmic;
    }

    public LeaveChannelResponse() {
        super(ILeaveChannelResponse.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LeaveChannelResponse{controlType=");
        sb.append(this.controlType);
        sb.append(", totalApplyNum=");
        sb.append(this.totalApplyNum);
        sb.append(", totalLinkedNum=");
        sb.append(this.totalLinkedNum);
        sb.append(", paid_count=");
        sb.append(this.paid_count);
        sb.append(", link_duration=");
        sb.append(this.link_duration);
        sb.append(", userInfoDuringLinkmic=");
        sb.append(this.userInfoDuringLinkmic);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse
    public void setControlType(int i) {
        this.controlType = i;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse
    public void setLink_duration(long j) {
        this.link_duration = j;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse
    public void setPaid_count(long j) {
        this.paid_count = j;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse
    public void setTotalApplyNum(long j) {
        this.totalApplyNum = j;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse
    public void setTotalLinkedNum(long j) {
        this.totalLinkedNum = j;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse
    public void setUserInfoDuringLinkmic(IUserInfoDuringLinkmic iUserInfoDuringLinkmic) {
        this.userInfoDuringLinkmic = (UserInfoDuringLinkmic) iUserInfoDuringLinkmic;
    }
}
