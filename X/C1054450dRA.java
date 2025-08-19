package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dRA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054450dRA {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final String LJI;
    public final String LJII;
    public final CommentRoot<?> LJIIIIZZ;
    public final String LJIIIZ;
    public final Comment LJIIJ;
    public int LJIIJJI;

    public C1054450dRA() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1054450dRA)) {
            return false;
        }
        C1054450dRA c1054450dRA = (C1054450dRA) obj;
        return Intrinsics.areEqual(this.LIZ, c1054450dRA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1054450dRA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1054450dRA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1054450dRA.LIZLLL) && this.LJ == c1054450dRA.LJ && this.LJFF == c1054450dRA.LJFF && Intrinsics.areEqual(this.LJI, c1054450dRA.LJI) && Intrinsics.areEqual(this.LJII, c1054450dRA.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1054450dRA.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1054450dRA.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1054450dRA.LJIIJ) && this.LJIIJJI == c1054450dRA.LJIIJJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJ) * 31) + this.LJFF) * 31;
        String str5 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        CommentRoot<?> commentRoot = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (commentRoot == null ? 0 : commentRoot.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Comment comment = this.LJIIJ;
        return ((iHashCode8 + (comment != null ? comment.hashCode() : 0)) * 31) + this.LJIIJJI;
    }

    public final String toString() {
        return "ReplyViaVideoMobParams(enterFrom=" + this.LIZ + ", enterMethod=" + this.LIZIZ + ", aid=" + this.LIZJ + ", parentId=" + this.LIZLLL + ", parentPosition=" + this.LJ + ", secondaryPosition=" + this.LJFF + ", category=" + this.LJI + ", targetCommentId=" + this.LJII + ", group=" + this.LJIIIIZZ + ", scene=" + this.LJIIIZ + ", comment=" + this.LJIIJ + ", replyType=" + this.LJIIJJI + ')';
    }

    public C1054450dRA(String str, String str2, String str3, String str4, int i, int i2, String str5, String str6, CommentRoot commentRoot, String str7, Comment comment, int i3) {
        str6 = (i3 & 128) != 0 ? null : str6;
        commentRoot = (i3 & 256) != 0 ? null : commentRoot;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = commentRoot;
        this.LJIIIZ = str7;
        this.LJIIJ = comment;
        this.LJIIJJI = 0;
    }
}
