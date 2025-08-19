package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.CommentControlTipsModel;
import com.vivo.push.BuildConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d6z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041940d6z extends AbstractC1040700d4z {
    @Override // X.AbstractC1040700d4z
    public final int LJI() {
        return BuildConfig.VERSION_CODE;
    }

    @Override // X.InterfaceC1042970d8e
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C1041930d6y(parent);
    }

    @Override // X.InterfaceC1042970d8e
    public final void LIZ(RecyclerView.ViewHolder holder, int i) {
        CommentControlTipsModel commentControlTipsModel;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1041930d6y) {
            List<ICommentItem> data = LJFF().getAdapter().getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            ICommentItem iCommentItem = data.get(i);
            if (iCommentItem instanceof CommentControlTipsModel) {
                commentControlTipsModel = (CommentControlTipsModel) iCommentItem;
            } else {
                commentControlTipsModel = null;
            }
            C1041930d6y c1041930d6y = (C1041930d6y) holder;
            c1041930d6y.g = LJFF().LIZ();
            c1041930d6y.i2(commentControlTipsModel);
        }
    }
}
