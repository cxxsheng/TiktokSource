package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.data.AdventureUserInfo")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class AdventureUserInfo extends FlexModelBase<IAdventureUserInfo> implements IAdventureUserInfo {

    @SerializedName("avatar_thumb")
    public ImageModel avatarThumb;

    @SerializedName("call_status")
    public int callStatus;

    @SerializedName("invite_users")
    public List<Long> inviteUsers;

    @SerializedName("invited_count")
    public long invitedCount;

    @SerializedName("is_mvp")
    public boolean isMvp;

    @SerializedName("new_im_icon_with_level")
    public ImageModel newImIconWithLevel;

    @SerializedName("nick_name")
    public String nick_name;

    @SerializedName("open_id")
    public String openId;

    @SerializedName("rank")
    public long rank;

    @SerializedName("score")
    public long score;

    @SerializedName("user_status")
    public int userStatus;

    @SerializedName("user_id")
    public long user_id;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureUserInfo
    public IImageModel getAvatarThumb() {
        return this.avatarThumb;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureUserInfo
    public long getAwemeUserId() {
        return this.user_id;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureUserInfo
    public int getCallStatus() {
        return this.callStatus;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureUserInfo
    public long getInvitedCount() {
        return this.invitedCount;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureUserInfo
    public IImageModel getNewImIconWithLevel() {
        return this.newImIconWithLevel;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureUserInfo
    public String getNick_name() {
        return this.nick_name;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureUserInfo
    public String getOpenUserId() {
        return this.openId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureUserInfo
    public long getRank() {
        return this.rank;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureUserInfo
    public long getScore() {
        return this.score;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureUserInfo
    public int getUserStatus() {
        return this.userStatus;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureUserInfo
    public boolean isIsMvp() {
        return this.isMvp;
    }

    public AdventureUserInfo() {
        super(IAdventureUserInfo.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureUserInfo
    public List<String> getInviteUsersString() {
        return KtExtFunsKt.transformToString(this.inviteUsers);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureUserInfo
    public String getUserIdString() {
        return UserIdCompat.CC.userId(Long.valueOf(this.user_id), this.openId);
    }
}
