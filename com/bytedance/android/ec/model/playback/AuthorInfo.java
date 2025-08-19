package com.bytedance.android.ec.model.playback;

import com.bytedance.android.ec.model.video.UrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class AuthorInfo implements Serializable {

    @SerializedName("author_avatar")
    public final UrlModel authorAvatar;

    @SerializedName("author_id")
    public final String authorId;

    @SerializedName("follow_status")
    public final int followStatus;

    @SerializedName("author_nickname")
    public final String nickname;

    @SerializedName("sec_uid")
    public final String secUid;

    public final UrlModel getAuthorAvatar() {
        return this.authorAvatar;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final int getFollowStatus() {
        return this.followStatus;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getSecUid() {
        return this.secUid;
    }
}
