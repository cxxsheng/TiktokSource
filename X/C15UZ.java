package X;

import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15UZ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15UZ {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public int LJII;
    public final CommentNodeVO LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15UZ)) {
            return false;
        }
        C15UZ c15uz = (C15UZ) obj;
        return this.LIZ == c15uz.LIZ && this.LIZIZ == c15uz.LIZIZ && this.LIZJ == c15uz.LIZJ && this.LIZLLL == c15uz.LIZLLL && Intrinsics.areEqual(this.LJ, c15uz.LJ) && Intrinsics.areEqual(this.LJFF, c15uz.LJFF) && Intrinsics.areEqual(this.LJI, c15uz.LJI) && this.LJII == c15uz.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c15uz.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31;
        String str = this.LJFF;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJII) * 31) + this.LJIIIIZZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GalleryCommentInfo(mediaType=");
        sb.append(this.LIZ);
        sb.append(", commentRank=");
        sb.append(this.LIZIZ);
        sb.append(", videoNum=");
        sb.append(this.LIZJ);
        sb.append(", imageNum=");
        sb.append(this.LIZLLL);
        sb.append(", commentSwitchType=");
        sb.append(this.LJ);
        sb.append(", commentId=");
        sb.append(this.LJFF);
        sb.append(", userCommentLevel=");
        sb.append(this.LJI);
        sb.append(", contentRank=");
        sb.append(this.LJII);
        sb.append(", commentNodeVO=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C15UZ(int i, int i2, int i3, int i4, String commentSwitchType, String str, String str2, int i5, CommentNodeVO commentNodeVO) {
        Intrinsics.checkNotNullParameter(commentSwitchType, "commentSwitchType");
        Intrinsics.checkNotNullParameter(commentNodeVO, "commentNodeVO");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = commentSwitchType;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = i5;
        this.LJIIIIZZ = commentNodeVO;
    }
}
