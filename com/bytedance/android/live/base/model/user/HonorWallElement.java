package com.bytedance.android.live.base.model.user;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public class HonorWallElement {
    public static int TYPE_DRESS_UP = 5;
    public static int TYPE_FANS_CLUB = 2;
    public static int TYPE_GIFT = 3;
    public static int TYPE_KTV = 8;
    public static int TYPE_LEVEL = 1;
    public static int TYPE_PK_SEASON = 9;
    public static int TYPE_SHOP_FANS_CLUB = 6;
    public static int TYPE_UNKNOWN = 0;
    public static int TYPE_VIP = 4;

    @SerializedName("extra_info")
    public ExtraInfo extraInfo;

    @SerializedName("honor_wall_content")
    public HonorWallContent honorWallContent;

    @SerializedName("id")
    public int id;

    @SerializedName("name")
    public String name;

    public ExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public HonorWallContent getHonorWallContent() {
        return this.honorWallContent;
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }
}
