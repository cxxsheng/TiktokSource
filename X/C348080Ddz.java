package X;

import Y.AObjectS147S0100000_7;
import Y.AObjectS68S0200000_7;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.data.ActionObserver;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.widget.IStatusView;
import com.bytedance.android.ec.core.widget.StatusView;
import com.bytedance.android.shopping.api.accessibility.AccessibilityDelegateCompatImpl;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Ddz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348080Ddz extends QFragmentPresenter {
    public SkuViewModel a;
    public C0DDC b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C348080Ddz(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [T, android.view.View] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        boolean z2;
        View viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        this.a = (SkuViewModel) getQContext().vmOfFragment(SkuViewModel.class);
        View view = getQuery().find(R.id.njk).view();
        if (view != null) {
            AccessibilityDelegateCompatImpl accessibilityDelegateCompatImpl = new AccessibilityDelegateCompatImpl(view, null, null, 6, null);
            accessibilityDelegateCompatImpl.b = "关闭";
            ViewCompat.setAccessibilityDelegate(view, accessibilityDelegateCompatImpl);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id.njk).view(), new View.OnClickListener() { // from class: com.bytedance.android.ec.common.impl.sku.presenter.SkuPanelGroupOptimizePresenter$initViews$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, SkuPanelGroupOptimizePresenter$initViews$2.class.getName());
                    LIZ(this, view2);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(com.bytedance.android.ec.common.impl.sku.presenter.SkuPanelGroupOptimizePresenter$initViews$2 r21, android.view.View r22) {
                /*
                    Method dump skipped, instructions count: 536
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.sku.presenter.SkuPanelGroupOptimizePresenter$initViews$2.LIZ(com.bytedance.android.ec.common.impl.sku.presenter.SkuPanelGroupOptimizePresenter$initViews$2, android.view.View):void");
            }
        });
        SkuViewModel skuViewModel = this.a;
        SkuViewModel skuViewModel2 = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        String detailUrl = skuViewModel.b.getDetailUrl();
        if (detailUrl != null && detailUrl.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            getQuery().find(R.id.njk).view().setVisibility(0);
            getQuery().find(R.id._3_x_res_0x7f0ac42c).view().setVisibility(8);
            View view2 = getQuery().find(R.id.i6__res_0x7f0a3ebb).view();
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams3.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams3);
            }
        } else if (ECExperiments.LJJIJLIJ() != 1 && ECExperiments.LJJIJLIJ() != 2) {
            getQuery().find(R.id.njk).view().setVisibility(0);
            getQuery().find(R.id._3_x_res_0x7f0ac42c).view().setVisibility(8);
            View view3 = getQuery().find(R.id.i6__res_0x7f0a3ebb).view();
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams2);
            }
        } else {
            getQuery().find(R.id.njk).view().setVisibility(8);
            getQuery().find(R.id._3_x_res_0x7f0ac42c).view().setVisibility(0);
            View view4 = getQuery().find(R.id.i6__res_0x7f0a3ebb).view();
            ViewGroup.LayoutParams layoutParams3 = view4.getLayoutParams();
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams);
            }
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        StatusView statusView = (StatusView) getQuery().find(R.id.zk__res_0x7f0aa6de).view();
        ?? Inflate = PluginResourcesKt.inflate(getQContext().context(), R.layout.__res_0x7f0d0d96, statusView, false);
        objectRef.element = Inflate;
        if (Inflate != 0 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Inflate, R.id._17__res_0x7f0ab721)) != null) {
            C321390Cc2.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null, null, new ALambdaS891S0100000_7(this, 25));
        }
        SkuViewModel skuViewModel3 = this.a;
        if (skuViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel3 = null;
        }
        String detailUrl2 = skuViewModel3.b.getDetailUrl();
        if (detailUrl2 != null && detailUrl2.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            viewInflate = PluginResourcesKt.inflate(getQContext().context(), R.layout.__res_0x7f0d34b3, statusView, false);
        } else if (ECExperiments.LJJIJLIJ() != 1 && ECExperiments.LJJIJLIJ() != 2) {
            viewInflate = PluginResourcesKt.inflate(getQContext().context(), R.layout.__res_0x7f0d34b3, statusView, false);
        } else {
            viewInflate = PluginResourcesKt.inflate(getQContext().context(), R.layout.__res_0x7f0d34b2, statusView, false);
        }
        IStatusView.DefaultImpls.setViews$default(statusView, viewInflate, null, (View) objectRef.element, false, 8, null);
        getQuery().find(R.id.psd).view().setVisibility(4);
        statusView.showLoading();
        SkuViewModel skuViewModel4 = this.a;
        if (skuViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel4 = null;
        }
        skuViewModel4.P0.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS68S0200000_7(this, objectRef, 0));
        SkuViewModel skuViewModel5 = this.a;
        if (skuViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel5 = null;
        }
        skuViewModel5.L0.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new ActionObserver(new ALambdaS891S0100000_7(this, 26)));
        SkuViewModel skuViewModel6 = this.a;
        if (skuViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel6 = null;
        }
        skuViewModel6.a.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 24));
        SkuViewModel skuViewModel7 = this.a;
        if (skuViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            skuViewModel2 = skuViewModel7;
        }
        skuViewModel2.a.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 31));
    }
}
