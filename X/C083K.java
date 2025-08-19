package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.083K, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C083K {
    public final boolean LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C083K)) {
            return false;
        }
        C083K c083k = (C083K) obj;
        return this.LIZ == c083k.LIZ && Intrinsics.areEqual(this.LIZIZ, c083k.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Integer num = this.LIZIZ;
        return i + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterLeftViewStatus(visible=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C083K(boolean z, Integer num) {
        this.LIZ = z;
        this.LIZIZ = num;
    }
}
