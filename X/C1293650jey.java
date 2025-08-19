package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293650jey {
    public final String LIZ;
    public final Throwable LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1293650jey)) {
            return false;
        }
        C1293650jey c1293650jey = (C1293650jey) obj;
        return Intrinsics.areEqual(this.LIZ, c1293650jey.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1293650jey.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Throwable th = this.LIZIZ;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChunkOpenState(state=");
        sb.append(this.LIZ);
        sb.append(", throwable=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1293650jey(String state, Throwable th) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
        this.LIZIZ = th;
    }
}
