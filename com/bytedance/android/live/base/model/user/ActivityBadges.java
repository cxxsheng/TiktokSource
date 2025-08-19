package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes16.dex */
public class ActivityBadges {

    @SerializedName("badges")
    public List<NewProfileBadge> badges;

    @SerializedName("open_url")
    public String url;

    public static class GradientColor {

        @SerializedName("from")
        public String from;

        @SerializedName("to")
        public String to;
    }

    public static class NewProfileBadge {

        @SerializedName("bg_color")
        public GradientColor bgColor;

        @SerializedName("expire_date")
        public String expireDate;

        @SerializedName("image")
        public IImageModel image;

        @SerializedName("name")
        public String name;

        @SerializedName("reward_date")
        public String reward_date;

        @SerializedName("bg_icon")
        public IImageModel rightIcon;
    }
}
