package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.CommentFeedDiggView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d0r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1038140d0r {
    public final CommentFeedDiggView LIZ;
    public final Comment LIZIZ;
    public final CommentRoot<?> LIZJ;
    public final boolean LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1038140d0r) {
            return CheckNpe.checkEqual(((C1038140d0r) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SendDiggRequestParam:%s,%s,%s,%s,%s", LIZ());
    }

    public C1038140d0r(CommentFeedDiggView diggView, Comment comment, CommentRoot commentRoot) {
        Intrinsics.checkNotNullParameter(diggView, "diggView");
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(commentRoot, "commentRoot");
        this.LIZ = diggView;
        this.LIZIZ = comment;
        this.LIZJ = commentRoot;
        this.LIZLLL = true;
        this.LJ = "click_like";
    }
}
