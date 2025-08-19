package com.bytedance.android.live.base.model.user;

import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;

/* loaded from: classes16.dex */
public class ProfileFansClubData {

    @SerializedName("anchor_id")
    public long anchorId;

    @SerializedName("available_gift_ids")
    public List<Long> availableGiftIds;

    @SerializedName("badge")
    public ProfileUserBadge badge;

    @SerializedName("club_name")
    public String clubName;

    @SerializedName("level")
    public int level;

    @SerializedName("user_fans_club_status")
    public int userFansClubStatus;

    public static class ProfileUserBadge {

        @SerializedName("icons")
        public Map<Integer, IImageModel> icons;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public String title;

        public IImageModel getToShowShopFansClubIcon() {
            Map<Integer, IImageModel> map = this.icons;
            IImageModel iImageModel = null;
            if (map == null) {
                return null;
            }
            if (map.get(2) != null) {
                iImageModel = this.icons.get(2);
                if (iImageModel != null) {
                    iImageModel.setImageType(57);
                }
            } else if (this.icons.get(1) != null) {
                return this.icons.get(1);
            }
            return iImageModel;
        }

        public IImageModel getToShowIcon() {
            Map<Integer, IImageModel> map = this.icons;
            if (map == null) {
                return null;
            }
            if (map.get(6) != null) {
                return this.icons.get(6);
            }
            if (this.icons.get(5) != null) {
                return this.icons.get(5);
            }
            if (this.icons.get(4) == null) {
                return null;
            }
            return this.icons.get(4);
        }
    }

    public static boolean isValid(ProfileFansClubData profileFansClubData) {
        if (profileFansClubData != null && !TextUtils.isEmpty(profileFansClubData.clubName)) {
            return true;
        }
        return false;
    }
}
