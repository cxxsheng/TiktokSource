package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.linkmic_audience.LockPositionResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LockPositionData extends FlexModelBase<ILockPositionData> implements ILockPositionData {

    @SerializedName("locked_positions")
    public List<LinkmicPositionItem> lockedPositions;

    @SerializedName("linked_users")
    public List<AnchorLinkUser> mLinkedUsers;

    @Override // com.bytedance.android.livesdk.chatroom.model.ILockPositionData
    public List<AnchorLinkUser> getLinkedUsers() {
        return this.mLinkedUsers;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILockPositionData
    public List<LinkmicPositionItem> getLockedPositions() {
        return this.lockedPositions;
    }

    public LockPositionData() {
        super(ILockPositionData.class);
    }
}
