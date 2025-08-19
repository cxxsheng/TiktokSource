package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.livesdk.chatroom.interact.model.GuestBattleConfigContent;
import com.bytedance.android.livesdk.chatroom.interact.model.IGuestBattleConfigContent;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.linkmic_profit.UpdateGuestBattleSettingsResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class GuestBattleUpdateSettingResponse extends FlexModelBase<IGuestBattleUpdateSettingResponse> implements IGuestBattleUpdateSettingResponse {

    @SerializedName("config_content")
    public GuestBattleConfigContent configContent;

    @SerializedName("guest_battle_info")
    public GuestBattleInfo guestBattleInfo;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleUpdateSettingResponse
    public IGuestBattleConfigContent getConfigContent() {
        return this.configContent;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleUpdateSettingResponse
    public IGuestBattleInfo getGuestBattleInfo() {
        return this.guestBattleInfo;
    }

    public GuestBattleUpdateSettingResponse() {
        super(IGuestBattleUpdateSettingResponse.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuestBattleUpdateSettingResponse{configContent=");
        sb.append(this.configContent);
        sb.append(", guestBattleInfo=");
        sb.append(this.guestBattleInfo);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
