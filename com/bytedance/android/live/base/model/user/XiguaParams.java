package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.User.XiguaParams")
/* loaded from: classes49.dex */
public class XiguaParams {

    @SerializedName("avatar_large")
    public ImageModel avatarLarge;

    @SerializedName("avatar_medium")
    public ImageModel avatarMedium;

    @SerializedName("avatar_thumb")
    public ImageModel avatarThumb;

    @SerializedName("nick_name")
    public String nickName;

    @SerializedName("user_auth_info")
    public String userAuthInfo;

    @SerializedName("xigua_uid")
    public long xiguaUid;

    public ImageModel getAvatarLarge() {
        return this.avatarLarge;
    }

    public ImageModel getAvatarMedium() {
        return this.avatarMedium;
    }

    public ImageModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public String getNickName() {
        return this.nickName;
    }

    public String getUserAuthInfo() {
        return this.userAuthInfo;
    }

    public long getXiguaUid() {
        return this.xiguaUid;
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

    public void setNickName(String str) {
        this.nickName = str;
    }

    public void setUserAuthInfo(String str) {
        this.userAuthInfo = str;
    }

    public void setXiguaUid(long j) {
        this.xiguaUid = j;
    }
}
