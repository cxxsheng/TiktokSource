package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ztf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C918360Ztf {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C918360Ztf)) {
            return false;
        }
        C918360Ztf c918360Ztf = (C918360Ztf) obj;
        return Intrinsics.areEqual(this.LIZ, c918360Ztf.LIZ) && this.LIZIZ == c918360Ztf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c918360Ztf.LIZJ) && this.LIZLLL == c918360Ztf.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = str2 != null ? str2.hashCode() : 0;
        long j2 = this.LIZLLL;
        return ((i + iHashCode2) * 31) + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ModelRecordInfo(modelPath=");
        sb.append(this.LIZ);
        sb.append(", modelVersion=");
        sb.append(this.LIZIZ);
        sb.append(", zipPath=");
        sb.append(this.LIZJ);
        sb.append(", updateTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C918360Ztf(long j, long j2, String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = str2;
        this.LIZLLL = j2;
    }
}
