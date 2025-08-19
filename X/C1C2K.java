package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C2K, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C2K {
    public final int LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1C2K)) {
            return false;
        }
        C1C2K c1c2k = (C1C2K) obj;
        return this.LIZ == c1c2k.LIZ && Intrinsics.areEqual(this.LIZIZ, c1c2k.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1c2k.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1c2k.LIZLLL) && Intrinsics.areEqual(this.LJ, c1c2k.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SetRankDataEntity(dataType=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(", priority=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(", zoneId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1C2K(int i, String value, Integer num, String str, String str2) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = i;
        this.LIZIZ = value;
        this.LIZJ = num;
        this.LIZLLL = str;
        this.LJ = str2;
    }
}
