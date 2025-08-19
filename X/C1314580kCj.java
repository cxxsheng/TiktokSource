package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kCj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1314580kCj {
    public final boolean LIZ;
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1314580kCj)) {
            return false;
        }
        C1314580kCj c1314580kCj = (C1314580kCj) obj;
        return this.LIZ == c1314580kCj.LIZ && Intrinsics.areEqual(this.LIZIZ, c1314580kCj.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Boolean bool = this.LIZIZ;
        return i + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StyleConfig(isSleepStyle=");
        sb.append(this.LIZ);
        sb.append(", isOfficialAwemeStyle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1314580kCj(boolean z, Boolean bool) {
        this.LIZ = z;
        this.LIZIZ = bool;
    }
}
