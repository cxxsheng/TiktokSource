package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03WM, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03WM {
    public final int LIZ;
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C03WM)) {
            return false;
        }
        C03WM c03wm = (C03WM) obj;
        return this.LIZ == c03wm.LIZ && Intrinsics.areEqual(this.LIZIZ, c03wm.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<String> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MateReportRequestParams(scene=");
        sb.append(this.LIZ);
        sb.append(", idList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C03WM(int i, List<String> list) {
        this.LIZ = i;
        this.LIZIZ = list;
    }
}
