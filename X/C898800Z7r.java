package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z7r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898800Z7r {
    public final boolean LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C898800Z7r)) {
            return false;
        }
        C898800Z7r c898800Z7r = (C898800Z7r) obj;
        return this.LIZ == c898800Z7r.LIZ && Intrinsics.areEqual(this.LIZIZ, c898800Z7r.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreBindResult(success=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C898800Z7r(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
