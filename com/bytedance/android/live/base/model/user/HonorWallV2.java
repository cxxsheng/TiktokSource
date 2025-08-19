package com.bytedance.android.live.base.model.user;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes16.dex */
public class HonorWallV2 {

    @SerializedName("honor_wall_element")
    public List<HonorWallElement> honorWallElement;

    @SerializedName("honor_wall_switch")
    public boolean honorWallSwitch;

    public List<HonorWallElement> getHonorWallElement() {
        return this.honorWallElement;
    }

    public boolean isHonorWallSwitch() {
        return this.honorWallSwitch;
    }
}
