package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UbK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779590UbK {

    @SerializedName("TId")
    public final String LIZ;

    @SerializedName("FilterReason")
    public final C779600UbL LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C779590UbK)) {
            return false;
        }
        C779590UbK c779590UbK = (C779590UbK) obj;
        return Intrinsics.areEqual(this.LIZ, c779590UbK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c779590UbK.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C779600UbL c779600UbL = this.LIZIZ;
        return iHashCode + (c779600UbL != null ? c779600UbL.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterMessage(tid=");
        sb.append(this.LIZ);
        sb.append(", filterReason=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C779600UbL LIZ() {
        return this.LIZIZ;
    }

    public C779590UbK() {
        this(null, null);
    }

    public C779590UbK(String str, C779600UbL c779600UbL) {
        this.LIZ = str;
        this.LIZIZ = c779600UbL;
    }
}
