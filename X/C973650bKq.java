package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bKq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973650bKq {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C973650bKq)) {
            return false;
        }
        C973650bKq c973650bKq = (C973650bKq) obj;
        return Intrinsics.areEqual(this.LIZ, c973650bKq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c973650bKq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c973650bKq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c973650bKq.LIZLLL) && this.LJ == c973650bKq.LJ && Intrinsics.areEqual(this.LJFF, c973650bKq.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return ((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJ) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyC2FeedReqTransParams(previousEnterFrom=");
        sb.append(this.LIZ);
        sb.append(", latestActionInfo=");
        sb.append(this.LIZIZ);
        sb.append(", userRealtimeActions=");
        sb.append(this.LIZJ);
        sb.append(", returnFrom=");
        sb.append(this.LIZLLL);
        sb.append(", dataListCnt=");
        sb.append(this.LJ);
        sb.append(", commonTransInfo=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C973650bKq(String str, String str2, String str3, String str4, int i, String commonTransInfo) {
        Intrinsics.checkNotNullParameter(commonTransInfo, "commonTransInfo");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = i;
        this.LJFF = commonTransInfo;
    }
}
