package com.bytedance.android.live.base.model.user;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes16.dex */
public class ProfileFansClub {

    @SerializedName("data")
    public ProfileFansClubData data;

    @SerializedName("total_fans_count_str")
    public String fansCountStr;

    @SerializedName("total_fans_count_substr")
    public String fansCountSubStr;

    @SerializedName("prefer_data")
    public Map<Integer, ProfileFansClubData> preferData;

    @SerializedName("total_fans_count")
    public long totalFansCount;

    public ProfileFansClubData getData() {
        return this.data;
    }

    public Map<Integer, ProfileFansClubData> getPreferData() {
        return this.preferData;
    }

    public void setData(ProfileFansClubData profileFansClubData) {
        this.data = profileFansClubData;
    }

    public void setPreferData(Map<Integer, ProfileFansClubData> map) {
        this.preferData = map;
    }
}
