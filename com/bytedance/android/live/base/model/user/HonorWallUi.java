package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes16.dex */
public class HonorWallUi {

    @SerializedName("bgs")
    public Map<Integer, HonorWallBg> bgs;

    public static class HonorWallBg {

        @SerializedName("gradient_end")
        public String gradientEnd;

        @SerializedName("gradient_start")
        public String gradientStart;

        @SerializedName("icon")
        public IImageModel icon;
    }
}
