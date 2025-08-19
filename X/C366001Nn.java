package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Nn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C366001Nn {

    @SerializedName("promo_light")
    public final Object LIZ;

    @SerializedName("promo_dark")
    public final Object LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C366001Nn)) {
            return false;
        }
        C366001Nn c366001Nn = (C366001Nn) obj;
        return Intrinsics.areEqual(this.LIZ, c366001Nn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c366001Nn.LIZIZ);
    }

    public final int hashCode() {
        Object obj = this.LIZ;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.LIZIZ;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Theme(promoLight=");
        sb.append(this.LIZ);
        sb.append(", promoDark=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C366001Nn() {
        this(null, null);
    }

    public C366001Nn(Object obj, Object obj2) {
        this.LIZ = obj;
        this.LIZIZ = obj2;
    }
}
