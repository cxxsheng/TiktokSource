package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.liveinteract.plantform.model.IEarlyInitRtcInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo;
import com.bytedance.android.live.liveinteract.plantform.model.MicPosTagInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.linkmic_audience.ApplyResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ApplyResult extends FlexModelBase<IApplyResult> implements IApplyResult {

    @SerializedName("auto_join")
    public boolean autoJoin;

    @SerializedName("auto_join_full")
    public boolean autoJoinFull;

    @SerializedName("fast_match_display_text")
    public IText displayText;

    @SerializedName("early_init_rtc_engine_data")
    public EarlyInitRtcInfo earlyInitRtInfo;

    @SerializedName("linkmic_id")
    public long linkMicId;

    @SerializedName("linkmic_id_str")
    public String linkMicIdStr;

    @SerializedName("link_type")
    public int linkType;

    @SerializedName("linker_session_id")
    public String linkerSessionId;

    @SerializedName("mic_pos_tag_info")
    public MicPosTagInfo micPosTagInfo;

    @SerializedName("prompts")
    public String prompts;

    @SerializedName("silence_status")
    public int silenceStatus;

    @SerializedName("sub_rtc_ext_info")
    public String subRtcToken;

    @SerializedName("vendor")
    public int vendor;

    @SerializedName("waiting_list_offset")
    public long waitingListOffset;

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public boolean getAutoJoin() {
        return this.autoJoin;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public boolean getAutoJoinFull() {
        return this.autoJoinFull;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public IText getDisplayText() {
        return this.displayText;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public EarlyInitRtcInfo getEarlyInitRtInfo() {
        return this.earlyInitRtInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public long getLinkMicId() {
        return this.linkMicId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public String getLinkMicIdStr() {
        return this.linkMicIdStr;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public int getLinkType() {
        return this.linkType;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public String getLinkerSessionId() {
        return this.linkerSessionId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public MicPosTagInfo getMicPosTagInfo() {
        return this.micPosTagInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public String getPrompts() {
        return this.prompts;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public int getSilenceStatus() {
        return this.silenceStatus;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public String getSubRtcToken() {
        return this.subRtcToken;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public int getVendor() {
        return this.vendor;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public long getWaitingListOffset() {
        return this.waitingListOffset;
    }

    public boolean isAutoJoin() {
        return this.autoJoin;
    }

    public boolean isAutoJoinFull() {
        return this.autoJoinFull;
    }

    public ApplyResult() {
        super(IApplyResult.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public void setAutoJoin(boolean z) {
        this.autoJoin = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public void setAutoJoinFull(boolean z) {
        this.autoJoinFull = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public void setDisplayText(IText iText) {
        this.displayText = iText;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public void setLinkMicId(long j) {
        this.linkMicId = j;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public void setLinkMicIdStr(String str) {
        this.linkMicIdStr = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public void setLinkType(int i) {
        this.linkType = i;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public void setLinkerSessionId(String str) {
        this.linkerSessionId = str;
    }

    public void setMicPosTagInfo(MicPosTagInfo micPosTagInfo) {
        this.micPosTagInfo = micPosTagInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public void setPrompts(String str) {
        this.prompts = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public void setSilenceStatus(int i) {
        this.silenceStatus = i;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public void setSubRtcToken(String str) {
        this.subRtcToken = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public void setVendor(int i) {
        this.vendor = i;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public void setWaitingListOffset(long j) {
        this.waitingListOffset = j;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public void setEarlyInitRtInfo(IEarlyInitRtcInfo iEarlyInitRtcInfo) {
        this.earlyInitRtInfo = (EarlyInitRtcInfo) iEarlyInitRtcInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IApplyResult
    public void setMicPosTagInfo(IMicPosTagInfo iMicPosTagInfo) {
        this.micPosTagInfo = (MicPosTagInfo) iMicPosTagInfo;
    }
}
