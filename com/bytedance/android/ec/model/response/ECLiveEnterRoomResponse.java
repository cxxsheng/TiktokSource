package com.bytedance.android.ec.model.response;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.model.response.action.ECRedirectData;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes48.dex */
public final class ECLiveEnterRoomResponse extends ECApiData {

    @SerializedName("cart_custom_config_v2")
    public CartCustomConfig a;

    @SerializedName("auto_apply_coupon")
    public AutoApplyCoupon b;

    @SerializedName("room_info")
    public RoomInfo c;

    @SerializedName("replace_related_info")
    public String d;

    @SerializedName("redirect_data")
    public ECRedirectData e;

    @SerializedName("route_rule")
    public String f;

    public final AutoApplyCoupon getAutoApplyCoupon() {
        return this.b;
    }

    public final CartCustomConfig getCartCustomConfig() {
        return this.a;
    }

    public final ECRedirectData getRedirectData() {
        return this.e;
    }

    public final String getReplaceRelatedInfo() {
        return this.d;
    }

    public final RoomInfo getRoomInfo() {
        return this.c;
    }

    public final String getRouteRule() {
        return this.f;
    }
}
