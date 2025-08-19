package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.chatroom.interact.model.IRivalExtraInfo;
import com.bytedance.android.livesdk.chatroom.interact.model.RivalExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.battle.RivalsSearchResponse.AnchorInfo")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class RivalsSearchAnchorInfo extends FlexModelBase<IRivalsSearchAnchorInfo> implements IRivalsSearchAnchorInfo {

    @SerializedName("avatar_thumb")
    public ImageModel avatarThumb;

    @SerializedName("battle_attached_info")
    public String battleAttachedInfo;

    @SerializedName("custom_verify")
    public String customVerify;

    @SerializedName("display_id")
    public String displayId;

    @SerializedName("fans_num")
    public long fansNum;

    @SerializedName("follow_type")
    public int followType;

    @SerializedName("gender")
    public int gender;

    @SerializedName("link_status")
    public long linkStatus;

    @SerializedName("link_text")
    public String linkText;

    @SerializedName("nick_name")
    public String nickName;

    @SerializedName("extra_info")
    public RivalExtraInfo rivalExtraInfo;

    @SerializedName("room")
    public Room room;

    @SerializedName("room_id")
    public long roomId;

    @SerializedName("sec_user_id")
    public String secUserId;

    @SerializedName("short_id")
    public long shortId;

    @SerializedName("sign_extra")
    public String signExtra;

    @SerializedName("status_reason")
    public String statusReason;

    @SerializedName("tags")
    public List<BattleRivalTag> tags;

    @SerializedName("user_id")
    public long userId;

    @SerializedName("open_id")
    public String userOpenId;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRivalsSearchAnchorInfo
    public IImageModel getAvatarThumb() {
        return this.avatarThumb;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRivalsSearchAnchorInfo
    public String getBattleAttachedInfo() {
        return this.battleAttachedInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRivalsSearchAnchorInfo
    public String getCustomVerify() {
        return this.customVerify;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRivalsSearchAnchorInfo
    public String getDisplayId() {
        return this.displayId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRivalsSearchAnchorInfo
    public long getFansNum() {
        return this.fansNum;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRivalsSearchAnchorInfo
    public int getFollowType() {
        return this.followType;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRivalsSearchAnchorInfo
    public int getGender() {
        return this.gender;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRivalsSearchAnchorInfo
    public long getLinkStatus() {
        return this.linkStatus;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRivalsSearchAnchorInfo
    public String getLinkText() {
        return this.linkText;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRivalsSearchAnchorInfo
    public String getNickName() {
        return this.nickName;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRivalsSearchAnchorInfo
    public IRivalExtraInfo getRivalExtraInfo() {
        return this.rivalExtraInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRivalsSearchAnchorInfo
    public IRoom getRoom() {
        return this.room;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRivalsSearchAnchorInfo
    public long getRoomId() {
        return this.roomId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRivalsSearchAnchorInfo
    public String getSecUserId() {
        return this.secUserId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRivalsSearchAnchorInfo
    public long getShortId() {
        return this.shortId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRivalsSearchAnchorInfo
    public String getSignExtra() {
        return this.signExtra;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRivalsSearchAnchorInfo
    public String getStatusReason() {
        return this.statusReason;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRivalsSearchAnchorInfo
    public List<IBattleRivalTag> getTags() {
        return this.tags;
    }

    public String getUserOpenId() {
        return this.userOpenId;
    }

    public RivalsSearchAnchorInfo() {
        super(IRivalsSearchAnchorInfo.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRivalsSearchAnchorInfo
    public String getUserId() {
        return UserIdCompat.CC.userId(Long.valueOf(this.userId), this.userOpenId);
    }

    public void setAvatarThumb(ImageModel imageModel) {
        this.avatarThumb = imageModel;
    }

    public void setCustomVerify(String str) {
        this.customVerify = str;
    }

    public void setDisplayId(String str) {
        this.displayId = str;
    }

    public void setFansNum(int i) {
        this.fansNum = i;
    }

    public void setLinkStatus(int i) {
        this.linkStatus = i;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public void setRoomId(int i) {
        this.roomId = i;
    }

    public void setShortId(int i) {
        this.shortId = i;
    }

    public void setUserId(String str) {
        this.userOpenId = str;
    }

    public void setUserOpenId(String str) {
        this.userOpenId = str;
    }
}
