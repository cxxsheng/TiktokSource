package com.bytedance.android.livesdk.interactivity.api.publicscreen.api;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes27.dex */
public class OptItem {

    @SerializedName("display_area")
    public long area;

    @SerializedName("item_id")
    public long itemId;

    @SerializedName("priority")
    public long priority;
    public final long TOP = 1;
    public final long MIDDLE = 2;
    public final long BOTTOM = 3;
}
