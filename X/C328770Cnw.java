package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cnw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328770Cnw {
    public long LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public boolean LJFF;

    public C328770Cnw() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C328770Cnw)) {
            return false;
        }
        C328770Cnw c328770Cnw = (C328770Cnw) obj;
        return this.LIZ == c328770Cnw.LIZ && this.LIZIZ == c328770Cnw.LIZIZ && this.LIZJ == c328770Cnw.LIZJ && this.LIZLLL == c328770Cnw.LIZLLL && Intrinsics.areEqual(this.LJ, c328770Cnw.LJ) && this.LJFF == c328770Cnw.LJFF;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((((((int) (j ^ (j >>> 32))) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str = this.LJ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResponseStatus(timestamp=");
        sb.append(this.LIZ);
        sb.append(", hitCache=");
        sb.append(this.LIZIZ);
        sb.append(", refresh=");
        sb.append(this.LIZJ);
        sb.append(", chunk=");
        sb.append(this.LIZLLL);
        sb.append(", chunkRequestId=");
        sb.append(this.LJ);
        sb.append(", traxex=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C328770Cnw(int i) {
        this.LIZ = 0L;
        this.LIZIZ = false;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = null;
        this.LJFF = false;
    }
}
