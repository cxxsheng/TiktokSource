package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dJk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1049850dJk {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;
    public final String LJII;
    public final Integer LJIIIIZZ;
    public final Integer LJIIIZ;
    public final String LJIIJ;
    public final int LJIIJJI;
    public final String LJIIL;
    public final Integer LJIILIIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final C1046600dEV LJIIZILJ;
    public final CommentRoot<?> LJIJ;
    public final String LJIJI;
    public final Comment LJIJJ;
    public final int LIZJ = 20;
    public final String LJIILJJIL = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1049850dJk)) {
            return false;
        }
        C1049850dJk c1049850dJk = (C1049850dJk) obj;
        return Intrinsics.areEqual(this.LIZ, c1049850dJk.LIZ) && this.LIZIZ == c1049850dJk.LIZIZ && this.LIZJ == c1049850dJk.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1049850dJk.LIZLLL) && Intrinsics.areEqual(this.LJ, c1049850dJk.LJ) && Intrinsics.areEqual(this.LJFF, c1049850dJk.LJFF) && this.LJI == c1049850dJk.LJI && Intrinsics.areEqual(this.LJII, c1049850dJk.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1049850dJk.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1049850dJk.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1049850dJk.LJIIJ) && this.LJIIJJI == c1049850dJk.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1049850dJk.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1049850dJk.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1049850dJk.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1049850dJk.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1049850dJk.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c1049850dJk.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1049850dJk.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1049850dJk.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c1049850dJk.LJIJJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJI) * 31;
        String str5 = this.LJII;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJIIIZ;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str6 = this.LJIIJ;
        int iHashCode8 = (((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.LJIIJJI) * 31;
        String str7 = this.LJIIL;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num3 = this.LJIILIIL;
        int iHashCode10 = (iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str8 = this.LJIILJJIL;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIILL;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIILLIIL;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        C1046600dEV c1046600dEV = this.LJIIZILJ;
        int iHashCode14 = (iHashCode13 + (c1046600dEV == null ? 0 : c1046600dEV.hashCode())) * 31;
        CommentRoot<?> commentRoot = this.LJIJ;
        int iHashCode15 = (iHashCode14 + (commentRoot == null ? 0 : commentRoot.hashCode())) * 31;
        String str11 = this.LJIJI;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Comment comment = this.LJIJJ;
        return iHashCode16 + (comment != null ? comment.hashCode() : 0);
    }

    public final String toString() {
        return "FetchReplyTreeParams(commentId=" + this.LIZ + ", cursor=" + this.LIZIZ + ", count=" + this.LIZJ + ", aid=" + this.LIZLLL + ", insertCids=" + this.LJ + ", twoLevelInsertCids=" + this.LJFF + ", channelId=" + this.LJI + ", city=" + this.LJII + ", followerCount=" + this.LJIIIIZZ + ", isFamiliar=" + this.LJIIIZ + ", secAuthorUid=" + this.LJIIJ + ", itemType=" + this.LJIIJJI + ", topQueryWord=" + this.LJIIL + ", commentLevel=" + this.LJIILIIL + ", channelExt=" + this.LJIILJJIL + ", adInfo=" + this.LJIILL + ", token=" + this.LJIILLIIL + ", serverData=" + this.LJIIZILJ + ", commentRoot=" + this.LJIJ + ", language=" + this.LJIJI + ", parentComment=" + this.LJIJJ + ')';
    }

    public C1049850dJk(String str, long j, String str2, String str3, String str4, int i, String str5, Integer num, Integer num2, String str6, int i2, String str7, Integer num3, String str8, String str9, C1046600dEV c1046600dEV, CommentRoot commentRoot, String str10, Comment comment) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = i;
        this.LJII = str5;
        this.LJIIIIZZ = num;
        this.LJIIIZ = num2;
        this.LJIIJ = str6;
        this.LJIIJJI = i2;
        this.LJIIL = str7;
        this.LJIILIIL = num3;
        this.LJIILL = str8;
        this.LJIILLIIL = str9;
        this.LJIIZILJ = c1046600dEV;
        this.LJIJ = commentRoot;
        this.LJIJI = str10;
        this.LJIJJ = comment;
    }
}
