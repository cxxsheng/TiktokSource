package X;

import Y.ACListenerS44S0100000_7;
import Y.AObjectS147S0100000_7;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.shopping.anchorv3.matchpurchase.MatchPurchaseHelper;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.MatchPurchaseParams;
import com.bytedance.android.shopping.anchorv3.matchpurchase.viewmodel.MatchPurchaseGroupViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DPq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342910DPq extends QFragmentPresenter {
    public MatchPurchaseGroupViewModel a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C342910DPq(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        MatchPurchaseParams matchPurchaseParams;
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel = (MatchPurchaseGroupViewModel) getQContext().vmOfFragment(MatchPurchaseGroupViewModel.class);
        this.a = matchPurchaseGroupViewModel;
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel2 = null;
        if (matchPurchaseGroupViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            matchPurchaseGroupViewModel = null;
        }
        if (qModel instanceof MatchPurchaseParams) {
            matchPurchaseParams = (MatchPurchaseParams) qModel;
        } else {
            matchPurchaseParams = null;
        }
        matchPurchaseGroupViewModel.cl1(matchPurchaseParams);
        MatchPurchaseHelper.LIZ.getClass();
        if (MatchPurchaseHelper.LIZ()) {
            getQuery().find(R.id.qkx).gone();
            getQuery().find(R.id.qkz).visible();
            getQuery().find(R.id.qkv).clickListener(new ACListenerS44S0100000_7(this, 13));
        }
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel3 = this.a;
        if (matchPurchaseGroupViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            matchPurchaseGroupViewModel2 = matchPurchaseGroupViewModel3;
        }
        matchPurchaseGroupViewModel2.f7031t.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 86));
    }
}
