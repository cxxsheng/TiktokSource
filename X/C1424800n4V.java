package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n4V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1424800n4V {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1424800n4V)) {
            return false;
        }
        C1424800n4V c1424800n4V = (C1424800n4V) obj;
        return Intrinsics.areEqual(this.LIZ, c1424800n4V.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1424800n4V.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1424800n4V.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1424800n4V.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StatusInfo(useStatus=");
        sb.append(this.LIZ);
        sb.append(", repelStatus=");
        sb.append(this.LIZIZ);
        sb.append(", isVideoMerge=");
        sb.append(this.LIZJ);
        sb.append(", countLimit=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1424800n4V() {
        this(null, null, null, null);
    }

    public C1424800n4V(String str, String str2, String str3, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
    }
}
