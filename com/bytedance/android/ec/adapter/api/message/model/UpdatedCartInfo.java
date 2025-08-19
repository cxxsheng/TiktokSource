package com.bytedance.android.ec.adapter.api.message.model;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.UpdatedCartInfo")
/* loaded from: classes51.dex */
public class UpdatedCartInfo {

    @SerializedName("horizontal")
    public RoomCartStateHorizontal horizontal;

    @SerializedName("global_custom_icons")
    public RoomCartIconsMsg roomCartIcons;

    @SerializedName("vertical")
    public RoomCartStateVertical vertical;

    @ProtoMessage("webcast.data.GlobalCustomIcons")
    public static class RoomCartIconsMsg extends RoomCartIcons {
    }

    @ProtoMessage("webcast.data.CartHorizontal")
    public static class RoomCartStateHorizontal extends RoomCartState {
    }

    @ProtoMessage("webcast.data.CartVertical")
    public static class RoomCartStateVertical extends RoomCartState {
    }
}
