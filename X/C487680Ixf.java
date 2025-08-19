package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ixf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C487680Ixf {
    public final int LIZ;
    public final Long LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C487680Ixf)) {
            return false;
        }
        C487680Ixf c487680Ixf = (C487680Ixf) obj;
        return this.LIZ == c487680Ixf.LIZ && Intrinsics.areEqual(this.LIZIZ, c487680Ixf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c487680Ixf.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Long l = this.LIZIZ;
        int iHashCode = (i + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuthPreCheckResult(errCode=");
        sb.append(this.LIZ);
        sb.append(", serverErrNo=");
        sb.append(this.LIZIZ);
        sb.append(", serverErrMsg=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C487680Ixf(int i, Long l, String str) {
        this.LIZ = i;
        this.LIZIZ = l;
        this.LIZJ = str;
    }
}
