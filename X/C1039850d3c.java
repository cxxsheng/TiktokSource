package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0d3c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039850d3c {
    @JvmStatic
    public static final boolean LIZ(Comment comment) {
        if (!(comment instanceof CommentStruct)) {
            if (comment != null) {
                if (comment.getCommentType() != 0 && comment.getServiceId() != 1201 && comment.getCommentType() != 309) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }
}
