package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Rp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21072617Rp {

    @SerializedName("ecommerce_coupon")
    public final C21073117Ru LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C21072617Rp) && Intrinsics.areEqual(this.LIZ, ((C21072617Rp) obj).LIZ);
    }

    public final int hashCode() {
        C21073117Ru c21073117Ru = this.LIZ;
        if (c21073117Ru == null) {
            return 0;
        }
        return c21073117Ru.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraInfo(ecommerceCoupon=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C21073117Ru LIZ() {
        return this.LIZ;
    }

    public C21072617Rp() {
        this(null);
    }

    public C21072617Rp(C21073117Ru c21073117Ru) {
        this.LIZ = c21073117Ru;
    }
}
