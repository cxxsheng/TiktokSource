package X;

import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentVideoDescStruct;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dAA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043910dAA {
    public static final String LIZ(ICommentItem iCommentItem) {
        InterfaceC1043920dAB interfaceC1043920dAB;
        String id;
        if (!(iCommentItem instanceof InterfaceC1043920dAB) || (interfaceC1043920dAB = (InterfaceC1043920dAB) iCommentItem) == null || (id = interfaceC1043920dAB.getId()) == null) {
            return "";
        }
        return id;
    }

    public static final String LIZIZ(ICommentItem iCommentItem) {
        Intrinsics.checkNotNullParameter(iCommentItem, "<this>");
        if (StringUtilsKt.isNonNullOrEmpty(LIZ(iCommentItem))) {
            return LIZ(iCommentItem);
        }
        if (iCommentItem instanceof InterfaceC1040120d43) {
            Comment comment = ((InterfaceC1040120d43) iCommentItem).getComment();
            if (comment != null) {
                return comment.getFakeId();
            }
            return null;
        }
        return "";
    }

    public static final int LIZJ(List<? extends ICommentItem> list) {
        Comment comment;
        Intrinsics.checkNotNullParameter(list, "<this>");
        int i = 0;
        for (ICommentItem iCommentItem : list) {
            if (iCommentItem instanceof CommentItemViewState) {
                CommentItemViewState commentItemViewState = (CommentItemViewState) iCommentItem;
                if (!(commentItemViewState.getComment() instanceof CommentStruct) && !(commentItemViewState.getComment() instanceof CommentVideoDescStruct) && ((comment = commentItemViewState.getComment()) == null || comment.getReplyId() == null || Intrinsics.areEqual(comment.getReplyId(), "0"))) {
                    i++;
                }
            }
        }
        return i;
    }

    public static final void LIZLLL(ICommentItem iCommentItem, String value) {
        InterfaceC1043920dAB interfaceC1043920dAB;
        Intrinsics.checkNotNullParameter(value, "value");
        if ((iCommentItem instanceof InterfaceC1043920dAB) && (interfaceC1043920dAB = (InterfaceC1043920dAB) iCommentItem) != null) {
            interfaceC1043920dAB.setId(value);
        }
    }
}
