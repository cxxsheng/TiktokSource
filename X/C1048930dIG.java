package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dIG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048930dIG {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final Comment LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1048930dIG)) {
            return false;
        }
        C1048930dIG c1048930dIG = (C1048930dIG) obj;
        return Intrinsics.areEqual(this.LIZ, c1048930dIG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1048930dIG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1048930dIG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1048930dIG.LIZLLL) && Intrinsics.areEqual(this.LJ, c1048930dIG.LJ) && Intrinsics.areEqual(this.LJFF, c1048930dIG.LJFF) && Intrinsics.areEqual(this.LJI, c1048930dIG.LJI) && Intrinsics.areEqual(this.LJII, c1048930dIG.LJII);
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
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Comment comment = this.LJII;
        return iHashCode7 + (comment != null ? comment.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HyperLinkMobParams(hyperLinkType=");
        sb.append(this.LIZ);
        sb.append(", hyperLinkSubType=");
        sb.append(this.LIZIZ);
        sb.append(", hyperLink=");
        sb.append(this.LIZJ);
        sb.append(", hyperContent=");
        sb.append(this.LIZLLL);
        sb.append(", groupId=");
        sb.append(this.LJ);
        sb.append(", authorId=");
        sb.append(this.LJFF);
        sb.append(", enterFrom=");
        sb.append(this.LJI);
        sb.append(", comment=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1048930dIG(String str, String str2, String str3, String str4, String str5, String str6, String str7, Comment comment) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = comment;
    }
}
