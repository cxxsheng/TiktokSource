package com.bytedance.android.livesdk.ktvimpl.crossplatform.model;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class OrderSongSeiModel {

    @SerializedName("avatar_thumb")
    public final IImageModel avatarThumb;

    @SerializedName("nickname")
    public final String nickname;

    @SerializedName("song_title")
    public final String songTitle;

    @SerializedName("user_id")
    public Long userId;

    @SerializedName("user_id_str")
    public final String userIdStr;

    public final OrderSongSeiModel copy(Long l, String str, IImageModel iImageModel, String str2, String str3) {
        return new OrderSongSeiModel(l, str, iImageModel, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderSongSeiModel)) {
            return false;
        }
        OrderSongSeiModel orderSongSeiModel = (OrderSongSeiModel) obj;
        return Intrinsics.areEqual(this.userId, orderSongSeiModel.userId) && Intrinsics.areEqual(this.userIdStr, orderSongSeiModel.userIdStr) && Intrinsics.areEqual(this.avatarThumb, orderSongSeiModel.avatarThumb) && Intrinsics.areEqual(this.nickname, orderSongSeiModel.nickname) && Intrinsics.areEqual(this.songTitle, orderSongSeiModel.songTitle);
    }

    public int hashCode() {
        Long l = this.userId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.userIdStr;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        IImageModel iImageModel = this.avatarThumb;
        int iHashCode3 = (iHashCode2 + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31;
        String str2 = this.nickname;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.songTitle;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderSongSeiModel(userId=");
        sb.append(this.userId);
        sb.append(", userIdStr=");
        sb.append(this.userIdStr);
        sb.append(", avatarThumb=");
        sb.append(this.avatarThumb);
        sb.append(", nickname=");
        sb.append(this.nickname);
        sb.append(", songTitle=");
        sb.append(this.songTitle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IImageModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getSongTitle() {
        return this.songTitle;
    }

    public final Long getUserId() {
        return this.userId;
    }

    public final String getUserIdStr() {
        return this.userIdStr;
    }

    public final void setUserId(Long l) {
        this.userId = l;
    }

    public OrderSongSeiModel(Long l, String str, IImageModel iImageModel, String str2, String str3) {
        this.userId = l;
        this.userIdStr = str;
        this.avatarThumb = iImageModel;
        this.nickname = str2;
        this.songTitle = str3;
    }
}
