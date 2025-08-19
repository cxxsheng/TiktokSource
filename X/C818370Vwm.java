package X;

import Y.AObserverS249S0100000_19;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vwm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818370Vwm extends FeedKtAsyncPresenter {
    public Aweme q;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        getQuery().LJIIJ(R.id.g_8_res_0x7f0a3349).LJIIL();
        getQuery().LJIIJ(R.id.g_8_res_0x7f0a3349).LJFF(null);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        feedItemFragmentVM.r.observe(fragment, new AObserverS249S0100000_19(this, 11));
        feedItemFragmentVM.A4.observe(fragment, new AObserverS249S0100000_19(this, 12));
        feedItemFragmentVM.p.observe(fragment, new AObserverS249S0100000_19(this, 13));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009a  */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJIL(final android.view.View r18, com.ss.android.ugc.aweme.kiwi.model.QModel r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C818370Vwm.LJJJIL(android.view.View, com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
