package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nt4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1456150nt4 {
    public final Boolean LIZ;
    public final Boolean LIZIZ;
    public final List<String> LIZJ;
    public final Long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1456150nt4)) {
            return false;
        }
        C1456150nt4 c1456150nt4 = (C1456150nt4) obj;
        return Intrinsics.areEqual(this.LIZ, c1456150nt4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1456150nt4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1456150nt4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1456150nt4.LIZLLL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.LIZLLL;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VolumeData(isMute=");
        sb.append(this.LIZ);
        sb.append(", isMusicActive=");
        sb.append(this.LIZIZ);
        sb.append(", volumeList=");
        sb.append(this.LIZJ);
        sb.append(", currentTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1456150nt4(Long l, Boolean bool, Boolean bool2, List list) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = list;
        this.LIZLLL = l;
    }
}
