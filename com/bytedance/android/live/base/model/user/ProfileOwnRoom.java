package com.bytedance.android.live.base.model.user;

import com.bytedance.common.utility.Lists;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes16.dex */
public class ProfileOwnRoom {

    @SerializedName("room_ids_display")
    public List<Integer> roomIdDisplay;

    @SerializedName("room_ids")
    public List<Long> roomIdList;

    @SerializedName("room_ids_str")
    public List<String> roomIdStrList;

    public List<Long> getRoomIdList() {
        return this.roomIdList;
    }

    public List<String> getRoomIdStrList() {
        return this.roomIdStrList;
    }

    public boolean canJumpToLiveRoom() {
        if (!Lists.isEmpty(this.roomIdDisplay) && this.roomIdDisplay.get(0).intValue() == 0) {
            return false;
        }
        return true;
    }

    public long getId() {
        if (Lists.isEmpty(this.roomIdList)) {
            return 0L;
        }
        return this.roomIdList.get(0).longValue();
    }
}
