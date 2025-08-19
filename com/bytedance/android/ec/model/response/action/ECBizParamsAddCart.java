package com.bytedance.android.ec.model.response.action;

import X.C0OP6;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECBizParamsAddCart {

    @SerializedName("success_toast")
    public final String LIZ;

    @SerializedName("failure_toast")
    public final String LIZIZ;

    @SerializedName("hide_default_toast")
    public final boolean LIZJ;

    @SerializedName("add_cart_from")
    public final String LIZLLL;

    @SerializedName("goods_model")
    public C0OP6 LJ;

    @SerializedName("extra_info")
    public Map<String, String> LJFF;
    public transient Object LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECBizParamsAddCart)) {
            return false;
        }
        ECBizParamsAddCart eCBizParamsAddCart = (ECBizParamsAddCart) obj;
        return Intrinsics.areEqual(this.LIZ, eCBizParamsAddCart.LIZ) && Intrinsics.areEqual(this.LIZIZ, eCBizParamsAddCart.LIZIZ) && this.LIZJ == eCBizParamsAddCart.LIZJ && Intrinsics.areEqual(this.LIZLLL, eCBizParamsAddCart.LIZLLL) && Intrinsics.areEqual(this.LJ, eCBizParamsAddCart.LJ) && Intrinsics.areEqual(this.LJFF, eCBizParamsAddCart.LJFF) && Intrinsics.areEqual(this.LJI, eCBizParamsAddCart.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C0OP6 c0op6 = this.LJ;
        int iHashCode4 = (iHashCode3 + (c0op6 == null ? 0 : c0op6.hashCode())) * 31;
        Map<String, String> map = this.LJFF;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Object obj = this.LJI;
        return iHashCode5 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECBizParamsAddCart(successToast=");
        sb.append(this.LIZ);
        sb.append(", failureToast=");
        sb.append(this.LIZIZ);
        sb.append(", needHideDefaultToast=");
        sb.append(this.LIZJ);
        sb.append(", addCartFrom=");
        sb.append(this.LIZLLL);
        sb.append(", promotion=");
        sb.append(this.LJ);
        sb.append(", extraInfo=");
        sb.append(this.LJFF);
        sb.append(", btmModel=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0OP6 LIZ() {
        return this.LJ;
    }

    public final Map<String, String> getExtraInfo() {
        return this.LJFF;
    }

    public final String getFailureToast() {
        return this.LIZIZ;
    }

    public final boolean getNeedHideDefaultToast() {
        return this.LIZJ;
    }

    public final String getSuccessToast() {
        return this.LIZ;
    }

    public ECBizParamsAddCart() {
        this(null, null, true, "", null, null, null);
    }

    public final void LIZIZ(C0OP6 c0op6) {
        this.LJ = c0op6;
    }

    public final void setExtraInfo(Map<String, String> map) {
        this.LJFF = map;
    }

    public ECBizParamsAddCart(String str, String str2, boolean z, String str3, C0OP6 c0op6, Map<String, String> map, Object obj) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = str3;
        this.LJ = c0op6;
        this.LJFF = map;
        this.LJI = obj;
    }
}
