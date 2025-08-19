package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BI5, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BI5 {

    @SerializedName("cache_size")
    public final Long LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0BI5) && Intrinsics.areEqual(this.LIZ, ((C0BI5) obj).LIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMVideoPlayCacheConfig(cacheSize=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public C0BI5() {
        this(800L);
    }

    public C0BI5(Long l) {
        this.LIZ = l;
    }
}
