package com.bytedance.android.live.broadcast.bgbroadcast.game.sensor_data.model;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

@ProtoMessage("webcast.api.room.ScreenShotCheatDetectRequest")
/* loaded from: classes51.dex */
public class ScreenShotCheatDetectRequest implements Serializable {

    @SerializedName("data")
    public String data = "";
}
