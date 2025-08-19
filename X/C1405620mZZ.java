package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mZZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405620mZZ {
    public final long LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1405620mZZ)) {
            return false;
        }
        C1405620mZZ c1405620mZZ = (C1405620mZZ) obj;
        return this.LIZ == c1405620mZZ.LIZ && this.LIZIZ == c1405620mZZ.LIZIZ && this.LIZJ == c1405620mZZ.LIZJ && this.LIZLLL == c1405620mZZ.LIZLLL && Intrinsics.areEqual(this.LJ, c1405620mZZ.LJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (((((i + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str = this.LJ;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FetchDataMonitorInfo(triggerMillis=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", isFetchSuccess=");
        sb.append(this.LIZJ);
        sb.append(", isEmpty=");
        sb.append(this.LIZLLL);
        sb.append(", errorMsg=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1405620mZZ(long j, long j2, String str, boolean z, boolean z2) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = str;
    }
}
