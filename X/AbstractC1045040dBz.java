package X;

import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dBz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1045040dBz {
    public final CommentListRecyclerViewModel LIZ;
    public final CommentListVMData LIZIZ;
    public final AbstractC1045160dCB LIZJ;

    public final CommentListModuleState LJ() {
        return this.LIZ.bl1();
    }

    public AbstractC1045040dBz(CommentListRecyclerViewModel commentListViewModel) {
        Intrinsics.checkNotNullParameter(commentListViewModel, "commentListViewModel");
        this.LIZ = commentListViewModel;
        this.LIZIZ = commentListViewModel.g;
        this.LIZJ = commentListViewModel.h;
    }

    public final int LIZJ(String str) {
        if (str == null) {
            return -1;
        }
        Iterator<ICommentItem> it = LJ().LIZ.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(C1043910dAA.LIZ(it.next()), str)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final int LIZLLL(int i) {
        Iterator<ICommentItem> it = LJ().LIZ.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (it.next().getViewType() != i) {
                i2++;
            } else {
                return i2;
            }
        }
        return -1;
    }

    public static int LIZIZ(Comment comment, List itemList) {
        CommentItemViewState commentItemViewState;
        Comment comment2;
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        if (comment == null) {
            return -1;
        }
        Iterator it = itemList.iterator();
        int i = 0;
        while (it.hasNext()) {
            ICommentItem iCommentItem = (ICommentItem) it.next();
            if (!Intrinsics.areEqual(C1043910dAA.LIZ(iCommentItem), comment.getCid())) {
                String fakeId = null;
                if ((iCommentItem instanceof CommentItemViewState) && (commentItemViewState = (CommentItemViewState) iCommentItem) != null && (comment2 = commentItemViewState.getComment()) != null) {
                    fakeId = comment2.getFakeId();
                }
                if (!Intrinsics.areEqual(fakeId, comment.getFakeId())) {
                    i++;
                }
            }
            return i;
        }
        return -1;
    }
}
