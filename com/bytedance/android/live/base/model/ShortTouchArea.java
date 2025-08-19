package com.bytedance.android.live.base.model;

import X.C0ALD;
import X.C266340APd;
import X.C266370APg;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.ShortTouchArea")
/* loaded from: classes51.dex */
public class ShortTouchArea {

    @SerializedName("type")
    public int LIZ;

    @SerializedName("priority")
    public int LIZIZ;

    @SerializedName("min_webcast_sdk_version")
    public int LIZJ;

    @SerializedName("short_touch_type")
    public int LIZLLL;

    @IgnoreProtoFieldCheck
    @SerializedName("current_time")
    public long LJ;

    @SerializedName("short_touch_info")
    public C266370APg LJFF;

    @SerializedName("short_touch_big_card")
    public C266340APd LJI;

    @SerializedName("container_payload")
    public String LJII;

    @SerializedName("load_type")
    public int LJIIIIZZ;

    @SerializedName("bubble_params")
    public C0ALD LJIIIZ;

    @SerializedName("name")
    public String LJIIJ;

    @SerializedName("enhanced_touch")
    public int LJIIJJI;

    @SerializedName("dynamic_priority")
    public long LJIIL;

    @SerializedName("hide_mode")
    public int hideMode;
}
