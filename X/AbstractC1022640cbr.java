package X;

import X.AbstractC1023460cdB;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.mvp.TetrisBaseListModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cbr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1022640cbr<T extends AbstractC1023460cdB<Aweme, FeedItemList>> extends TetrisBaseListModel<AbstractC1020580cYX, FeedItemList, Aweme, T> {
    public abstract void LJJIJIL(C1022650cbs c1022650cbs);

    public abstract boolean LJJIJL();

    public abstract C083V LJJIZ(DeleteParams deleteParams);

    public abstract int LJJJ();

    public abstract int LJJJIL();

    public abstract FeedItemList LJJJJ();

    public abstract List<Aweme> LJJJJI(Aweme aweme);

    public abstract int LJJJJIZL();

    public abstract void LJJJJJ(InsertParam<Aweme> insertParam, boolean z);

    public InsertResult LJJJJJL(InsertParam<Aweme> param, boolean z) {
        Intrinsics.checkNotNullParameter(param, "param");
        return null;
    }

    public abstract void LJJJJL(boolean z);
}
