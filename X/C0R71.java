package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.filter.FilterBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R71, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R71 {
    public final FilterBean LIZ;
    public final C0R72 LIZIZ;
    public final String LIZJ;
    public final Float LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0R71)) {
            return false;
        }
        C0R71 c0r71 = (C0R71) obj;
        return Intrinsics.areEqual(this.LIZ, c0r71.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0r71.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0r71.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c0r71.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Float f = this.LIZLLL;
        return iHashCode + (f == null ? 0 : f.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterApplyData(filter=");
        sb.append(this.LIZ);
        sb.append(", source=");
        sb.append(this.LIZIZ);
        sb.append(", filePath=");
        sb.append(this.LIZJ);
        sb.append(", intensity=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0R71(FilterBean filter, C0R72 source, String filePath, Float f) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.LIZ = filter;
        this.LIZIZ = source;
        this.LIZJ = filePath;
        this.LIZLLL = f;
    }
}
