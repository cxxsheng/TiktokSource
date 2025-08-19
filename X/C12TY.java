package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12TY, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12TY {
    public final boolean LIZ;
    public final C12TZ LIZIZ;
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12TY)) {
            return false;
        }
        C12TY c12ty = (C12TY) obj;
        return this.LIZ == c12ty.LIZ && Intrinsics.areEqual(this.LIZIZ, c12ty.LIZIZ) && this.LIZJ == c12ty.LIZJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C12TZ c12tz = this.LIZIZ;
        int iHashCode = c12tz == null ? 0 : c12tz.hashCode();
        long j = this.LIZJ;
        return ((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[isSuccess:");
        sb.append(this.LIZ);
        sb.append(", error:");
        sb.append(this.LIZIZ);
        sb.append(", injectDexTime:");
        sb.append(this.LIZJ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C12TY(boolean z, C12TZ c12tz) {
        this(z, c12tz, 0L);
    }

    public C12TY(boolean z, C12TZ c12tz, long j) {
        this.LIZ = z;
        this.LIZIZ = c12tz;
        this.LIZJ = j;
    }
}
