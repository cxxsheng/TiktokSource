package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.root.GroupDataAccessor;
import com.ss.android.ugc.aweme.comment.services.AwemeCommentCount;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.discuss.comment.CommentJumpUtils;
import java.util.Iterator;

/* renamed from: X.0ddJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061980ddJ<T> implements Observer {
    public static final /* synthetic */ int a = 0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C1061970ddI c1061970ddI;
        Comment comment;
        GroupDataAccessor<?> groupDataAccessor;
        AwemeCommentCount awemeCommentCount = (AwemeCommentCount) obj;
        CommentRoot<?> commentRoot = awemeCommentCount.getCommentRoot();
        if (commentRoot != null && (groupDataAccessor = commentRoot.getGroupDataAccessor()) != null) {
            groupDataAccessor.setCommentCount(awemeCommentCount.LIZIZ);
        }
        CommentRoot<?> commentRoot2 = awemeCommentCount.getCommentRoot();
        GroupDataAccessor<?> groupDataAccessor2 = null;
        if (commentRoot2 != null) {
            groupDataAccessor2 = commentRoot2.getGroupDataAccessor();
        }
        if ((groupDataAccessor2 instanceof C1061970ddI) && (c1061970ddI = (C1061970ddI) groupDataAccessor2) != null && (comment = c1061970ddI.LIZIZ) != null) {
            Iterator<InterfaceC1062040ddP> it = CommentJumpUtils.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().LLLL(comment);
            }
        }
    }
}
