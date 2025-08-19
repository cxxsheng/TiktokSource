package com.bytedance.android.livesdk.chatroom.msgboard;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public class VSMsgBoardDress {

    @SerializedName("badge_detail_info")
    public String badgeDetailInfo;

    @SerializedName("badge_mini_icon")
    public IImageModel badgeMiniIcon;

    @SerializedName("dress_id")
    public long dressId;

    @SerializedName("dress_image")
    public IImageModel dressImage;

    @SerializedName("dress_type")
    public int dressType;

    @SerializedName("entity_id")
    public long entityId;

    @SerializedName("has_paid")
    public int hasPaid;

    @SerializedName("paid_type")
    public int paidType;

    @SerializedName("dress_name")
    public String dressName = "";

    @SerializedName("dress_color")
    public String dressColor = "";

    public boolean isFree() {
        int i = this.paidType;
        if (i != 0 && i != 2) {
            return false;
        }
        return true;
    }
}
