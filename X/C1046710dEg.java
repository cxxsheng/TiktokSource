package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dEg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046710dEg {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1046710dEg)) {
            return false;
        }
        C1046710dEg c1046710dEg = (C1046710dEg) obj;
        return Intrinsics.areEqual(this.LIZ, c1046710dEg.LIZ) && this.LIZIZ == c1046710dEg.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1046710dEg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1046710dEg.LIZLLL) && Intrinsics.areEqual(this.LJ, c1046710dEg.LJ) && Intrinsics.areEqual(this.LJFF, c1046710dEg.LJFF) && Intrinsics.areEqual(this.LJI, c1046710dEg.LJI) && Intrinsics.areEqual(this.LJII, c1046710dEg.LJII) && this.LJIIIIZZ == c1046710dEg.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        return ((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopCommentTypeShowMobParams(type=");
        sb.append(this.LIZ);
        sb.append(", order=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", authorId=");
        sb.append(this.LIZLLL);
        sb.append(", groupId=");
        sb.append(this.LJ);
        sb.append(", imprId=");
        sb.append(this.LJFF);
        sb.append(", commentId=");
        sb.append(this.LJI);
        sb.append(", commentUserId=");
        sb.append(this.LJII);
        sb.append(", isAuthor=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1046710dEg(String type, String str, String str2, String str3, String str4, String str5, int i, boolean z, String str6) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = z;
    }
}
