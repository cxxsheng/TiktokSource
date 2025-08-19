package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969750bEY {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969750bEY)) {
            return false;
        }
        C969750bEY c969750bEY = (C969750bEY) obj;
        return this.LIZ == c969750bEY.LIZ && Intrinsics.areEqual(this.LIZIZ, c969750bEY.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Error(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C969750bEY(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
