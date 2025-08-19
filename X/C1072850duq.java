package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0duq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072850duq {
    public static final Comment LIZ(Comment comment) {
        List<Comment> replyComments;
        if (comment.getReplyComments() == null || ((replyComments = comment.getReplyComments()) != null && replyComments.isEmpty())) {
            return comment;
        }
        List<Comment> replyComments2 = comment.getReplyComments();
        if (replyComments2 != null) {
            return (Comment) CollectionsKt___CollectionsKt.getOrNull(replyComments2, 0);
        }
        return null;
    }
}
