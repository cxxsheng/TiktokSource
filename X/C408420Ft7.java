package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ft7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408420Ft7 {

    @SerializedName("need_prefetch")
    public final int LIZ;

    @SerializedName("list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408420Ft7)) {
            return false;
        }
        C408420Ft7 c408420Ft7 = (C408420Ft7) obj;
        return this.LIZ == c408420Ft7.LIZ && Intrinsics.areEqual(this.LIZIZ, c408420Ft7.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<String> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AtmosphereResourceCacheConfig(needPrefetch=");
        sb.append(this.LIZ);
        sb.append(", resources=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C408420Ft7() {
        this(1, CollectionsKt__CollectionsKt.emptyList());
    }

    public C408420Ft7(int i, List<String> list) {
        this.LIZ = i;
        this.LIZIZ = list;
    }
}
