package com.bytedance.android.live.base.model.live;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomStats;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.Gson;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.RoomStats")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class RoomStats extends FlexModelBase<IRoomStats> implements IRoomStats {
    public final int INT_31;
    public final int INT_32;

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
    public UserComposition userComposition;

    @SerializedName("user_count_str")
    public String userCountStr;

    @ProtoMessage("webcast.data.RoomStats.UserCountComposition")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class UserComposition extends FlexModelBase<IRoomStats.IUserComposition> implements IRoomStats.IUserComposition {

        @SerializedName("city")
        public double city;

        @SerializedName("my_follow")
        public double follow;

        @SerializedName("other")
        public double other;

        @SerializedName("video_detail")
        public double video;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats.IUserComposition
        public double getCity() {
            return this.city;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats.IUserComposition
        public double getFollow() {
            return this.follow;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats.IUserComposition
        public double getOther() {
            return this.other;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats.IUserComposition
        public double getVideo() {
            return this.video;
        }

        public UserComposition() {
            super(IRoomStats.IUserComposition.class);
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats
    public int getCommentCount() {
        return this.commentCount;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats
    public String getDouPlusPromotion() {
        return this.douPlusPromotion;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats
    public int getEnterCount() {
        return this.enterCount;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats
    public int getFollowCount() {
        return this.followCount;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats
    public int getGiftUVCount() {
        return this.giftUVCount;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats
    public long getId() {
        return this.id;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats
    public String getIdStr() {
        return this.idStr;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats
    public long getMoney() {
        return this.money;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats
    public long getTicket() {
        return this.ticket;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats
    public String getTopRightStr() {
        return this.topRightStr;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats
    public String getTopRightStrComplete() {
        return this.topRightStrComplete;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats
    public int getTotalUser() {
        return this.totalUser;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats
    public String getTotalUserDesp() {
        return this.totalUserDesp;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats
    public String getTotalUserStr() {
        return this.totalUserStr;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats
    public UserComposition getUserComposition() {
        return this.userComposition;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats
    public String getUserCountStr() {
        return this.userCountStr;
    }

    public RoomStats() {
        super(IRoomStats.class);
        this.INT_32 = 32;
        this.INT_31 = 31;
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

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats
    public void setTicket(long j) {
        this.ticket = j;
    }

    public void setTopRightStr(String str) {
        this.topRightStr = str;
    }

    public void setTopRightStrComplete(String str) {
        this.topRightStrComplete = str;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats
    public void setTotalUser(int i) {
        this.totalUser = i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats
    public void setTotalUserStr(String str) {
        this.totalUserStr = str;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomStats
    public void setUserCountStr(String str) {
        this.userCountStr = str;
    }

    public static RoomStats from(IRoomStats iRoomStats) {
        if (iRoomStats == null) {
            return null;
        }
        if (iRoomStats instanceof RoomStats) {
            Gson gson = GsonHelper.get();
            return (RoomStats) GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, iRoomStats), RoomStats.class);
        }
        RoomStats roomStats = new RoomStats();
        roomStats.initWith(iRoomStats);
        return roomStats;
    }

    private void initWith(IRoomStats iRoomStats) {
        this.id = iRoomStats.getId();
        this.ticket = iRoomStats.getTicket();
        this.money = iRoomStats.getMoney();
        this.totalUser = iRoomStats.getTotalUser();
        this.followCount = iRoomStats.getFollowCount();
        this.giftUVCount = iRoomStats.getGiftUVCount();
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
