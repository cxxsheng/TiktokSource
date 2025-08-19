package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01X8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01X8 {

    @SerializedName("price")
    public final String LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01X8)) {
            return false;
        }
        C01X8 c01x8 = (C01X8) obj;
        return Intrinsics.areEqual(this.LIZ, c01x8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01x8.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PriceInfo(price=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01X8() {
        this(null, null);
    }

    public C01X8(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
