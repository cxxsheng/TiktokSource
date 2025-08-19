package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdk.chatroom.model.interact.MultiLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicRtcLiveCoreDataBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.linkmic.JoinChannelResponse.MultiAnchorLinkmicRtcLiveCoreData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class MultiAnchorLinkmicRtcLiveCoreData extends FlexModelBase<IMultiAnchorLinkmicRtcLiveCoreDataBridge> implements IMultiAnchorLinkmicRtcLiveCoreDataBridge {

    @SerializedName("multi_live_core_info")
    public MultiLiveCoreInfo mLiveCoreInfo;

    @SerializedName("multi_rtc_info")
    public MultiRtcInfo mRtcInfo;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicRtcLiveCoreDataBridge
    public IMultiLiveCoreInfoBridge getLiveCoreInfo() {
        return this.mLiveCoreInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicRtcLiveCoreDataBridge
    public IMultiRtcInfoBridge getRtcInfo() {
        return this.mRtcInfo;
    }

    public MultiAnchorLinkmicRtcLiveCoreData() {
        super(IMultiAnchorLinkmicRtcLiveCoreDataBridge.class);
    }
}
