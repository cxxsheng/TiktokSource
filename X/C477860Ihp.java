package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.uniservice.security.UnisusSecuritySearchResult;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ihp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477860Ihp {
    public final List<UnisusSecuritySearchResult> LIZ;
    public final long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C477860Ihp)) {
            return false;
        }
        C477860Ihp c477860Ihp = (C477860Ihp) obj;
        return Intrinsics.areEqual(this.LIZ, c477860Ihp.LIZ) && this.LIZIZ == c477860Ihp.LIZIZ;
    }

    public final int hashCode() {
        List<UnisusSecuritySearchResult> list = this.LIZ;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.LIZIZ;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextCheckResult(matches=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C477860Ihp(List<UnisusSecuritySearchResult> list, long j) {
        this.LIZ = list;
        this.LIZIZ = j;
    }
}
