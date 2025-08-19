package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.linkmic.JoinChannelResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class AnchorJoinChannelResult extends FlexModelBase<IAnchorJoinChannelResultBridge> implements IAnchorJoinChannelResultBridge {

    @SerializedName("layout_info")
    public IAnchorLayoutInfoBridge mAnchorLayOutInfo;

    @SerializedName("anchor_ui_layout")
    public long mMultiDefaultAnchorLayout;

    @SerializedName("rtc_live_core_data")
    public MultiAnchorLinkmicRtcLiveCoreData mRtcLiveCoreData;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge
    public int getMultiDefaultAnchorLayout() {
        return (int) this.mMultiDefaultAnchorLayout;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge
    public IAnchorLayoutInfoBridge getAnchorLayOutInfo() {
        return this.mAnchorLayOutInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge
    public MultiAnchorLinkmicRtcLiveCoreData getRtcLiveCoreData() {
        return this.mRtcLiveCoreData;
    }

    public AnchorJoinChannelResult() {
        super(IAnchorJoinChannelResultBridge.class);
    }
}
