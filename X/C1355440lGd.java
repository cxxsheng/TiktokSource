package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lGd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355440lGd {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final C1355650lGy LJ;
    public final boolean LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1355440lGd)) {
            return false;
        }
        C1355440lGd c1355440lGd = (C1355440lGd) obj;
        return Intrinsics.areEqual(this.LIZ, c1355440lGd.LIZ) && this.LIZIZ == c1355440lGd.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1355440lGd.LIZJ) && this.LIZLLL == c1355440lGd.LIZLLL && Intrinsics.areEqual(this.LJ, c1355440lGd.LJ) && this.LJFF == c1355440lGd.LJFF && this.LJI == c1355440lGd.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        C1355650lGy c1355650lGy = this.LJ;
        return ((((iHashCode2 + (c1355650lGy != null ? c1355650lGy.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCoverConfig(coverType=");
        sb.append(this.LIZ);
        sb.append(", pageType=");
        sb.append(this.LIZIZ);
        sb.append(", eventType=");
        sb.append(this.LIZJ);
        sb.append(", shouldPlayWhenInit=");
        sb.append(this.LIZLLL);
        sb.append(", loopData=");
        sb.append(this.LJ);
        sb.append(", muteWhenPlay=");
        sb.append(this.LJFF);
        sb.append(", openActionSheet=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1355440lGd(String str, int i, String str2, boolean z, C1355650lGy c1355650lGy, boolean z2, boolean z3) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = z;
        this.LJ = c1355650lGy;
        this.LJFF = z2;
        this.LJI = z3;
    }
}
