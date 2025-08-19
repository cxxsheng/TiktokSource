package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes16.dex */
public class ActionConfig {
    public static long TYPE_ANCHOR_RELATION = 6;
    public static long TYPE_CHECK_ADVENTURE = 8;
    public static long TYPE_DIGG = 5;
    public static long TYPE_FLASH_SHOP = 4;
    public static long TYPE_GUEST_LINK_INVITE = 9;
    public static long TYPE_INVITE_ADVENTURE = 7;
    public static long TYPE_LINK = 3;
    public static long TYPE_SECRET_CHAT = 11;
    public static long TYPE_SEND_GIFT = 2;
    public static long TYPE_WGAME = 1;

    @SerializedName("action")
    public IImageModel action;

    @SerializedName("action_name")
    public String actionName;

    @SerializedName("action_type")
    public long actionType;

    @SerializedName("enable")
    public boolean enable = true;

    @SerializedName("click_text")
    public String tips = "";

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("scheme")
    public String scheme = "";

    @IgnoreProtoFieldCheck
    @SerializedName("extra_info")
    public String extraInfo = "";
}
