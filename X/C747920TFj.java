package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TFj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747920TFj {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C747920TFj)) {
            return false;
        }
        C747920TFj c747920TFj = (C747920TFj) obj;
        return Intrinsics.areEqual(this.LIZ, c747920TFj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c747920TFj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c747920TFj.LIZJ) && this.LIZLLL == c747920TFj.LIZLLL && this.LJ == c747920TFj.LJ && this.LJFF == c747920TFj.LJFF;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.LIZLLL;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJFF;
        return i2 + ((int) (j3 ^ (j3 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OperationReportData(name=");
        sb.append(this.LIZ);
        sb.append(", creationId=");
        sb.append(this.LIZIZ);
        sb.append(", shootWay=");
        sb.append(this.LIZJ);
        sb.append(", dataSize=");
        sb.append(this.LIZLLL);
        sb.append(", totalDuration=");
        sb.append(this.LJ);
        sb.append(", count=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C747920TFj(long j, long j2, long j3, String name, String creationId, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = name;
        this.LIZIZ = creationId;
        this.LIZJ = str;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = j3;
    }
}
