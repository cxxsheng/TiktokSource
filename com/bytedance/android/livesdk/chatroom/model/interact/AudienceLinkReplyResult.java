package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.live.liveinteract.plantform.model.MCUContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.linkmic_audience.ReplyResponse.Data")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class AudienceLinkReplyResult extends FlexModelBase<IAudienceLinkReplyResult> implements IAudienceLinkReplyResult {

    @SerializedName("access_key")
    public String accessKey;

    @SerializedName("anchor_linkmic_id_str")
    public String anchorLinkMicIdStr;

    @IgnoreProtoFieldCheck
    @SerializedName("joinable")
    public boolean canJoinChannelDirectly;

    @IgnoreProtoFieldCheck
    @SerializedName("confluence_type")
    public int confluenceType;

    @SerializedName("join_channel_response")
    public EarlyJoinChannelData earlyJoinChannelData;

    @SerializedName("linkmic_id")
    public int linkMicId;

    @SerializedName("linkmic_id_str")
    public String linkMicIdStr;

    @SerializedName("mcu_content")
    public MCUContent mcuContent;

    @SerializedName("multi_channel_info")
    public MultiChannelInfo multiChannelInfo;

    @SerializedName("multi_live_core_info")
    public MultiLiveCoreInfo multiLiveCoreInfo;

    @SerializedName("multi_rtc_info")
    public MultiRtcInfo multiRtcInfo;

    @IgnoreProtoFieldCheck
    @SerializedName("rival_linkmic_id")
    public long rivalLinkmicId;

    @IgnoreProtoFieldCheck
    @SerializedName("rival_linkmic_id_str")
    public String rivalLinkmicIdStr;

    @SerializedName("rtc_app_id")
    public String rtcAppId;

    @SerializedName("rtc_app_sign")
    public String rtcAppSign;

    @SerializedName("rtc_ext_info")
    public String rtcExtInfo;

    @SerializedName("vendor")
    public int vendor;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult
    public String getAccessKey() {
        return this.accessKey;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult
    public String getAnchorLinkMicIdStr() {
        return this.anchorLinkMicIdStr;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult
    public int getConfluenceType() {
        return this.confluenceType;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult
    public EarlyJoinChannelData getEarlyJoinChannelData() {
        return this.earlyJoinChannelData;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult
    public int getLinkMicId() {
        return this.linkMicId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult
    public String getLinkMicIdStr() {
        return this.linkMicIdStr;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult
    public MCUContent getMcuContent() {
        return this.mcuContent;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult
    public MultiChannelInfo getMultiChannelInfo() {
        return this.multiChannelInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult
    public MultiLiveCoreInfo getMultiLiveCoreInfo() {
        return this.multiLiveCoreInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult
    public MultiRtcInfo getMultiRtcInfo() {
        return this.multiRtcInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult
    public long getRivalLinkmicId() {
        return this.rivalLinkmicId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult
    public String getRivalLinkmicIdStr() {
        return this.rivalLinkmicIdStr;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult
    public String getRtcAppId() {
        return this.rtcAppId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult
    public String getRtcAppSign() {
        return this.rtcAppSign;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult
    public String getRtcExtInfo() {
        return this.rtcExtInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult
    public int getVendor() {
        return this.vendor;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult
    public boolean isCanJoinChannelDirectly() {
        return this.canJoinChannelDirectly;
    }

    public AudienceLinkReplyResult() {
        super(IAudienceLinkReplyResult.class);
    }
}
