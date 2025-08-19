package com.bytedance.android.live.base.model.user;

import X.C1526605rZ;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@ProtoMessage("webcast.data.OpenHostInfo")
/* loaded from: classes49.dex */
public class HostInfo implements IUserIdProvider {

    @SerializedName("avatar_large")
    public ImageModel avatarLarge;

    @SerializedName("avatar_medium")
    public ImageModel avatarMedium;

    @SerializedName("avatar_thumb")
    public ImageModel avatarThumb;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("follow_info")
    public FollowInfo followInfo;

    @SerializedName("gender")
    public int gender;

    @SerializedName("nickname")
    public String nickName;

    @SerializedName("signature")
    public String signature;
    public String userId;

    public ImageModel getAvatarLarge() {
        return this.avatarLarge;
    }

    public ImageModel getAvatarMedium() {
        return this.avatarMedium;
    }

    public ImageModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public Map<String, String> getExtra() {
        return this.extra;
    }

    public FollowInfo getFollowInfo() {
        return this.followInfo;
    }

    public int getGender() {
        return this.gender;
    }

    public String getRealNickName() {
        return this.nickName;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // com.bytedance.android.live.base.model.user.IUserIdProvider
    public String getUserId() {
        return this.userId;
    }

    public boolean isFollowed() {
        FollowInfo followInfo = this.followInfo;
        if (followInfo == null) {
            return false;
        }
        return followInfo.isFollowed();
    }

    public boolean isFollowing() {
        FollowInfo followInfo = this.followInfo;
        if (followInfo == null) {
            return false;
        }
        return followInfo.isFollowing();
    }

    public void setAvatarLarge(ImageModel imageModel) {
        this.avatarLarge = imageModel;
    }

    public void setAvatarMedium(ImageModel imageModel) {
        this.avatarMedium = imageModel;
    }

    public void setAvatarThumb(ImageModel imageModel) {
        this.avatarThumb = imageModel;
    }

    public void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public void setFollowInfo(FollowInfo followInfo) {
        this.followInfo = followInfo;
    }

    public void setGender(int i) {
        this.gender = i;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    public void setSignature(String str) {
        this.signature = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String getNickName(boolean z, IBaseUser iBaseUser) {
        if (z) {
            return this.nickName;
        }
        if (C1526605rZ.LIZ != null && C1526605rZ.LIZ.LIZ()) {
            return C1526605rZ.LIZ.getProtectedName(this.nickName, iBaseUser.getUserId());
        }
        return this.nickName;
    }
}
