package com.bytedance.android.live.base.model.user;

import X.C266480APr;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.IndustryCertificationRoom")
/* loaded from: classes51.dex */
public class IndustryCertificationRoom {

    @SerializedName("room_owner")
    public C266480APr mRoomOwner;

    public C266480APr getRoomOwner() {
        return this.mRoomOwner;
    }

    public void setRoomOwner(C266480APr c266480APr) {
        this.mRoomOwner = c266480APr;
    }
}
