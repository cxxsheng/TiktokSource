package X;

import com.ss.android.ugc.aweme.comment.model.Comment;

/* renamed from: X.0dAf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044220dAf {
    public static final boolean LIZ(Comment comment) {
        if (comment == null) {
            return false;
        }
        if (comment.getCommentType() != 1 && comment.getCommentType() != 224 && comment.getCommentType() != 304) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(Comment comment) {
        if (comment == null) {
            return false;
        }
        if (comment.getCommentType() != 2 && comment.getCommentType() != 225 && comment.getCommentType() != 305 && comment.getCommentType() != 306) {
            return false;
        }
        return true;
    }
}
