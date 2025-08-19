package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DhU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350250DhU {
    public final String LIZ;
    public final Integer LIZIZ;
    public final Boolean LIZJ;

    public C350250DhU() {
        this(null, null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C350250DhU)) {
            return false;
        }
        C350250DhU c350250DhU = (C350250DhU) obj;
        return Intrinsics.areEqual(this.LIZ, c350250DhU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c350250DhU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c350250DhU.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuCommonCacheNextData(nextSkuId=");
        sb.append(this.LIZ);
        sb.append(", nextCount=");
        sb.append(this.LIZIZ);
        sb.append(", nextIsBigMode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C350250DhU(String str, Integer num, Boolean bool, int i) {
        str = (i & 1) != 0 ? null : str;
        num = (i & 2) != 0 ? null : num;
        bool = (i & 4) != 0 ? null : bool;
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = bool;
    }
}
