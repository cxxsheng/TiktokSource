package com.bytedance.android.live.core.feature;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes13.dex */
public final class FeatureRequestBody {

    @SerializedName("user_infos")
    public List<RoomInfoItem> userInfos;

    public final List<RoomInfoItem> getUserInfos() {
        return this.userInfos;
    }

    public FeatureRequestBody() {
        this(null);
    }

    public final void setUserInfos(List<RoomInfoItem> list) {
        this.userInfos = list;
    }

    public FeatureRequestBody(List<RoomInfoItem> list) {
        this.userInfos = list;
    }
}
