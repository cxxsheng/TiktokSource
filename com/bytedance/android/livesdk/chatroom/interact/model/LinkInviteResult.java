package com.bytedance.android.livesdk.chatroom.interact.model;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.linkmic.InviteResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkInviteResult extends FlexModelBase<ILinkInviteResultBridge> implements ILinkInviteResultBridge {

    @SerializedName("can_not_pass_anchor_ids")
    public List<Long> cannotPkAnchorIds;

    @SerializedName("can_not_pass_anchor_open_ids")
    public List<String> cannotPkAnchorOpenIds;

    @SerializedName("channel_id")
    public long mChannelId;

    @SerializedName("invitee_with_audience")
    public boolean mInviteeWithAudience;

    @SerializedName(Scene.SCENE_SERVICE)
    public int mScene;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge
    public long getScene() {
        return this.mScene;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge
    public long getChannelId() {
        return this.mChannelId;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge
    public boolean getInviteeWithAudience() {
        return this.mInviteeWithAudience;
    }

    public LinkInviteResult() {
        super(ILinkInviteResultBridge.class);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge
    public List<String> get_cannotPkAnchorIds() {
        return UserIdCompat.CC.userIds(this.cannotPkAnchorIds, this.cannotPkAnchorOpenIds);
    }
}
