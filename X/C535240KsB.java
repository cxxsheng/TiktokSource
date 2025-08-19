package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KsB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535240KsB {
    public Long LIZ;
    public final Long LIZIZ;
    public final String LIZJ;

    public C535240KsB() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C535240KsB)) {
            return false;
        }
        C535240KsB c535240KsB = (C535240KsB) obj;
        return Intrinsics.areEqual(this.LIZ, c535240KsB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c535240KsB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c535240KsB.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchStreamInfo(startTs=");
        sb.append(this.LIZ);
        sb.append(", endTs=");
        sb.append(this.LIZIZ);
        sb.append(", trigger=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C535240KsB(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }
}
