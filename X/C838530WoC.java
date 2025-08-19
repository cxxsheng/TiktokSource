package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WoC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C838530WoC {
    public final int LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final C278440Aox LJFF;
    public final C278440Aox LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C838530WoC)) {
            return false;
        }
        C838530WoC c838530WoC = (C838530WoC) obj;
        return this.LIZ == c838530WoC.LIZ && this.LIZIZ == c838530WoC.LIZIZ && Intrinsics.areEqual(this.LIZJ, c838530WoC.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c838530WoC.LIZLLL) && Intrinsics.areEqual(this.LJ, c838530WoC.LJ) && Intrinsics.areEqual(this.LJFF, c838530WoC.LJFF) && Intrinsics.areEqual(this.LJI, c838530WoC.LJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LIZJ;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        C278440Aox c278440Aox = this.LJFF;
        int iHashCode4 = (iHashCode3 + (c278440Aox == null ? 0 : c278440Aox.hashCode())) * 31;
        C278440Aox c278440Aox2 = this.LJI;
        return iHashCode4 + (c278440Aox2 != null ? c278440Aox2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OperateInfo(type=");
        sb.append(this.LIZ);
        sb.append(", time=");
        sb.append(this.LIZIZ);
        sb.append(", listenerName=");
        sb.append(this.LIZJ);
        sb.append(", viewName=");
        sb.append(this.LIZLLL);
        sb.append(", viewId=");
        sb.append(this.LJ);
        sb.append(", startMoveInfo=");
        sb.append(this.LJFF);
        sb.append(", endMoveInfo=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C838530WoC(int i, long j, String str, String str2, Integer num, C278440Aox c278440Aox, C278440Aox c278440Aox2, int i2) {
        str = (i2 & 4) != 0 ? null : str;
        str2 = (i2 & 8) != 0 ? null : str2;
        num = (i2 & 16) != 0 ? null : num;
        c278440Aox = (i2 & 32) != 0 ? null : c278440Aox;
        c278440Aox2 = (i2 & 64) != 0 ? null : c278440Aox2;
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = num;
        this.LJFF = c278440Aox;
        this.LJI = c278440Aox2;
    }
}
