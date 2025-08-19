package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Udh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781060Udh {

    @SerializedName("max_count")
    public final Integer LIZ;

    @SerializedName("time_interval")
    public final List<Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781060Udh)) {
            return false;
        }
        C781060Udh c781060Udh = (C781060Udh) obj;
        return Intrinsics.areEqual(this.LIZ, c781060Udh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c781060Udh.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<Integer> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Retry(maxCount=");
        sb.append(this.LIZ);
        sb.append(", timeInterval=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZIZ;
    }

    public C781060Udh() {
        this(3, null);
    }

    public C781060Udh(Integer num, List<Integer> list) {
        this.LIZ = num;
        this.LIZIZ = list;
    }
}
