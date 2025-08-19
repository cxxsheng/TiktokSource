package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U3B, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U3B {
    public final long LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0U3B)) {
            return false;
        }
        C0U3B c0u3b = (C0U3B) obj;
        return this.LIZ == c0u3b.LIZ && Intrinsics.areEqual(this.LIZIZ, c0u3b.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PerfMobData(startTime=");
        sb.append(this.LIZ);
        sb.append(", keyword=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0U3B(long j, String str) {
        boolean z;
        this.LIZ = j;
        this.LIZIZ = str;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        this.LIZJ = z;
    }
}
