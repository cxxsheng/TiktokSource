package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bC6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968230bC6 {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968230bC6)) {
            return false;
        }
        C968230bC6 c968230bC6 = (C968230bC6) obj;
        return Intrinsics.areEqual(this.LIZ, c968230bC6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968230bC6.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenSearchInfo(query=");
        sb.append(this.LIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C968230bC6(String query, String str) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.LIZ = query;
        this.LIZIZ = str;
    }
}
