package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NO0, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NO0 {
    public final int LIZ;
    public final C598100NRd LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NO0)) {
            return false;
        }
        C0NO0 c0no0 = (C0NO0) obj;
        return this.LIZ == c0no0.LIZ && Intrinsics.areEqual(this.LIZIZ, c0no0.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C598100NRd c598100NRd = this.LIZIZ;
        return i + (c598100NRd == null ? 0 : c598100NRd.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabDataWrapper(statusCode=");
        sb.append(this.LIZ);
        sb.append(", tabAreaVO=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0NO0(int i, C598100NRd c598100NRd) {
        this.LIZ = i;
        this.LIZIZ = c598100NRd;
    }
}
