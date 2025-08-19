package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319600CXz {
    public final boolean LIZ;
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319600CXz)) {
            return false;
        }
        C319600CXz c319600CXz = (C319600CXz) obj;
        return this.LIZ == c319600CXz.LIZ && Intrinsics.areEqual(this.LIZIZ, c319600CXz.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TitleSingleLineData(titleSingleLine=");
        sb.append(this.LIZ);
        sb.append(", targetSliceIds=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319600CXz(boolean z, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
