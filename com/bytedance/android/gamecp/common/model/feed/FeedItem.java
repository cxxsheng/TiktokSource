package com.bytedance.android.gamecp.common.model.feed;

import X.C1IFJ;
import X.C1IFL;
import X.InterfaceC264890AJo;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.android.tools.pbadapter.annotation.ProtoField;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

@ProtoMessage("webcast.api.feed.FeedItem")
/* loaded from: classes51.dex */
public class FeedItem {
    public transient JSONObject adJSONObject;

    @SerializedName("banner")
    public C1IFL bannerContainer;
    public transient List<C1IFJ> banners;

    @SerializedName("data")
    @IgnoreProtoDecode
    public JsonObject data;

    @SerializedName("is_ad")
    public boolean isAd;
    public transient InterfaceC264890AJo item;
    public transient String logPb;
    public List<Room> mSkylightList;
    public transient Object object;
    public transient boolean repeatDisable;

    @SerializedName("rid")
    public String resId;

    @ProtoField("data")
    public transient Room room;

    @SerializedName("tags")
    public List<String> tags;

    @SerializedName("type")
    public int type;
    public transient String searchReqId = "";
    public transient String searchId = "";

    /* renamed from: item, reason: merged with bridge method [inline-methods] */
    public InterfaceC264890AJo m266item() {
        return this.item;
    }

    public String logPb() {
        return this.logPb;
    }

    public String requestId() {
        return this.resId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.item});
    }

    public String toString() {
        InterfaceC264890AJo interfaceC264890AJo = this.item;
        if (interfaceC264890AJo == null) {
            return "null";
        }
        return interfaceC264890AJo.toString();
    }

    public Room getRoom() {
        Room room = this.room;
        if (room != null) {
            return room;
        }
        Room room2 = (Room) GsonProtectorUtils.fromJson(GsonHelper.get(), (JsonElement) this.data, Room.class);
        this.room = room2;
        return room2;
    }

    public void init() {
        int i = this.type;
        if (i == 1 || i == 2 || i == 4 || i == 5) {
            this.item = getRoom();
        }
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public void setRoomFrom(FeedItem feedItem) {
        this.data = feedItem.data;
        this.room = feedItem.room;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        InterfaceC264890AJo interfaceC264890AJo = this.item;
        InterfaceC264890AJo interfaceC264890AJo2 = ((FeedItem) obj).item;
        if (interfaceC264890AJo == interfaceC264890AJo2 || (interfaceC264890AJo != null && interfaceC264890AJo.equals(interfaceC264890AJo2))) {
            return true;
        }
        return false;
    }

    public static FeedItem create(int i, InterfaceC264890AJo interfaceC264890AJo) {
        FeedItem feedItem = new FeedItem();
        feedItem.type = i;
        feedItem.item = interfaceC264890AJo;
        return feedItem;
    }

    public static FeedItem create(int i, InterfaceC264890AJo interfaceC264890AJo, String str, String str2) {
        FeedItem feedItem = new FeedItem();
        feedItem.type = i;
        feedItem.item = interfaceC264890AJo;
        feedItem.logPb = str;
        feedItem.resId = str2;
        return feedItem;
    }
}
