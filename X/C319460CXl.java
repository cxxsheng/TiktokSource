package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319460CXl {
    public final int LIZ;
    public final Object LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319460CXl)) {
            return false;
        }
        C319460CXl c319460CXl = (C319460CXl) obj;
        return this.LIZ == c319460CXl.LIZ && Intrinsics.areEqual(this.LIZIZ, c319460CXl.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Object obj = this.LIZIZ;
        return i + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AvatarBadgeData(type=");
        sb.append(this.LIZ);
        sb.append(", info=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319460CXl(int i, Object obj) {
        this.LIZ = i;
        this.LIZIZ = obj;
    }
}
