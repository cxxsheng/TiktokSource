package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.BaseFeedVideoAbstractPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ViV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C809520ViV extends BaseFeedVideoAbstractPresenter {
    public TextView A;
    public ImageView B;
    public ImageView C;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.BaseFeedVideoAbstractPresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJJJIL(view, qModel);
        getQuery().LJJ(new ALambdaS544S0200000_19(this, view, 70));
    }
}
