package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.livesdk.link.model.bridge.ILinkLeaveResultBridge;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.linkmic.LeaveResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkLeaveResult extends FlexModelBase<ILinkLeaveResultBridge> implements ILinkLeaveResultBridge {

    @SerializedName("diamond_count")
    public long mDiamondCount;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkLeaveResultBridge
    public long getDiamondCount() {
        return this.mDiamondCount;
    }

    public LinkLeaveResult() {
        super(ILinkLeaveResultBridge.class);
    }
}
