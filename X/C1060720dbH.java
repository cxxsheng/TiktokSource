package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dbH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060720dbH implements InterfaceC374110Ees {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final boolean LJI;
    public final boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1060720dbH)) {
            return false;
        }
        C1060720dbH c1060720dbH = (C1060720dbH) obj;
        return Intrinsics.areEqual(this.LIZ, c1060720dbH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1060720dbH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1060720dbH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1060720dbH.LIZLLL) && Intrinsics.areEqual(this.LJ, c1060720dbH.LJ) && Intrinsics.areEqual(this.LJFF, c1060720dbH.LJFF) && this.LJI == c1060720dbH.LJI && this.LJII == c1060720dbH.LJII;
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
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        return ((((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentAnchorState(iconUrl=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", desc=");
        sb.append(this.LIZJ);
        sb.append(", suffix=");
        sb.append(this.LIZLLL);
        sb.append(", subDesc=");
        sb.append(this.LJ);
        sb.append(", funcDesc=");
        sb.append(this.LJFF);
        sb.append(", isSingeLine=");
        sb.append(this.LJI);
        sb.append(", hideAll=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1060720dbH(String str, boolean z, boolean z2, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = z;
        this.LJII = z2;
    }
}
