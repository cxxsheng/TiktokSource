package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FR0, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FR0 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final C154G LIZJ;

    public C1FR0() {
        this(false, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1FR0)) {
            return false;
        }
        C1FR0 c1fr0 = (C1FR0) obj;
        return this.LIZ == c1fr0.LIZ && this.LIZIZ == c1fr0.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1fr0.LIZJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        C154G c154g = this.LIZJ;
        return i + (c154g == null ? 0 : c154g.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckShowResult(shouldShow=");
        sb.append(this.LIZ);
        sb.append(", shouldRetry=");
        sb.append(this.LIZIZ);
        sb.append(", wrappedStageBean=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1FR0(boolean z, int i) {
        this(false, (i & 2) != 0 ? true : z, null);
    }

    public C1FR0(boolean z, boolean z2, C154G c154g) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = c154g;
    }
}
