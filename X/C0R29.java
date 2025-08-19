package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.filter.FilterBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R29, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R29 {
    public final FilterBean LIZ;
    public final C0R72 LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0R29)) {
            return false;
        }
        C0R29 c0r29 = (C0R29) obj;
        return Intrinsics.areEqual(this.LIZ, c0r29.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0r29.LIZIZ) && this.LIZJ == c0r29.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0r29.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterUpdateEvent(filter=");
        sb.append(this.LIZ);
        sb.append(", source=");
        sb.append(this.LIZIZ);
        sb.append(", fromUser=");
        sb.append(this.LIZJ);
        sb.append(", enterFrom=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0R29(FilterBean filter, C0R72 source, boolean z, String str) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = filter;
        this.LIZIZ = source;
        this.LIZJ = z;
        this.LIZLLL = str;
    }
}
