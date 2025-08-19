package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class AddCartData implements Serializable {

    @SerializedName("cart_id")
    public final String cartId;

    @SerializedName("cart_id_str")
    public final String cartIdString;

    @SerializedName("cart_num")
    public final Integer cartNum;

    public final AddCartData copy(String str, Integer num, String str2) {
        return new AddCartData(str, num, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddCartData)) {
            return false;
        }
        AddCartData addCartData = (AddCartData) obj;
        return Intrinsics.areEqual(this.cartId, addCartData.cartId) && Intrinsics.areEqual(this.cartNum, addCartData.cartNum) && Intrinsics.areEqual(this.cartIdString, addCartData.cartIdString);
    }

    public int hashCode() {
        String str = this.cartId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.cartNum;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.cartIdString;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddCartData(cartId=");
        sb.append(this.cartId);
        sb.append(", cartNum=");
        sb.append(this.cartNum);
        sb.append(", cartIdString=");
        sb.append(this.cartIdString);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCartId() {
        return this.cartId;
    }

    public final String getCartIdString() {
        return this.cartIdString;
    }

    public final Integer getCartNum() {
        return this.cartNum;
    }

    public AddCartData() {
        this(null, null, null);
    }

    public final JSONObject asJSONDescription() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cart_id", this.cartId);
        jSONObject.put("cart_num", this.cartNum);
        jSONObject.put("cart_id_str", this.cartIdString);
        return jSONObject;
    }

    public AddCartData(String str, Integer num, String str2) {
        this.cartId = str;
        this.cartNum = num;
        this.cartIdString = str2;
    }
}
