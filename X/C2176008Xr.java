package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Xr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2176008Xr {

    @SerializedName("height")
    public final Integer LIZ;

    @SerializedName("offset_type")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2176008Xr)) {
            return false;
        }
        C2176008Xr c2176008Xr = (C2176008Xr) obj;
        return Intrinsics.areEqual(this.LIZ, c2176008Xr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2176008Xr.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlaceholderData(height=");
        sb.append(this.LIZ);
        sb.append(", offsetType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C2176008Xr() {
        this(null, null);
    }

    public C2176008Xr(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
