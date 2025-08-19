package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d2s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039390d2s {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(CommentItemViewState commentItemViewState) {
        Comment comment;
        String cid = null;
        if (commentItemViewState != null) {
            Comment comment2 = commentItemViewState.getComment();
            if (commentItemViewState != null && commentItemViewState.LJIIZILJ() && comment2 != null) {
                if (!comment2.isVisitorFirstCmt()) {
                    Comment comment3 = C502640Jgh.LIZ;
                    if (comment3 != null) {
                        cid = comment3.getCid();
                    }
                    if (!Intrinsics.areEqual(cid, comment2.getCid()) || (comment = C502640Jgh.LIZ) == null || !comment.isVisitorFirstCmt()) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }
}
