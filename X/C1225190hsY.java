package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hsY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1225190hsY extends FeedKtAsyncPresenter {
    public DetailPagePanelParams q;
    public FeedItemFragmentVM r;

    public boolean LJJJLIIL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public void LJJJJ() {
        if (LJJJLIIL()) {
            EventBusWrapper.unregister(this);
        }
    }

    public final Fragment LJJJJLL() {
        DetailPagePanelParams detailPagePanelParams = this.q;
        if (detailPagePanelParams != null) {
            return detailPagePanelParams.a;
        }
        return null;
    }

    public final DetailPagePanelViewModel LJJJJZ() {
        DetailPagePanelParams detailPagePanelParams = this.q;
        if (detailPagePanelParams != null) {
            return detailPagePanelParams.LLIIJI();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final QModel LJJIIJZLJL(QModel qModel) {
        if (!(qModel instanceof DetailPagePanelParams)) {
            return null;
        }
        return qModel;
    }

    public final <V extends View> V LJJJJLI(int i) {
        if (!isQContextInitialized()) {
            return null;
        }
        return (V) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), i);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public void LJJJJJL(QModel qModel) {
        DetailPagePanelParams detailPagePanelParams;
        C1025120cfr c1025120cfr;
        if (qModel instanceof DetailPagePanelParams) {
            detailPagePanelParams = (DetailPagePanelParams) qModel;
        } else {
            detailPagePanelParams = null;
        }
        this.q = detailPagePanelParams;
        getQContext().setFragment(LJJJJLL());
        DetailPagePanelParams detailPagePanelParams2 = this.q;
        if (detailPagePanelParams2 != null && (c1025120cfr = detailPagePanelParams2.feedItemFragment) != null) {
            this.r = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustBind(QModel qModel, QUIManager qUIManager) {
        DetailPagePanelParams detailPagePanelParams;
        super.mustBind(qModel, qUIManager);
        if (qModel instanceof DetailPagePanelParams) {
            detailPagePanelParams = (DetailPagePanelParams) qModel;
        } else {
            detailPagePanelParams = null;
        }
        this.q = detailPagePanelParams;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public void LJJJIL(View view, QModel qModel) {
        DetailPagePanelParams detailPagePanelParams;
        Intrinsics.checkNotNullParameter(view, "view");
        if (qModel instanceof DetailPagePanelParams) {
            detailPagePanelParams = (DetailPagePanelParams) qModel;
        } else {
            detailPagePanelParams = null;
        }
        this.q = detailPagePanelParams;
        if (LJJJLIIL()) {
            EventBusWrapper.register(this);
        }
    }
}
