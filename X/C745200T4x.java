package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T4x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745200T4x {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C745200T4x)) {
            return false;
        }
        C745200T4x c745200T4x = (C745200T4x) obj;
        return Intrinsics.areEqual(this.LIZ, c745200T4x.LIZ) && Intrinsics.areEqual(this.LIZIZ, c745200T4x.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CancelInfo(cause=");
        sb.append(this.LIZ);
        sb.append(", detail=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C745200T4x(String cause, String str) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.LIZ = cause;
        this.LIZIZ = str;
    }
}
