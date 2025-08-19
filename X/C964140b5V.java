package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964140b5V {

    @SerializedName("max_length")
    public final Integer LIZ;

    @SerializedName("toast")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964140b5V)) {
            return false;
        }
        C964140b5V c964140b5V = (C964140b5V) obj;
        return Intrinsics.areEqual(this.LIZ, c964140b5V.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964140b5V.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LimitData(maxLength=");
        sb.append(this.LIZ);
        sb.append(", toast=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C964140b5V() {
        this(null, null);
    }

    public C964140b5V(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
