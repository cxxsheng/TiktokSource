package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GWl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C421120GWl {

    @SerializedName("single_max_length")
    public final Integer LIZ;

    @SerializedName("total_max_length")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C421120GWl)) {
            return false;
        }
        C421120GWl c421120GWl = (C421120GWl) obj;
        return Intrinsics.areEqual(this.LIZ, c421120GWl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c421120GWl.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(singleMaxLength=");
        sb.append(this.LIZ);
        sb.append(", totalMaxLength=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C421120GWl() {
        this(18, 400);
    }

    public C421120GWl(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
