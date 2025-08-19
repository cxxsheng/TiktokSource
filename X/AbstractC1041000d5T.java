package X;

import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d5T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1041000d5T {
    public final int LIZ = 100;

    public abstract int LIZ(Comment comment, List<TextExtraStruct> list, int i, CommentColorMode commentColorMode, CommentItemViewState commentItemViewState);

    public abstract boolean LIZIZ(Comment comment);

    public int LIZLLL() {
        return this.LIZ;
    }

    public boolean LIZJ(CommentItemViewState commentItem) {
        Intrinsics.checkNotNullParameter(commentItem, "commentItem");
        Comment comment = commentItem.getComment();
        if (comment != null) {
            return LIZIZ(comment);
        }
        return false;
    }
}
