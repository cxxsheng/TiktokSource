package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2263931Dca {
    public final int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final Throwable LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2263931Dca)) {
            return false;
        }
        C2263931Dca c2263931Dca = (C2263931Dca) obj;
        return this.LIZ == c2263931Dca.LIZ && this.LIZIZ == c2263931Dca.LIZIZ && this.LIZJ == c2263931Dca.LIZJ && this.LIZLLL == c2263931Dca.LIZLLL && this.LJ == c2263931Dca.LJ && Intrinsics.areEqual(this.LJFF, c2263931Dca.LJFF) && Intrinsics.areEqual(this.LJI, c2263931Dca.LJI);
    }

    public final int hashCode() {
        int i = ((((((((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        String str = this.LJFF;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Throwable th = this.LJI;
        return iHashCode + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PostResponseData(queryType=");
        sb.append(this.LIZ);
        sb.append(", success=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(", itemCount=");
        sb.append(this.LIZLLL);
        sb.append(", filterType=");
        sb.append(this.LJ);
        sb.append(", uid=");
        sb.append(this.LJFF);
        sb.append(", t=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2263931Dca(int i, boolean z, boolean z2, int i2, int i3, String str, Throwable th) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = str;
        this.LJI = th;
    }
}
