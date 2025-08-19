package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gx5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189560gx5 {

    @SerializedName("timeout")
    public final Long LIZ;

    @SerializedName("cache_valid_time")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1189560gx5)) {
            return false;
        }
        C1189560gx5 c1189560gx5 = (C1189560gx5) obj;
        return Intrinsics.areEqual(this.LIZ, c1189560gx5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1189560gx5.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchGuessSseExpConfig(timeout=");
        sb.append(this.LIZ);
        sb.append(", cacheValidTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public C1189560gx5() {
        this(null, null);
    }

    public C1189560gx5(Long l, Long l2) {
        this.LIZ = l;
        this.LIZIZ = l2;
    }
}
