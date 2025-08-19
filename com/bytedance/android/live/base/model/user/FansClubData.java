package com.bytedance.android.live.base.model.user;

import android.text.TextUtils;
import com.bytedance.android.live.api.IFansClubData;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IUserBadge;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;

@ProtoMessage("webcast.data.User.FansClub.FansClubData")
/* loaded from: classes51.dex */
public class FansClubData implements IFansClubData {
    public static final int BADGE_ICON_NORMAL = 1;
    public static final int BADGE_ICON_SMALL = 2;
    public static final int BADGE_SUBSCRIBE_ICON = 3;

    @SerializedName("anchor_id")
    public long anchorId;

    @IgnoreProtoFieldCheck
    @SerializedName("anchor_open_id")
    public String anchorOpenId;

    @SerializedName("available_gift_ids")
    public List<Long> availableGiftIds;

    @SerializedName("badge")
    public UserBadge badge;

    @SerializedName("club_name")
    public String clubName;

    @SerializedName("guard_expired_time")
    public long guardExpiredTime;

    @SerializedName("level")
    public int level;

    @SerializedName("user_fans_club_status")
    public int userFansClubStatus;

    @SerializedName("user_guard_status")
    public int userGuardStatus;

    @ProtoMessage("webcast.data.User.FansClub.FansClubData.UserBadge")
    public static class UserBadge implements IUserBadge {

        @SerializedName("icons")
        public Map<Integer, ImageModel> icons;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public String title;

        @Override // com.bytedance.android.live.api.IUserBadge
        public Map<Integer, ImageModel> getIcons() {
            return this.icons;
        }

        @Override // com.bytedance.android.live.api.IUserBadge
        public String getTitle() {
            return this.title;
        }

        @Override // com.bytedance.android.live.api.IUserBadge
        public IImageModel getToShowIcon() {
            int i;
            Map<Integer, ImageModel> map = this.icons;
            ImageModel imageModel = null;
            if (map == null) {
                return null;
            }
            if (map.get(6) != null) {
                imageModel = this.icons.get(6);
                i = 53;
            } else if (this.icons.get(5) != null) {
                imageModel = this.icons.get(5);
                i = 52;
            } else {
                if (this.icons.get(4) != null) {
                    imageModel = this.icons.get(4);
                    i = 51;
                }
                return imageModel;
            }
            if (imageModel != null) {
                imageModel.setImageType(i);
            }
            return imageModel;
        }

        public void setIcons(Map<Integer, ImageModel> map) {
            this.icons = map;
        }

        public void setTitle(String str) {
            this.title = str;
        }
    }

    public List<Long> getAvailableGiftIds() {
        return this.availableGiftIds;
    }

    @Override // com.bytedance.android.live.api.IFansClubData
    public IUserBadge getBadge() {
        return this.badge;
    }

    @Override // com.bytedance.android.live.api.IFansClubData
    public String getClubName() {
        return this.clubName;
    }

    @Override // com.bytedance.android.live.api.IFansClubData
    public long getGuardExpiredTime() {
        return this.guardExpiredTime;
    }

    @Override // com.bytedance.android.live.api.IFansClubData
    public int getLevel() {
        return this.level;
    }

    @Override // com.bytedance.android.live.api.IFansClubData
    public int getUserFansClubStatus() {
        return this.userFansClubStatus;
    }

    @Override // com.bytedance.android.live.api.IFansClubData
    public int getUserGuardStatus() {
        return this.userGuardStatus;
    }

    @Override // com.bytedance.android.live.api.IFansClubData
    public String getAnchorId() {
        return UserIdCompat.CC.userId(Long.valueOf(this.anchorId), this.anchorOpenId);
    }

    public static boolean isValid(FansClubData fansClubData) {
        if (fansClubData != null && !TextUtils.isEmpty(fansClubData.clubName)) {
            return true;
        }
        return false;
    }
}
