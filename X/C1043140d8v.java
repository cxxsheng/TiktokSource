package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.CommentGuideModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d8v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043140d8v extends AbstractC1040700d4z {
    @Override // X.AbstractC1040700d4z
    public final int LJI() {
        return 506;
    }

    @Override // X.InterfaceC1042970d8e
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LJFF().getFragment();
        return new C1046650dEa(parent);
    }

    @Override // X.InterfaceC1042970d8e
    public final void LIZ(RecyclerView.ViewHolder holder, int i) {
        CommentGuideModel commentGuideModel;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1046650dEa) {
            List<ICommentItem> data = LJFF().getAdapter().getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            ICommentItem iCommentItem = data.get(i);
            if (iCommentItem instanceof CommentGuideModel) {
                commentGuideModel = (CommentGuideModel) iCommentItem;
            } else {
                commentGuideModel = null;
            }
            C1046650dEa c1046650dEa = (C1046650dEa) holder;
            LJFF().LIZ();
            c1046650dEa.k = LJFF().LIZJ();
            c1046650dEa.h2(commentGuideModel);
        }
    }
}
