package X;

import Y.ACListenerS51S0100000_14;
import Y.AObjectS141S0100000_1;
import Y.AObjectS152S0100000_14;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.shopping.store.aggregate.AggregatePageTypes;
import com.bytedance.android.shopping.store.aggregate.ShopAggregatePageFragment;
import com.bytedance.android.shopping.store.aggregate.ShopAggregateParam;
import com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0NVE, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NVE extends QPresenter implements ByteXGenericLifecycleObserver {
    public ShopAggregatePageFragment a;
    public C0NVD b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        String str;
        this.b = (C0NVD) ECQuickUtilKt.vmOfActivitySafe(getQContext(), C0NVD.class);
        View view = getQuery().find(R.id.status_bar).view();
        View view2 = getQuery().find(R.id._9k_res_0x7f0a05e3).view();
        view.getLayoutParams().height = StatusBarUtils.getStatusBarHeight(view.getContext());
        view2.getLayoutParams().height = StatusBarUtils.getStatusBarHeight(view.getContext()) + DimensUtilKt.dp2Px(getQContext().context(), 44.0f);
        C0NVD c0nvd = this.b;
        if (c0nvd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0nvd = null;
        }
        ShopAggregateParam storeParam = c0nvd.Yk1();
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        ShopAggregatePageFragment shopAggregatePageFragment = new ShopAggregatePageFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("store_param", storeParam);
        shopAggregatePageFragment.setArguments(bundle);
        this.a = shopAggregatePageFragment;
        QContext qContext = getQContext();
        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
        if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
            fragmentActivityFindFragmentActivity = qContext.activity();
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentActivityFindFragmentActivity.getSupportFragmentManager().beginTransaction();
        ShopAggregatePageFragment shopAggregatePageFragment2 = this.a;
        Intrinsics.checkNotNull(shopAggregatePageFragment2);
        fragmentTransactionBeginTransaction.replace(R.id.y8o, shopAggregatePageFragment2);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        C0NVD c0nvd2 = this.b;
        if (c0nvd2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0nvd2 = null;
        }
        c0nvd2.b.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 27));
        final TextView textView = (TextView) getQuery().find(R.id._20m_res_0x7f0abc3d).view();
        C0NVD c0nvd3 = this.b;
        if (c0nvd3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0nvd3 = null;
        }
        textView.setText(c0nvd3.Yk1().getStoreUIParam().getMaterialTitle());
        TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0NOF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ShopAggregatePageProductViewModel shopAggregatePageProductViewModel;
                C602430NdG<String> c602430NdG;
                ShopAggregatePageFragment shopAggregatePageFragment3 = this.a.a;
                if (shopAggregatePageFragment3 != null && (shopAggregatePageProductViewModel = (ShopAggregatePageProductViewModel) shopAggregatePageFragment3.c.getValue()) != null && (c602430NdG = shopAggregatePageProductViewModel.h) != null) {
                    c602430NdG.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(this.a.getQContext()), new AObjectS141S0100000_1(textView, 5), false);
                }
            }
        });
        C0NVD c0nvd4 = this.b;
        if (c0nvd4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0nvd4 = null;
        }
        if (Intrinsics.areEqual(c0nvd4.Yk1().getPageType(), AggregatePageTypes.CLASSIFICATION.getType())) {
            View view3 = getQuery().find(R.id.y8p).view();
            view3.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS51S0100000_14(this, 18));
        }
        C0NVD c0nvd5 = this.b;
        if (c0nvd5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0nvd5 = null;
        }
        if (c0nvd5.Yk1().isPreview()) {
            View view4 = getQuery().find(R.id.y8q).view();
            view4.setVisibility(0);
            view4.setBackgroundDrawable(new C0OCV(getQContext().context(), ResUtilKt.getString(R.string.__res_0x7f11833f)));
        }
        C0NVF c0nvf = new C0NVF();
        C0NVD c0nvd6 = this.b;
        if (c0nvd6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0nvd6 = null;
        }
        c0nvf.d = c0nvd6.Yk1().getStoreAccountParam().getUserId();
        C0NVD c0nvd7 = this.b;
        if (c0nvd7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0nvd7 = null;
        }
        c0nvf.e = c0nvd7.Yk1().getEntranceLocation();
        C0NVD c0nvd8 = this.b;
        if (c0nvd8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0nvd8 = null;
        }
        c0nvf.a = c0nvd8.Yk1().getEnterFrom();
        c0nvf.f = "store_page";
        c0nvf.b = "store_page";
        c0nvf.c = "product_list";
        c0nvf.g = "featured";
        C0NVD c0nvd9 = this.b;
        if (c0nvd9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0nvd9 = null;
        }
        c0nvf.h = c0nvd9.Yk1().getTempId();
        C0NVD c0nvd10 = this.b;
        if (c0nvd10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0nvd10 = null;
        }
        c0nvf.i = c0nvd10.Yk1().getProductBasicRequestParam().getMaterialId();
        C0NVD c0nvd11 = this.b;
        if (c0nvd11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0nvd11 = null;
        }
        if (c0nvd11.Yk1().isPreview()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c0nvf.j = str;
        c0nvf.post(null, null);
    }
}
