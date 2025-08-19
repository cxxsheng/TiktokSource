package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.ImageChallengeCommentModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d8q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043090d8q extends AbstractC1040700d4z {
    @Override // X.AbstractC1040700d4z
    public final int LJI() {
        return 503;
    }

    @Override // X.InterfaceC1042970d8e
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C1043900dA9(parent, LJFF().LJFF(), LJFF().LIZIZ());
    }

    @Override // X.InterfaceC1042970d8e
    public final void LIZ(RecyclerView.ViewHolder holder, int i) {
        ImageChallengeCommentModel imageChallengeCommentModel;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1043900dA9) {
            List<ICommentItem> data = LJFF().getAdapter().getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            ICommentItem iCommentItem = data.get(i);
            if (iCommentItem instanceof ImageChallengeCommentModel) {
                imageChallengeCommentModel = (ImageChallengeCommentModel) iCommentItem;
            } else {
                imageChallengeCommentModel = null;
            }
            C1043900dA9 c1043900dA9 = (C1043900dA9) holder;
            c1043900dA9.d = LJFF().LIZ();
            c1043900dA9.h2(imageChallengeCommentModel);
        }
    }
}
