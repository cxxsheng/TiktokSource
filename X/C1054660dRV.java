package X;

import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dRV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054660dRV implements ITrackContext {
    public final CommentRoot<?> LIZ;
    public final Comment LIZIZ;

    public C1054660dRV(CommentRoot commentRoot, Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.LIZ = commentRoot;
        this.LIZIZ = comment;
    }
}
