package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yZn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1867040yZn {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final List<Integer> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1867040yZn)) {
            return false;
        }
        C1867040yZn c1867040yZn = (C1867040yZn) obj;
        return this.LIZ == c1867040yZn.LIZ && this.LIZIZ == c1867040yZn.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1867040yZn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1867040yZn.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        List<Integer> list = this.LIZLLL;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public C1867040yZn() {
        this(0, -1000, "", null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[unreadCount:");
        sb.append(this.LIZ);
        sb.append(", sessionType:");
        sb.append(this.LIZIZ);
        sb.append(", sessionId:");
        sb.append(this.LIZJ);
        sb.append("], groups:");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public C1867040yZn(int i, int i2, String sessionId, List<Integer> list) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = sessionId;
        this.LIZLLL = list;
    }
}
