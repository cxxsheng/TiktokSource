package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dqu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070410dqu {

    @SerializedName("time")
    public Integer LIZ;

    @SerializedName("close_count")
    public Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1070410dqu)) {
            return false;
        }
        C1070410dqu c1070410dqu = (C1070410dqu) obj;
        return Intrinsics.areEqual(this.LIZ, c1070410dqu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1070410dqu.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(timeLimit=");
        sb.append(this.LIZ);
        sb.append(", countLimit=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C1070410dqu() {
        this(86400, 3);
    }

    public C1070410dqu(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
