package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vLO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1742790vLO {
    public final String LIZ;
    public boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1742790vLO)) {
            return false;
        }
        C1742790vLO c1742790vLO = (C1742790vLO) obj;
        return Intrinsics.areEqual(this.LIZ, c1742790vLO.LIZ) && this.LIZIZ == c1742790vLO.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeDuplicateEntry(searchKey=");
        sb.append(this.LIZ);
        sb.append(", hasMobBindFinish=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1742790vLO(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
