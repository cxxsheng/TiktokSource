package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.CommentSummaryTipsModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d73, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041980d73 extends AbstractC1040700d4z {
    @Override // X.AbstractC1040700d4z
    public final int LJI() {
        return 507;
    }

    @Override // X.InterfaceC1042970d8e
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C1041970d72(parent, LJFF().getFragment());
    }

    @Override // X.InterfaceC1042970d8e
    public final void LIZ(RecyclerView.ViewHolder holder, int i) {
        CommentSummaryTipsModel commentSummaryTipsModel;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1041970d72) {
            List<ICommentItem> data = LJFF().getAdapter().getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            ICommentItem iCommentItem = data.get(i);
            if (iCommentItem instanceof CommentSummaryTipsModel) {
                commentSummaryTipsModel = (CommentSummaryTipsModel) iCommentItem;
            } else {
                commentSummaryTipsModel = null;
            }
            C1041970d72 c1041970d72 = (C1041970d72) holder;
            c1041970d72.l = LJFF().LJFF();
            c1041970d72.j = LJFF().LIZ();
            c1041970d72.h2(commentSummaryTipsModel);
        }
    }
}
