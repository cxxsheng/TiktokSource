package X;

import Y.ACListenerS42S0100000_4;
import Y.AObjectS147S0100000_7;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.core.data.ActionObserver;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.widget.IStatusView;
import com.bytedance.android.ec.core.widget.StatusView;
import com.bytedance.android.shopping.api.accessibility.AccessibilityDelegateCompatImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0De0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348090De0 extends QFragmentPresenter {
    public SkuViewModel a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C348090De0(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.a = (SkuViewModel) getQContext().vmOfFragment(SkuViewModel.class);
        View view = getQuery().find(R.id.njk).view();
        if (view != null) {
            AccessibilityDelegateCompatImpl accessibilityDelegateCompatImpl = new AccessibilityDelegateCompatImpl(view, null, null, 6, null);
            accessibilityDelegateCompatImpl.b = "关闭";
            ViewCompat.setAccessibilityDelegate(view, accessibilityDelegateCompatImpl);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id.njk).view(), new ACListenerS42S0100000_4(this, 15));
        SkuViewModel skuViewModel = this.a;
        SkuViewModel skuViewModel2 = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        skuViewModel.L0.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new ActionObserver(new ALambdaS888S0100000_4(this, 9)));
        SkuViewModel skuViewModel3 = this.a;
        if (skuViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel3 = null;
        }
        skuViewModel3.a.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 41));
        StatusView statusView = (StatusView) getQuery().find(R.id.zk__res_0x7f0aa6de).view();
        View viewInflate = PluginResourcesKt.inflate(getQContext().context(), R.layout.__res_0x7f0d34a6, statusView, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2_1_res_0x7f0abe31), new ACListenerS42S0100000_4(this, 14));
        ImageView imageView = new ImageView(statusView.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.LayoutParams(-1, -1));
        imageView.setBackgroundResource(R.drawable.__res_0x7f085b24);
        IStatusView.DefaultImpls.setViews$default(statusView, imageView, null, viewInflate, false, 8, null);
        SkuViewModel skuViewModel4 = this.a;
        if (skuViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel4 = null;
        }
        skuViewModel4.P0.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 38));
        SkuViewModel skuViewModel5 = this.a;
        if (skuViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel5 = null;
        }
        if (C348100De1.LIZ(skuViewModel5)) {
            SkuViewModel skuViewModel6 = this.a;
            if (skuViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                skuViewModel2 = skuViewModel6;
            }
            skuViewModel2.P0.observe(getQContext().lifecycleOwner(), new AObjectS147S0100000_7(this, 46));
        }
    }
}
