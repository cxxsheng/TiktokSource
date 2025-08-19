package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ntY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1456450ntY {
    public final boolean LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1456450ntY)) {
            return false;
        }
        C1456450ntY c1456450ntY = (C1456450ntY) obj;
        return this.LIZ == c1456450ntY.LIZ && Intrinsics.areEqual(this.LIZIZ, c1456450ntY.LIZIZ) && this.LIZJ == c1456450ntY.LIZJ && this.LIZLLL == c1456450ntY.LIZLLL;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31;
        long j = this.LIZLLL;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemindMessageModel(show=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(", duration=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1456450ntY(boolean z, String str, int i) {
        this(z, str, i, 30L);
    }

    public C1456450ntY(boolean z, String str, int i, long j) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = j;
    }
}
