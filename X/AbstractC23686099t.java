package X;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.099t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public abstract class AbstractC23686099t extends QPresenter {
    public LandscapeFeedItem a;

    public void T(LandscapeFeedItem model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        if (qModel instanceof LandscapeFeedItem) {
            LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) qModel;
            this.a = landscapeFeedItem;
            T(landscapeFeedItem);
        }
    }
}
