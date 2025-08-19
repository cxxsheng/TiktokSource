package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cwa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2250851Cwa {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2250851Cwa)) {
            return false;
        }
        C2250851Cwa c2250851Cwa = (C2250851Cwa) obj;
        return Intrinsics.areEqual(this.LIZ, c2250851Cwa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2250851Cwa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2250851Cwa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2250851Cwa.LIZLLL) && Intrinsics.areEqual(this.LJ, c2250851Cwa.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PitayaEntranceLabelResult(actionName=");
        sb.append(this.LIZ);
        sb.append(", traceId=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", gid=");
        sb.append(this.LIZLLL);
        sb.append(", triggerName=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2250851Cwa(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
