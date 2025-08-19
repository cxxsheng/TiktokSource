package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045480dCh extends AbstractC1045550dCo {
    public Comment LIZIZ;
    public final CommentRoot<?> LIZJ;

    public C1045480dCh() {
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1045480dCh(Comment comment, CommentRoot commentRoot, int i) {
        super(null);
        commentRoot = (i & 2) != 0 ? null : commentRoot;
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.LIZIZ = comment;
        this.LIZJ = commentRoot;
    }
}
