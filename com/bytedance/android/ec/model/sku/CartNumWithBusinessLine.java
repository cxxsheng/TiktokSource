package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class CartNumWithBusinessLine implements Serializable {

    @SerializedName("cart_business_line_id")
    public final Integer cartBusinessLineId;

    @SerializedName("num")
    public final Integer num;

    public final CartNumWithBusinessLine copy(Integer num, Integer num2) {
        return new CartNumWithBusinessLine(num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CartNumWithBusinessLine)) {
            return false;
        }
        CartNumWithBusinessLine cartNumWithBusinessLine = (CartNumWithBusinessLine) obj;
        return Intrinsics.areEqual(this.cartBusinessLineId, cartNumWithBusinessLine.cartBusinessLineId) && Intrinsics.areEqual(this.num, cartNumWithBusinessLine.num);
    }

    public int hashCode() {
        Integer num = this.cartBusinessLineId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.num;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CartNumWithBusinessLine(cartBusinessLineId=");
        sb.append(this.cartBusinessLineId);
        sb.append(", num=");
        sb.append(this.num);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCartBusinessLineId() {
        return this.cartBusinessLineId;
    }

    public final Integer getNum() {
        return this.num;
    }

    public CartNumWithBusinessLine() {
        this(null, null);
    }

    public final JSONObject asJSONDescription() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cart_business_line_id", this.cartBusinessLineId);
        jSONObject.put("num", this.num);
        return jSONObject;
    }

    public CartNumWithBusinessLine(Integer num, Integer num2) {
        this.cartBusinessLineId = num;
        this.num = num2;
    }
}
