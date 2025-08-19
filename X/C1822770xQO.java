package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xQO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1822770xQO {
    public final long LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final Object LJI;
    public final long LJII;
    public final long LJIIIIZZ;
    public final Integer LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1822770xQO)) {
            return false;
        }
        C1822770xQO c1822770xQO = (C1822770xQO) obj;
        return this.LIZ == c1822770xQO.LIZ && Intrinsics.areEqual(this.LIZIZ, c1822770xQO.LIZIZ) && this.LIZJ == c1822770xQO.LIZJ && this.LIZLLL == c1822770xQO.LIZLLL && this.LJ == c1822770xQO.LJ && this.LJFF == c1822770xQO.LJFF && Intrinsics.areEqual(this.LJI, c1822770xQO.LJI) && this.LJII == c1822770xQO.LJII && this.LJIIIIZZ == c1822770xQO.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1822770xQO.LJIIIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        Object obj = this.LJI;
        int iHashCode2 = obj == null ? 0 : obj.hashCode();
        long j2 = this.LJII;
        long j3 = this.LJIIIIZZ;
        int i = (((((iHashCode + iHashCode2) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31;
        Integer num = this.LJIIIZ;
        return i + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrWsSingleRequestData(seqId=");
        sb.append(this.LIZ);
        sb.append(", requestId=");
        sb.append(this.LIZIZ);
        sb.append(", retryCount=");
        sb.append(this.LIZJ);
        sb.append(", service=");
        sb.append(this.LIZLLL);
        sb.append(", method=");
        sb.append(this.LJ);
        sb.append(", isWsConnectedAtStart=");
        sb.append(this.LJFF);
        sb.append(", data=");
        sb.append(this.LJI);
        sb.append(", bizRequestStartMillis=");
        sb.append(this.LJII);
        sb.append(", singleRequestStartMillis=");
        sb.append(this.LJIIIIZZ);
        sb.append(", wsConnectStateAtStart=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1822770xQO(long j, String requestId, int i, int i2, int i3, boolean z, Object obj, long j2, long j3, Integer num) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.LIZ = j;
        this.LIZIZ = requestId;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = z;
        this.LJI = obj;
        this.LJII = j2;
        this.LJIIIIZZ = j3;
        this.LJIIIZ = num;
    }
}
