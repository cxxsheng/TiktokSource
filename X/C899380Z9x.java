package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z9x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899380Z9x {
    public int LIZ = 0;
    public C899370Z9w LIZIZ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C899380Z9x)) {
            return false;
        }
        C899380Z9x c899380Z9x = (C899380Z9x) obj;
        return this.LIZ == c899380Z9x.LIZ && Intrinsics.areEqual(this.LIZIZ, c899380Z9x.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C899370Z9w c899370Z9w = this.LIZIZ;
        return i + (c899370Z9w == null ? 0 : c899370Z9w.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchCommentFilterState(filterType=");
        sb.append(this.LIZ);
        sb.append(", cache=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
