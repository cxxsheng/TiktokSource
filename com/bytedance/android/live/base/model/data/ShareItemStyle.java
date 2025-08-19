package com.bytedance.android.live.base.model.data;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public class ShareItemStyle {

    @SerializedName("icon")
    public IImageModel icon;

    @SerializedName("item_id")
    public String itemId;

    @SerializedName("item_type")
    public String itemType;

    @SerializedName("name")
    public String name;

    @SerializedName("name_color")
    public String nameColor;

    @SerializedName("schema")
    public String schema;
}
