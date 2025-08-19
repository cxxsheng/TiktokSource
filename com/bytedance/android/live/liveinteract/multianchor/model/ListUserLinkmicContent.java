package com.bytedance.android.live.liveinteract.multianchor.model;

import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkMicIdInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserLinkmicContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ListUserLinkmicContent extends FlexModelBase<IListUserLinkmicContentBridge> implements IListUserLinkmicContentBridge {

    @SerializedName("anchor_auth_role")
    public int anchorAuthRole;

    @SerializedName("anchor_linkmic_id_info")
    public AnchorLinkMicIdInfo mAnchorLinkMicIdInfo;

    @SerializedName("game_name")
    public String mGameName;

    @SerializedName("resource_id")
    public long resourceId;

    @SerializedName("pk_user_role")
    public int role;

    public enum AnchorAuthRole {
        AnchorAuthRoleGeneral,
        AnchorAuthRoleOrganizer
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkmicContentBridge
    public int getAnchorAuthRole() {
        return this.anchorAuthRole;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkmicContentBridge
    public IAnchorLinkMicIdInfoBridge getAnchorLinkMicIdInfo() {
        return this.mAnchorLinkMicIdInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkmicContentBridge
    public String getGameName() {
        return this.mGameName;
    }

    public ListUserLinkmicContent() {
        super(IListUserLinkmicContentBridge.class);
    }
}
