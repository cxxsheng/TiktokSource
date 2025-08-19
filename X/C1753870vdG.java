package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vdG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753870vdG {
    public final boolean LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1753870vdG)) {
            return false;
        }
        C1753870vdG c1753870vdG = (C1753870vdG) obj;
        return this.LIZ == c1753870vdG.LIZ && this.LIZIZ == c1753870vdG.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1753870vdG.LIZJ) && this.LIZLLL == c1753870vdG.LIZLLL && this.LJ == c1753870vdG.LJ;
    }

    public final int hashCode() {
        return ((((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isRequesting ");
        sb.append(this.LIZ);
        sb.append(" reason ");
        sb.append(this.LIZIZ);
        sb.append(" from ");
        sb.append(this.LIZJ);
        sb.append(" conversationCnt ");
        sb.append(this.LIZLLL);
        sb.append(" hasMore ");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    public C1753870vdG(int i, int i2, String from, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = from;
        this.LIZLLL = i2;
        this.LJ = z2;
    }
}
