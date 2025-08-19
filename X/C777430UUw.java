package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777430UUw {

    @SerializedName("day_begin")
    public final Integer LIZ;

    @SerializedName("day_end")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777430UUw)) {
            return false;
        }
        C777430UUw c777430UUw = (C777430UUw) obj;
        return Intrinsics.areEqual(this.LIZ, c777430UUw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c777430UUw.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DayTimeConfig(dayBegin=");
        sb.append(this.LIZ);
        sb.append(", dayEnd=");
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

    public C777430UUw() {
        this(null, null);
    }

    public final boolean LIZJ() {
        if (this.LIZ != null && this.LIZIZ != null) {
            return false;
        }
        return true;
    }

    public C777430UUw(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
