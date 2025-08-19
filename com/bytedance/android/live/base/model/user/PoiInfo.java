package com.bytedance.android.live.base.model.user;

import X.C070Y;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.User.PoiInfo")
/* loaded from: classes51.dex */
public class PoiInfo implements C070Y {

    @SerializedName("follower_count_permission")
    public long followerCountPermission;

    @SerializedName("poi_id")
    public long poiId;

    @SerializedName("poi_id_str")
    public String poiIdStr;

    @SerializedName("poi_name")
    public String poiName;

    @SerializedName("is_poi_enabled")
    public boolean poiPermission;

    @SerializedName("white_user_permission")
    public long whiteUserPermission;

    public long getFollowerCountPermission() {
        return this.followerCountPermission;
    }

    public long getPoiId() {
        return this.poiId;
    }

    @Override // X.C070Y
    public String getPoiIdStr() {
        return this.poiIdStr;
    }

    @Override // X.C070Y
    public String getPoiName() {
        return this.poiName;
    }

    public long getWhiteUserPermission() {
        return this.whiteUserPermission;
    }

    public boolean isFollowPermission() {
        if (this.followerCountPermission == 1) {
            return true;
        }
        return false;
    }

    public boolean isPoiPermission() {
        if (!this.poiPermission && this.whiteUserPermission != 1) {
            return false;
        }
        return true;
    }
}
