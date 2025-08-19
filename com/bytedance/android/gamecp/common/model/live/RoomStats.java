package com.bytedance.android.gamecp.common.model.live;

import X.C2384291IFc;
import X.InterfaceC2384311IFe;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.RoomStats")
/* loaded from: classes49.dex */
public class RoomStats implements InterfaceC2384311IFe {

    @SerializedName("comment_count")
    public int commentCount;

    @SerializedName("dou_plus_promotion")
    public String douPlusPromotion;

    @SerializedName("enter_count")
    public int enterCount;

    @SerializedName("follow_count")
    public int followCount;

    @SerializedName("gift_uv_count")
    public int giftUVCount;

    @SerializedName("id")
    public long id;

    @SerializedName("id_str")
    public String idStr;

    @SerializedName("money")
    public long money;

    @SerializedName("fan_ticket")
    public long ticket;

    @SerializedName("up_right_stats_str")
    public String topRightStr;

    @SerializedName("up_right_stats_str_complete")
    public String topRightStrComplete;

    @SerializedName("total_user")
    public int totalUser;

    @SerializedName("total_user_desp")
    public String totalUserDesp;

    @SerializedName("total_user_str")
    public String totalUserStr;

    @SerializedName("user_count_composition")
    public C2384291IFc userComposition;

    @SerializedName("user_count_str")
    public String userCountStr;
    public final int INT_32 = 32;
    public final int INT_31 = 31;

    public int getCommentCount() {
        return this.commentCount;
    }

    public String getDouPlusPromotion() {
        return this.douPlusPromotion;
    }

    public int getEnterCount() {
        return this.enterCount;
    }

    @Override // X.InterfaceC2384311IFe
    public int getFollowCount() {
        return this.followCount;
    }

    @Override // X.InterfaceC2384311IFe
    public int getGiftUVCount() {
        return this.giftUVCount;
    }

    @Override // X.InterfaceC2384311IFe
    public long getId() {
        return this.id;
    }

    public String getIdStr() {
        return this.idStr;
    }

    @Override // X.InterfaceC2384311IFe
    public long getMoney() {
        return this.money;
    }

    @Override // X.InterfaceC2384311IFe
    public long getTicket() {
        return this.ticket;
    }

    public String getTopRightStr() {
        return this.topRightStr;
    }

    public String getTopRightStrComplete() {
        return this.topRightStrComplete;
    }

    @Override // X.InterfaceC2384311IFe
    public int getTotalUser() {
        return this.totalUser;
    }

    public String getTotalUserStr() {
        return this.totalUserStr;
    }

    public String getUserCountStr() {
        return this.userCountStr;
    }

    public int hashCode() {
        int iHashCode;
        long j = this.id;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.ticket;
        long j3 = this.money;
        int i2 = (((((((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31) + this.totalUser) * 31) + this.followCount) * 31) + this.giftUVCount) * 31;
        String str = this.idStr;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return i2 + iHashCode;
    }

    public void setCommentCount(int i) {
        this.commentCount = i;
    }

    public void setDouPlusPromotion(String str) {
        this.douPlusPromotion = str;
    }

    public void setEnterCount(int i) {
        this.enterCount = i;
    }

    public void setFollowCount(int i) {
        this.followCount = i;
    }

    public void setGiftUVCount(int i) {
        this.giftUVCount = i;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setIdStr(String str) {
        this.idStr = str;
    }

    public void setMoney(long j) {
        this.money = j;
    }

    public void setTicket(long j) {
        this.ticket = j;
    }

    public void setTopRightStr(String str) {
        this.topRightStr = str;
    }

    public void setTopRightStrComplete(String str) {
        this.topRightStrComplete = str;
    }

    public void setTotalUser(int i) {
        this.totalUser = i;
    }

    public void setTotalUserStr(String str) {
        this.totalUserStr = str;
    }

    public void setUserCountStr(String str) {
        this.userCountStr = str;
    }

    public static RoomStats from(InterfaceC2384311IFe interfaceC2384311IFe) {
        if (interfaceC2384311IFe == null) {
            return null;
        }
        if (interfaceC2384311IFe instanceof RoomStats) {
            Gson gson = GsonHelper.get();
            return (RoomStats) GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, interfaceC2384311IFe), RoomStats.class);
        }
        RoomStats roomStats = new RoomStats();
        roomStats.initWith(interfaceC2384311IFe);
        return roomStats;
    }

    private void initWith(InterfaceC2384311IFe interfaceC2384311IFe) {
        this.id = interfaceC2384311IFe.getId();
        this.ticket = interfaceC2384311IFe.getTicket();
        this.money = interfaceC2384311IFe.getMoney();
        this.totalUser = interfaceC2384311IFe.getTotalUser();
        this.followCount = interfaceC2384311IFe.getFollowCount();
        this.giftUVCount = interfaceC2384311IFe.getGiftUVCount();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RoomStats roomStats = (RoomStats) obj;
        if (this.id != roomStats.id || this.ticket != roomStats.ticket || this.money != roomStats.money || this.followCount != roomStats.followCount || this.giftUVCount != roomStats.giftUVCount) {
            return false;
        }
        String str = this.idStr;
        if (str != null) {
            if (!str.equals(roomStats.idStr)) {
                return false;
            }
        } else if (roomStats.idStr != null) {
            return false;
        }
        if (this.totalUser == roomStats.totalUser) {
            return true;
        }
        return false;
    }
}
