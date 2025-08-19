package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dC0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045050dC0 extends AbstractC1045070dC2 {
    public final CommentRoot<?> LIZIZ;
    public final Comment LIZJ;
    public final String LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1045050dC0(CommentRoot commentRoot, Comment comment, String str) {
        super(null);
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.LIZIZ = commentRoot;
        this.LIZJ = comment;
        this.LIZLLL = str;
    }
}
