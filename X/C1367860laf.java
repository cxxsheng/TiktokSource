package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0laf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1367860laf {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1367860laf)) {
            return false;
        }
        C1367860laf c1367860laf = (C1367860laf) obj;
        return Intrinsics.areEqual(this.LIZ, c1367860laf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1367860laf.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterNameWithCategory(filterName=");
        sb.append(this.LIZ);
        sb.append(", category=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1367860laf(String filterName, String str) {
        Intrinsics.checkNotNullParameter(filterName, "filterName");
        this.LIZ = filterName;
        this.LIZIZ = str;
    }
}
