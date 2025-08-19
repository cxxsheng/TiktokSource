package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vmC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759410vmC {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final Throwable LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1759410vmC)) {
            return false;
        }
        C1759410vmC c1759410vmC = (C1759410vmC) obj;
        return this.LIZ == c1759410vmC.LIZ && this.LIZIZ == c1759410vmC.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1759410vmC.LIZJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Throwable th = this.LIZJ;
        return i + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrequencyControlResult(shouldShow=");
        sb.append(this.LIZ);
        sb.append(", isSuccess=");
        sb.append(this.LIZIZ);
        sb.append(", error=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1759410vmC(boolean z, Throwable th, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = th;
    }
}
