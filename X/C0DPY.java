package X;

import Y.AObjectS147S0100000_7;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.shopping.anchorv3.matchpurchase.viewmodel.MatchPurchaseGroupViewModel;
import com.bytedance.android.shopping.widget.buybutton.ShoppingPurchaseButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DPY, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DPY extends QFragmentPresenter {
    public MatchPurchaseGroupViewModel a;
    public ShoppingPurchaseButton b;
    public Boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DPY(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.a = (MatchPurchaseGroupViewModel) getQContext().vmOfFragment(MatchPurchaseGroupViewModel.class);
        ShoppingPurchaseButton shoppingPurchaseButton = (ShoppingPurchaseButton) getQuery().find(R.id.qkt).view();
        this.b = shoppingPurchaseButton;
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel = null;
        if (shoppingPurchaseButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purchaseButton");
            shoppingPurchaseButton = null;
        }
        C0DPP c0dpp = new C0DPP() { // from class: X.0DPX
            @Override // X.C0DPP
            public final void LIZ() {
            }

            @Override // X.C0DPP
            public final void LIZIZ() {
            }

            @Override // X.C0DPP
            public final void LIZJ() {
            }

            @Override // X.C0DPP
            public final boolean LIZLLL() {
                MatchPurchaseGroupViewModel matchPurchaseGroupViewModel2 = this.LIZ.a;
                if (matchPurchaseGroupViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    matchPurchaseGroupViewModel2 = null;
                }
                return matchPurchaseGroupViewModel2.al1();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:52:0x00d9  */
            /* JADX WARN: Type inference failed for: r0v26, types: [X.0DPe] */
            @Override // X.C0DPP
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJ(boolean r12) {
                /*
                    Method dump skipped, instructions count: 245
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0DPX.LJ(boolean):void");
            }
        };
        shoppingPurchaseButton.getClass();
        C0DPK c0dpk = shoppingPurchaseButton.f;
        c0dpk.getClass();
        c0dpk.c = c0dpp;
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel2 = this.a;
        if (matchPurchaseGroupViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            matchPurchaseGroupViewModel2 = null;
        }
        matchPurchaseGroupViewModel2.h.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 87), true);
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel3 = this.a;
        if (matchPurchaseGroupViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            matchPurchaseGroupViewModel = matchPurchaseGroupViewModel3;
        }
        matchPurchaseGroupViewModel.i.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 88));
    }
}
