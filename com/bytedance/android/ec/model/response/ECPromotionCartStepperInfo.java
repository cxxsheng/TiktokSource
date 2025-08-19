package com.bytedance.android.ec.model.response;

import X.C0A42;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECPromotionCartStepperInfo {

    @SerializedName("cart_num")
    public int LIZ;

    @SerializedName("disable")
    public boolean LIZIZ;

    @SerializedName("mask_style")
    public Long LIZJ;

    @SerializedName("action")
    public C0A42 LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECPromotionCartStepperInfo)) {
            return false;
        }
        ECPromotionCartStepperInfo eCPromotionCartStepperInfo = (ECPromotionCartStepperInfo) obj;
        return this.LIZ == eCPromotionCartStepperInfo.LIZ && this.LIZIZ == eCPromotionCartStepperInfo.LIZIZ && Intrinsics.areEqual(this.LIZJ, eCPromotionCartStepperInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, eCPromotionCartStepperInfo.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Long l = this.LIZJ;
        int iHashCode = (i + (l == null ? 0 : l.hashCode())) * 31;
        C0A42 c0a42 = this.LIZLLL;
        return iHashCode + (c0a42 != null ? c0a42.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECPromotionCartStepperInfo(cartNum=");
        sb.append(this.LIZ);
        sb.append(", disableStepper=");
        sb.append(this.LIZIZ);
        sb.append(", maskStyle=");
        sb.append(this.LIZJ);
        sb.append(", action=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0A42 LIZ() {
        return this.LIZLLL;
    }

    public final int getCartNum() {
        return this.LIZ;
    }

    public final boolean getDisableStepper() {
        return this.LIZIZ;
    }

    public ECPromotionCartStepperInfo() {
        this(0, false, null, null);
    }

    public final void setCartNum(int i) {
        this.LIZ = i;
    }

    public ECPromotionCartStepperInfo(int i, boolean z, Long l, C0A42 c0a42) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = l;
        this.LIZLLL = c0a42;
    }
}
