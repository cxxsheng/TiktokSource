package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07HN, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07HN {
    public final boolean LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C07HN)) {
            return false;
        }
        C07HN c07hn = (C07HN) obj;
        return this.LIZ == c07hn.LIZ && Intrinsics.areEqual(this.LIZIZ, c07hn.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeviceCastResult(success=");
        sb.append(this.LIZ);
        sb.append(", toast=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C07HN(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
