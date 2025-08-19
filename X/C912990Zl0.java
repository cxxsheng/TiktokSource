package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zl0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912990Zl0 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final float LIZJ;

    public C912990Zl0() {
        this(7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C912990Zl0)) {
            return false;
        }
        C912990Zl0 c912990Zl0 = (C912990Zl0) obj;
        return this.LIZ == c912990Zl0.LIZ && Intrinsics.areEqual(this.LIZIZ, c912990Zl0.LIZIZ) && Float.compare(this.LIZJ, c912990Zl0.LIZJ) == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final int hashCode() {
        boolean z = this.LIZ;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        String str = this.LIZIZ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + Float.floatToIntBits(this.LIZJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PitayaTaskConfigProxy(sync=");
        sb.append(this.LIZ);
        sb.append(", entrance=");
        sb.append(this.LIZIZ);
        sb.append(", pendingTimeout=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C912990Zl0(int i) {
        float f;
        if ((i & 4) != 0) {
            f = -1.0f;
        } else {
            f = 0.0f;
        }
        this.LIZ = false;
        this.LIZIZ = null;
        this.LIZJ = f;
    }
}
