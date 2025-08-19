package X;

import Y.AObjectS142S0100000_2;
import Y.AObjectS144S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.shopping.anchorv3.matchpurchase.viewmodel.MatchPurchaseGroupViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DPa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342750DPa extends QFragmentPresenter {
    public MatchPurchaseGroupViewModel a;

    public final BtmItemBuilder LLJJL() {
        View view = getQuery().find(R.id.htu).view();
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b7324.c04535.d21086", Boolean.FALSE);
        btmItemBuilder.withView(view);
        return btmItemBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C342750DPa(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel = (MatchPurchaseGroupViewModel) getQContext().vmOfFragment(MatchPurchaseGroupViewModel.class);
        this.a = matchPurchaseGroupViewModel;
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel2 = null;
        if (matchPurchaseGroupViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            matchPurchaseGroupViewModel = null;
        }
        matchPurchaseGroupViewModel.e.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS144S0100000_4(this, 10), true);
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel3 = this.a;
        if (matchPurchaseGroupViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            matchPurchaseGroupViewModel2 = matchPurchaseGroupViewModel3;
        }
        matchPurchaseGroupViewModel2.f.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS142S0100000_2(this, 61), true);
    }
}
