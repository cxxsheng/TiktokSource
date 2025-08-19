package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uWX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711260uWX {
    public final boolean LIZ;
    public final String LIZIZ;

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThreadSilentData(silent=");
        sb.append(this.LIZ);
        sb.append(", reason=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (Intrinsics.areEqual(C1711260uWX.class, cls) && (obj instanceof C1711260uWX)) {
            C1711260uWX c1711260uWX = (C1711260uWX) obj;
            if (c1711260uWX.LIZ == this.LIZ && Intrinsics.areEqual(c1711260uWX.LIZIZ, this.LIZIZ)) {
                return true;
            }
        }
        return false;
    }

    public C1711260uWX(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
