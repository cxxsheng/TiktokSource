package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d6T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041620d6T {
    /* JADX WARN: Multi-variable type inference failed */
    public static ICommentItem LIZ(RecyclerView.ViewHolder holder) {
        InterfaceC1041550d6M interfaceC1041550d6M;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ICommentItem iCommentItemLLJJ = null;
        if ((holder instanceof InterfaceC1041550d6M) && (interfaceC1041550d6M = (InterfaceC1041550d6M) holder) != null) {
            iCommentItemLLJJ = interfaceC1041550d6M.LLJJ();
        }
        if (holder instanceof AbstractC1041720d6d) {
            AbstractC1041720d6d abstractC1041720d6d = (AbstractC1041720d6d) holder;
            if (C1044620dBJ.LJJIIZI(abstractC1041720d6d.i2())) {
                return new CommentItemViewState(abstractC1041720d6d.i2());
            }
            return iCommentItemLLJJ;
        }
        return iCommentItemLLJJ;
    }
}
