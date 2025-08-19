package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0FIF, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FIF {
    public final int hashCode() {
        int iLIZLLL = C0FIR.LIZLLL(0L);
        return ((iLIZLLL * 31) + iLIZLLL) * 31;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Placeholder(width=");
        sb.append((Object) C0FIR.LJ(0L));
        sb.append(", height=");
        sb.append((Object) C0FIR.LJ(0L));
        sb.append(", placeholderVerticalAlign=");
        sb.append((Object) "Invalid");
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FIF)) {
            return false;
        }
        obj.getClass();
        if (!C0FIR.LIZ(0L, 0L)) {
            return false;
        }
        obj.getClass();
        if (!C0FIR.LIZ(0L, 0L)) {
            return false;
        }
        obj.getClass();
        return true;
    }
}
