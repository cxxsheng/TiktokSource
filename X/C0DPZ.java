package X;

import Y.AObjectS147S0100000_7;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.shopping.anchorv3.detail.utils.Device;
import com.bytedance.android.shopping.anchorv3.matchpurchase.MatchPurchaseHelper;
import com.bytedance.android.shopping.anchorv3.matchpurchase.module.HeaderPictureModule;
import com.bytedance.android.shopping.anchorv3.matchpurchase.viewmodel.MatchPurchaseGroupViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DPZ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DPZ extends QFragmentPresenter {
    public MatchPurchaseGroupViewModel a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DPZ(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        LinearLayout.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel = (MatchPurchaseGroupViewModel) getQContext().vmOfFragment(MatchPurchaseGroupViewModel.class);
        this.a = matchPurchaseGroupViewModel;
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel2 = null;
        if (matchPurchaseGroupViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            matchPurchaseGroupViewModel = null;
        }
        if (matchPurchaseGroupViewModel.isFullScreen()) {
            View view = getQuery().find(R.id.i2a).view();
            Device.LIZ.getClass();
            if (Device.LIZ()) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams2.bottomMargin = C357840Dtj.LIZIZ(12);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams2);
                }
            }
        } else {
            getQContext().getUiManager().setVisibility(HeaderPictureModule.class, 8);
            getQuery().find(R.id.i2c).gone();
            View view2 = getQuery().find(R.id.i2a).view();
            ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
            if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams3) != null) {
                layoutParams.height = 0;
                layoutParams.weight = 1.0f;
                layoutParams.topMargin = C357840Dtj.LIZIZ(16);
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
        MatchPurchaseHelper.LIZ.getClass();
        if (MatchPurchaseHelper.LIZ()) {
            View view3 = getQuery().find(R.id.qku).view();
            ViewGroup.LayoutParams layoutParams4 = view3.getLayoutParams();
            if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                marginLayoutParams.leftMargin = 0;
                marginLayoutParams.rightMargin = 0;
                marginLayoutParams.setMarginStart(0);
                marginLayoutParams.setMarginEnd(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams);
            }
        }
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel3 = this.a;
        if (matchPurchaseGroupViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            matchPurchaseGroupViewModel3 = null;
        }
        matchPurchaseGroupViewModel3.f7030m.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 83));
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel4 = this.a;
        if (matchPurchaseGroupViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            matchPurchaseGroupViewModel4 = null;
        }
        matchPurchaseGroupViewModel4.o.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 84), true);
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel5 = this.a;
        if (matchPurchaseGroupViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            matchPurchaseGroupViewModel2 = matchPurchaseGroupViewModel5;
        }
        matchPurchaseGroupViewModel2.p.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 85));
    }
}
