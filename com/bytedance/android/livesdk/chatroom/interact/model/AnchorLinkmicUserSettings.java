package com.bytedance.android.livesdk.chatroom.interact.model;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.AnchorLinkmicUserSettings")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class AnchorLinkmicUserSettings extends FlexModelBase<IAnchorLinkmicUserSettings> implements IAnchorLinkmicUserSettings {

    @SerializedName("accept_multi_linkmic")
    public boolean acceptMultiAnchorLink;

    @SerializedName("accept_not_follower_invite")
    public boolean acceptNotFollowerInvite;

    @SerializedName("allow_gift_to_other_anchors")
    public boolean allowGiftToOtherAnchors;

    @SerializedName("is_turn_on")
    public boolean isTurnOn;

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IAnchorLinkmicUserSettings
    public boolean isAcceptMultiAnchorLink() {
        return this.acceptMultiAnchorLink;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IAnchorLinkmicUserSettings
    public boolean isAcceptNotFollowerInvite() {
        return this.acceptNotFollowerInvite;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IAnchorLinkmicUserSettings
    public boolean isAllowGiftToOtherAnchors() {
        return this.allowGiftToOtherAnchors;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IAnchorLinkmicUserSettings
    public boolean isIsTurnOn() {
        return this.isTurnOn;
    }

    public AnchorLinkmicUserSettings() {
        super(IAnchorLinkmicUserSettings.class);
    }
}
