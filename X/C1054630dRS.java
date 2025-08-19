package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dRS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054630dRS {
    public final String LIZ;
    public final CommentRoot<?> LIZIZ;
    public final Comment LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final String LJI;
    public final InterfaceC1051350dMA LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1054630dRS)) {
            return false;
        }
        C1054630dRS c1054630dRS = (C1054630dRS) obj;
        return Intrinsics.areEqual(this.LIZ, c1054630dRS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1054630dRS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1054630dRS.LIZJ) && this.LIZLLL == c1054630dRS.LIZLLL && this.LJ == c1054630dRS.LJ && Intrinsics.areEqual(this.LJFF, c1054630dRS.LJFF) && Intrinsics.areEqual(this.LJI, c1054630dRS.LJI) && Intrinsics.areEqual(this.LJII, c1054630dRS.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CommentRoot<?> commentRoot = this.LIZIZ;
        int iHashCode2 = (iHashCode + (commentRoot == null ? 0 : commentRoot.hashCode())) * 31;
        Comment comment = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (comment == null ? 0 : comment.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str2 = this.LJFF;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJI.hashCode()) * 31;
        InterfaceC1051350dMA interfaceC1051350dMA = this.LJII;
        return iHashCode4 + (interfaceC1051350dMA != null ? interfaceC1051350dMA.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PressCommentMobParams(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", group=");
        sb.append(this.LIZIZ);
        sb.append(", comment=");
        sb.append(this.LIZJ);
        sb.append(", isAuthorOwn=");
        sb.append(this.LIZLLL);
        sb.append(", isCommentAuthor=");
        sb.append(this.LJ);
        sb.append(", panelType=");
        sb.append(this.LJFF);
        sb.append(", enterMethod=");
        sb.append(this.LJI);
        sb.append(", commentTrackNode=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1054630dRS(String str, CommentRoot<?> commentRoot, Comment comment, boolean z, boolean z2, String str2, String enterMethod, InterfaceC1051350dMA interfaceC1051350dMA) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = str;
        this.LIZIZ = commentRoot;
        this.LIZJ = comment;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = str2;
        this.LJI = enterMethod;
        this.LJII = interfaceC1051350dMA;
    }
}
