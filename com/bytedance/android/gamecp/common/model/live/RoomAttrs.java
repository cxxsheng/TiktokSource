package com.bytedance.android.gamecp.common.model.live;

import X.C1IF2;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public class RoomAttrs implements C1IF2 {

    @SerializedName("admin_flag")
    public int adminFlag;

    @SerializedName("fanticket_this_room")
    public long currentRoomContribution;

    @SerializedName("rank_this_room")
    public int currentRoomRank;

    @SerializedName("rank")
    public int rank;

    @SerializedName("silence_flag")
    public int silenceFlag;

    @Override // X.C1IF2
    public int getAdminFlag() {
        return this.adminFlag;
    }

    @Override // X.C1IF2
    public int getRank() {
        return this.rank;
    }

    @Override // X.C1IF2
    public int getSilenceFlag() {
        return this.silenceFlag;
    }

    public int hashCode() {
        return (((this.silenceFlag * 31) + this.adminFlag) * 31) + this.rank;
    }

    public void setAdminFlag(int i) {
        this.adminFlag = i;
    }

    public void setRank(int i) {
        this.rank = i;
    }

    public void setSilenceFlag(int i) {
        this.silenceFlag = i;
    }

    private void initWith(C1IF2 c1if2) {
        this.silenceFlag = c1if2.getSilenceFlag();
        this.adminFlag = c1if2.getAdminFlag();
        this.rank = c1if2.getRank();
    }

    public static RoomAttrs from(C1IF2 c1if2) {
        if (c1if2 == null) {
            return null;
        }
        if (c1if2 instanceof RoomAttrs) {
            Gson gson = GsonHelper.get();
            return (RoomAttrs) GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, c1if2), RoomAttrs.class);
        }
        RoomAttrs roomAttrs = new RoomAttrs();
        roomAttrs.initWith(c1if2);
        return roomAttrs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RoomAttrs roomAttrs = (RoomAttrs) obj;
        if (this.silenceFlag == roomAttrs.silenceFlag && this.adminFlag == roomAttrs.adminFlag && this.rank == roomAttrs.rank) {
            return true;
        }
        return false;
    }
}
