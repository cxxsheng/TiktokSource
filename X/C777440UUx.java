package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777440UUx {

    @SerializedName("half_popup_time")
    public final C777430UUw LIZ;

    @SerializedName("threshold_toast_time")
    public final C777430UUw LIZIZ;

    @SerializedName("system_rest_mask_time")
    public final C777430UUw LIZJ;

    @SerializedName("system_block_mask_time")
    public final C777430UUw LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777440UUx)) {
            return false;
        }
        C777440UUx c777440UUx = (C777440UUx) obj;
        return Intrinsics.areEqual(this.LIZ, c777440UUx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c777440UUx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c777440UUx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c777440UUx.LIZLLL);
    }

    public final int hashCode() {
        C777430UUw c777430UUw = this.LIZ;
        int iHashCode = (c777430UUw == null ? 0 : c777430UUw.hashCode()) * 31;
        C777430UUw c777430UUw2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c777430UUw2 == null ? 0 : c777430UUw2.hashCode())) * 31;
        C777430UUw c777430UUw3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c777430UUw3 == null ? 0 : c777430UUw3.hashCode())) * 31;
        C777430UUw c777430UUw4 = this.LIZLLL;
        return iHashCode3 + (c777430UUw4 != null ? c777430UUw4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddictionDayTimeConfigMap(halfPopupTime=");
        sb.append(this.LIZ);
        sb.append(", thresholdToastTime=");
        sb.append(this.LIZIZ);
        sb.append(", systemRestMaskTime=");
        sb.append(this.LIZJ);
        sb.append(", systemBlockMaskTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C777430UUw LIZ() {
        return this.LIZ;
    }

    public final C777430UUw LIZIZ() {
        return this.LIZLLL;
    }

    public final C777430UUw LIZJ() {
        return this.LIZJ;
    }

    public final C777430UUw LIZLLL() {
        return this.LIZIZ;
    }

    public C777440UUx() {
        this(null, null, null, null);
    }

    public C777440UUx(C777430UUw c777430UUw, C777430UUw c777430UUw2, C777430UUw c777430UUw3, C777430UUw c777430UUw4) {
        this.LIZ = c777430UUw;
        this.LIZIZ = c777430UUw2;
        this.LIZJ = c777430UUw3;
        this.LIZLLL = c777430UUw4;
    }
}
