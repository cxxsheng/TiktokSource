package X;

import android.view.View;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VEU, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VEU extends FeedKtAsyncPresenter {
    public final ILargeFontModeService q = LargeFontModeService.LIZ();

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.q.isLargeFontMode() && (frameLayout = (FrameLayout) getQuery().LJIIJ(R.id.dxa).LJJIJL()) != null) {
            getQuery().LJJ(new ALambdaS544S0200000_19(frameLayout, this, 58));
        }
    }
}
