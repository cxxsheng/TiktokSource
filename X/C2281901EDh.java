package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EDh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2281901EDh {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public String LJ;

    public C2281901EDh() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2281901EDh)) {
            return false;
        }
        C2281901EDh c2281901EDh = (C2281901EDh) obj;
        return this.LIZ == c2281901EDh.LIZ && this.LIZIZ == c2281901EDh.LIZIZ && this.LIZJ == c2281901EDh.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2281901EDh.LIZLLL) && Intrinsics.areEqual(this.LJ, c2281901EDh.LJ);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Status(hasfirstLoad=");
        sb.append(this.LIZ);
        sb.append(", hasMoreUpward=");
        sb.append(this.LIZIZ);
        sb.append(", hasMoreDownward=");
        sb.append(this.LIZJ);
        sb.append(", cachedStartCursor=");
        sb.append(this.LIZLLL);
        sb.append(", cachedEndCursor=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2281901EDh(int i) {
        this.LIZ = false;
        this.LIZIZ = true;
        this.LIZJ = true;
        this.LIZLLL = null;
        this.LJ = null;
    }
}
