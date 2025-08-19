package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.084O, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C084O {

    @SerializedName("timestamp")
    public final long LIZ;

    @SerializedName("data")
    public final List<C1845030y0I> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C084O)) {
            return false;
        }
        C084O c084o = (C084O) obj;
        return this.LIZ == c084o.LIZ && Intrinsics.areEqual(this.LIZIZ, c084o.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        List<C1845030y0I> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMRecentShareResponseBody(timestamp=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1845030y0I> LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public C084O() {
        this(0L, null);
    }

    public C084O(long j, List<C1845030y0I> list) {
        this.LIZ = j;
        this.LIZIZ = list;
    }
}
