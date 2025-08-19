package com.bytedance.android.livelite.pb;

import X.C264060AGj;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.HostInfo;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes49.dex */
public class User {

    @SerializedName("adversary_authorization_info")
    public int adversaryAuthorizationInfo;

    @SerializedName("adversary_user_status")
    public int adversaryUserStatus;

    @SerializedName("authorization_info")
    public int authorizationInfo;

    @SerializedName("avatar_large")
    public ImageModel avatarLarge;

    @SerializedName("avatar_medium")
    public ImageModel avatarMedium;

    @SerializedName("avatar_thumb")
    public ImageModel avatarThumb;

    @SerializedName("badge_image_list")
    public List<ImageModel> badgeImageList;

    @SerializedName("badge_image_list_v2")
    public List<ImageModel> badgeImageListV2;

    @SerializedName("city")
    public String city;

    @SerializedName("with_commerce_permission")
    public boolean enableShowCommerceSale;

    @SerializedName("gender")
    public int gender;
    public boolean hideHostInfoForProfile;

    @SerializedName("host_info")
    public HostInfo hostInfo;

    @SerializedName("user_open_id")
    public String id;

    @SerializedName("is_anonymous")
    public boolean isAnonymous;

    @SerializedName("media_badge_image_list")
    public List<ImageModel> mediaBadgeImageList;

    @SerializedName("nickname")
    public String nickName;

    @SerializedName("own_room")
    public C264060AGj ownRoom;

    @SerializedName("secret")
    public int secret;
    public boolean shouldUseRealName;

    @SerializedName("signature")
    public String signature;

    @SerializedName("user_union_id")
    public String unionId;

    private ImageModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public HostInfo getHostInfo() {
        return this.hostInfo;
    }

    public String getRealNickName() {
        return this.nickName;
    }

    public String getNickName() {
        if (this.shouldUseRealName) {
            return this.nickName;
        }
        return this.nickName;
    }

    public long getLiveRoomId() {
        List<Long> list;
        C264060AGj c264060AGj = this.ownRoom;
        if (c264060AGj == null || (list = c264060AGj.LIZ) == null || list.size() == 0) {
            return 0L;
        }
        return c264060AGj.LIZ.get(0).longValue();
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        String str = this.nickName;
        int iHashCode8 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = ((iHashCode * 31) + this.gender) * 31;
        String str2 = this.signature;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.id;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str4 = this.city;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        ImageModel imageModel = this.avatarThumb;
        if (imageModel != null) {
            iHashCode5 = imageModel.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i5 = (i4 + iHashCode5) * 31;
        ImageModel imageModel2 = this.avatarMedium;
        if (imageModel2 != null) {
            iHashCode6 = imageModel2.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i6 = (i5 + iHashCode6) * 31;
        ImageModel imageModel3 = this.avatarLarge;
        if (imageModel3 != null) {
            iHashCode7 = imageModel3.hashCode();
        } else {
            iHashCode7 = 0;
        }
        int i7 = (((((i6 + iHashCode7) * 31) + (this.enableShowCommerceSale ? 1 : 0)) * 31) + this.secret) * 31;
        List<ImageModel> list = this.badgeImageList;
        if (list != null) {
            iHashCode8 = list.hashCode();
        }
        return i7 + iHashCode8;
    }

    public ImageModel getAvatarThumbByRoomAuth(RoomAuthStatus roomAuthStatus) {
        if (!this.hideHostInfoForProfile && getHostInfo() != null && roomAuthStatus != null && roomAuthStatus.useHostInfo == 1) {
            return getHostInfo().getAvatarThumb();
        }
        return getAvatarThumb();
    }

    public String getRealNickNameByRoomAuth(RoomAuthStatus roomAuthStatus) {
        if (!this.hideHostInfoForProfile && getHostInfo() != null && roomAuthStatus != null && roomAuthStatus.useHostInfo == 1) {
            return getHostInfo().getRealNickName();
        }
        return getRealNickName();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        User user = (User) obj;
        if (this.gender != user.gender || this.id != user.id || getLiveRoomId() != user.getLiveRoomId() || this.enableShowCommerceSale != user.enableShowCommerceSale) {
            return false;
        }
        String str = this.nickName;
        if (str != null) {
            if (!str.equals(user.nickName)) {
                return false;
            }
        } else if (user.nickName != null) {
            return false;
        }
        String str2 = this.signature;
        if (str2 != null) {
            if (!str2.equals(user.signature)) {
                return false;
            }
        } else if (user.signature != null) {
            return false;
        }
        String str3 = this.city;
        if (str3 != null) {
            if (!str3.equals(user.city)) {
                return false;
            }
        } else if (user.city != null) {
            return false;
        }
        ImageModel imageModel = this.avatarThumb;
        if (imageModel != null) {
            if (!imageModel.equals(user.avatarThumb)) {
                return false;
            }
        } else if (user.avatarThumb != null) {
            return false;
        }
        ImageModel imageModel2 = this.avatarMedium;
        if (imageModel2 != null) {
            if (!imageModel2.equals(user.avatarMedium)) {
                return false;
            }
        } else if (user.avatarMedium != null) {
            return false;
        }
        ImageModel imageModel3 = this.avatarLarge;
        if (imageModel3 != null) {
            if (!imageModel3.equals(user.avatarLarge)) {
                return false;
            }
        } else if (user.avatarLarge != null) {
            return false;
        }
        if (this.secret != user.secret) {
            return false;
        }
        List<ImageModel> list = this.badgeImageList;
        List<ImageModel> list2 = user.badgeImageList;
        if (list != null) {
            if (!list.equals(list2)) {
                return false;
            }
        } else if (list2 != null) {
            return false;
        }
        return true;
    }
}
