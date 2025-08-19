package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.PunishEffect")
/* loaded from: classes51.dex */
public class PunishEffect {

    @SerializedName("effect_id")
    public long LIZ;

    @SerializedName("effect_name")
    public String LIZIZ;

    @SerializedName("effect_image")
    public ImageModel LIZJ;

    @SerializedName("lowest_score")
    public int LIZLLL;

    @SerializedName("duration")
    public long LJ;

    @SerializedName("need_medicine_count")
    public int LJFF;

    @SerializedName("usable")
    public boolean LJI;
}
