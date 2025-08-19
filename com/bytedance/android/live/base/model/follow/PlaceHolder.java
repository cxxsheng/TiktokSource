package com.bytedance.android.live.base.model.follow;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.feed.Placeholder")
/* loaded from: classes51.dex */
public class PlaceHolder {

    @SerializedName("msg")
    public String msg = "";

    @SerializedName("type")
    public int type;
}
