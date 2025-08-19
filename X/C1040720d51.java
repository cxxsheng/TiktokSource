package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.CommentFoldTipsStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d51, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040720d51 extends AbstractC1040700d4z {
    @Override // X.AbstractC1040700d4z
    public final int LJI() {
        return 505;
    }

    @Override // X.InterfaceC1042970d8e
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C1040860d5F(parent, LJFF().LJII());
    }

    @Override // X.InterfaceC1042970d8e
    public final void LIZ(RecyclerView.ViewHolder holder, int i) {
        CommentFoldTipsStruct commentFoldTipsStruct;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1040860d5F) {
            List<ICommentItem> data = LJFF().getAdapter().getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            ICommentItem iCommentItem = data.get(i);
            if (iCommentItem instanceof CommentFoldTipsStruct) {
                commentFoldTipsStruct = (CommentFoldTipsStruct) iCommentItem;
            } else {
                commentFoldTipsStruct = null;
            }
            C1040860d5F c1040860d5F = (C1040860d5F) holder;
            c1040860d5F.i = LJFF().LIZ();
            c1040860d5F.h2(commentFoldTipsStruct);
        }
    }
}
