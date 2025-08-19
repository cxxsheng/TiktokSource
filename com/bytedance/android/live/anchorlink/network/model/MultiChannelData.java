package com.bytedance.android.live.anchorlink.network.model;

import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelDataBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.linkmic.GetCrossRoomRTCInfoResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class MultiChannelData extends FlexModelBase<IMultiChannelDataBridge> implements IMultiChannelDataBridge {

    @SerializedName("multi_channel_info")
    public MultiChannelInfo multiChannel;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiChannelDataBridge
    public IMultiChannelInfoBridge getMultiChannel() {
        return this.multiChannel;
    }

    public MultiChannelData() {
        super(IMultiChannelDataBridge.class);
    }
}
