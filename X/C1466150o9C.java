package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o9C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466150o9C {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1466150o9C)) {
            return false;
        }
        C1466150o9C c1466150o9C = (C1466150o9C) obj;
        return this.LIZ == c1466150o9C.LIZ && Intrinsics.areEqual(this.LIZIZ, c1466150o9C.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Status(statusCode=");
        sb.append(this.LIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1466150o9C() {
        this(0, null);
    }

    public C1466150o9C(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
