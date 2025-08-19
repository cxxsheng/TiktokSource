package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07wp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2068807wp {
    public final Boolean LIZ;
    public final List<String> LIZIZ;
    public final Boolean LIZJ;

    public C2068807wp() {
        this(null, null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2068807wp)) {
            return false;
        }
        C2068807wp c2068807wp = (C2068807wp) obj;
        return Intrinsics.areEqual(this.LIZ, c2068807wp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2068807wp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2068807wp.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECHybridPrefetchExtraData(isPrefetchBeforeMallCreated=");
        sb.append(this.LIZ);
        sb.append(", prefetchApiKeys=");
        sb.append(this.LIZIZ);
        sb.append(", isLoadMore=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2068807wp(Boolean bool, Boolean bool2, List list, int i) {
        bool = (i & 1) != 0 ? Boolean.FALSE : bool;
        list = (i & 2) != 0 ? null : list;
        bool2 = (i & 4) != 0 ? null : bool2;
        this.LIZ = bool;
        this.LIZIZ = list;
        this.LIZJ = bool2;
    }
}
