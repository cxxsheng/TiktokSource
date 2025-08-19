package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gQp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1169560gQp {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1169560gQp)) {
            return false;
        }
        C1169560gQp c1169560gQp = (C1169560gQp) obj;
        return this.LIZ == c1169560gQp.LIZ && Intrinsics.areEqual(this.LIZIZ, c1169560gQp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1169560gQp.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchPrefetchResult(code=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", logId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1169560gQp(int i, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
