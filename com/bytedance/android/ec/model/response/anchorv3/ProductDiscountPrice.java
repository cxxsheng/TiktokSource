package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ProductDiscountPrice implements Serializable {

    @SerializedName("header")
    public final String header;

    @SerializedName("price")
    public final long price;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.price), this.header};
    }

    public final ProductDiscountPrice copy(long j, String header) {
        Intrinsics.checkNotNullParameter(header, "header");
        return new ProductDiscountPrice(j, header);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ProductDiscountPrice) {
            return CheckNpe.checkEqual(((ProductDiscountPrice) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ProductDiscountPrice:%s,%s", getObjects());
    }

    public final String getHeader() {
        return this.header;
    }

    public final long getPrice() {
        return this.price;
    }

    public ProductDiscountPrice() {
        this(0L, "");
    }

    public ProductDiscountPrice(long j, String header) {
        Intrinsics.checkNotNullParameter(header, "header");
        this.price = j;
        this.header = header;
    }
}
