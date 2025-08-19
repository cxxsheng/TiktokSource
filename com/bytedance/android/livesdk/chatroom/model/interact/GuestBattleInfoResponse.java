package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.linkmic_audience.OpenGuestBattleResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class GuestBattleInfoResponse extends FlexModelBase<IGuestBattleInfoResponse> implements IGuestBattleInfoResponse {

    @SerializedName("guest_battle_info")
    public GuestBattleInfo battleInfo;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfoResponse
    public IGuestBattleInfo getBattleInfo() {
        return this.battleInfo;
    }

    public GuestBattleInfoResponse() {
        super(IGuestBattleInfoResponse.class);
    }
}
