package com.bytedance.android.ec.adapter.api.message.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes51.dex */
public class RoomCartState {

    @SerializedName("allow_show_cart")
    public boolean allowShowCart;

    public static RoomCartState parseFromMap(Map<String, Serializable> map) {
        if (map == null) {
            return null;
        }
        RoomCartState roomCartState = new RoomCartState();
        Serializable serializable = map.get("allow_show_cart");
        if (serializable instanceof Boolean) {
            roomCartState.allowShowCart = ((Boolean) serializable).booleanValue();
        }
        return roomCartState;
    }
}
