package com.bytedance.android.ec.common.impl.sku.repository.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.sku.CartNumWithBusinessLine;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AddCartResponse extends CommerceBaseResponse {

    @SerializedName("cart_id")
    public String cartId = "";

    @SerializedName("cart_num_with_business_line")
    public List<CartNumWithBusinessLine> cartNumWithBusinessLine;

    @SerializedName("count")
    public int count;

    @SerializedName("after_add_jump_url")
    public String schema;

    @SerializedName("toast_msg")
    public String toastMsg;

    public final String getCartId() {
        return this.cartId;
    }

    public final List<CartNumWithBusinessLine> getCartNumWithBusinessLine() {
        return this.cartNumWithBusinessLine;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getToastMsg() {
        return this.toastMsg;
    }

    public final void setCartNumWithBusinessLine(List<CartNumWithBusinessLine> list) {
        this.cartNumWithBusinessLine = list;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setToastMsg(String str) {
        this.toastMsg = str;
    }

    public final void setCartId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cartId = str;
    }
}
