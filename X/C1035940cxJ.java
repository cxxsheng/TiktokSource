package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;

/* renamed from: X.0cxJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035940cxJ {
    public static final boolean LIZ(QModel qModel) {
        Comment comment;
        C1035520cwd c1035520cwd;
        Aweme aweme = null;
        if ((qModel instanceof C1035520cwd) && (c1035520cwd = (C1035520cwd) qModel) != null) {
            aweme = c1035520cwd.b;
        }
        if (aweme == null || (comment = aweme.commentFeedOuterComment) == null || !C1044620dBJ.LJJIJIL(comment)) {
            return false;
        }
        return true;
    }
}
