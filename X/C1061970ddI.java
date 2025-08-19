package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.GroupDataAccessor;
import com.ss.android.ugc.aweme.comment.root.ICommentGroupData;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ddI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061970ddI<T extends ICommentGroupData> extends GroupDataAccessor<T> {
    public final Comment LIZIZ;

    @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
    public final User getGroupAuthor() {
        Comment comment = this.LIZIZ;
        if (comment != null) {
            return comment.getUser();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
    public final boolean isSelf() {
        User user;
        Comment comment = this.LIZIZ;
        if (comment != null) {
            user = comment.getUser();
        } else {
            user = null;
        }
        return C10W6.LJIL(user);
    }

    @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
    public final void setCommentCount(long j) {
        Comment comment = this.LIZIZ;
        if (comment != null) {
            comment.setReplyCommentTotal(j);
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
    public final long getCommentCount(long j) {
        Comment comment = this.LIZIZ;
        if (comment != null) {
            return comment.getReplyCommentTotal();
        }
        return j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1061970ddI(T data, Comment comment) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZIZ = comment;
    }
}
