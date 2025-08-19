package com.bytedance.android.livesdk.chatroom.interact.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.RivalExtraInfo.LinkerInfo.UserInfo")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkedUserInfo extends FlexModelBase<ILinkedUserInfo> implements ILinkedUserInfo {

    @SerializedName("avatar_thumb")
    public ImageModel avatarThumb;

    @SerializedName("nick_name")
    public String nickName;

    @SerializedName("open_id")
    public String openUserId;

    @SerializedName("user_id")
    public long userId;

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.ILinkedUserInfo
    public ImageModel getAvatarThumb() {
        return this.avatarThumb;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.ILinkedUserInfo
    public String getNickName() {
        return this.nickName;
    }

    public String getOpenUserId() {
        return this.openUserId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.ILinkedUserInfo
    public long getUserId() {
        return this.userId;
    }

    public LinkedUserInfo() {
        super(ILinkedUserInfo.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.ILinkedUserInfo
    public String getUserIdStr() {
        return UserIdCompat.CC.userId(Long.valueOf(this.userId), this.openUserId);
    }
}
