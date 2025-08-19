package X;

import Y.AObjectS147S0100000_7;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.shopping.api.accessibility.AccessibilityDelegateCompatImpl;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Def, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class ViewOnClickListenerC348500Def extends QFragmentPresenter implements View.OnClickListener {
    public SkuViewModel a;

    public final void LLJL() {
        long jIl1;
        int i;
        int i2;
        SkuViewModel skuViewModel = this.a;
        SkuViewModel skuViewModel2 = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        long jIl12 = skuViewModel.il1();
        SkuViewModel skuViewModel3 = this.a;
        if (skuViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel3 = null;
        }
        if (jIl12 < skuViewModel3.ml1()) {
            SkuViewModel skuViewModel4 = this.a;
            if (skuViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel4 = null;
            }
            jIl1 = skuViewModel4.ml1();
        } else {
            SkuViewModel skuViewModel5 = this.a;
            if (skuViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel5 = null;
            }
            long jIl13 = skuViewModel5.il1();
            SkuViewModel skuViewModel6 = this.a;
            if (skuViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel6 = null;
            }
            if (jIl13 > skuViewModel6.sl1()) {
                SkuViewModel skuViewModel7 = this.a;
                if (skuViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel7 = null;
                }
                long jMl1 = skuViewModel7.ml1();
                SkuViewModel skuViewModel8 = this.a;
                if (skuViewModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel8 = null;
                }
                jIl1 = RangesKt___RangesKt.coerceAtLeast(jMl1, skuViewModel8.sl1());
            } else {
                SkuViewModel skuViewModel9 = this.a;
                if (skuViewModel9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel9 = null;
                }
                jIl1 = skuViewModel9.il1();
            }
        }
        getQuery().find(R.id.njw).view().setVisibility(0);
        getQuery().find(R.id.njx).view().setVisibility(0);
        ((TextView) getQuery().find(R.id._2_2_res_0x7f0abe32).view()).setText(String.valueOf(jIl1));
        ImageView imageView = (ImageView) getQuery().find(R.id.njw).view();
        SkuViewModel skuViewModel10 = this.a;
        if (skuViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel10 = null;
        }
        if (jIl1 <= skuViewModel10.ml1()) {
            i = R.drawable.__res_0x7f085b85;
        } else {
            i = R.drawable.__res_0x7f085b84;
        }
        imageView.setImageResource(i);
        ImageView imageView2 = (ImageView) getQuery().find(R.id.njx).view();
        SkuViewModel skuViewModel11 = this.a;
        if (skuViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel11 = null;
        }
        if (jIl1 >= skuViewModel11.sl1()) {
            i2 = R.drawable.__res_0x7f085b87;
        } else {
            i2 = R.drawable.__res_0x7f085b86;
        }
        imageView2.setImageResource(i2);
        SkuViewModel skuViewModel12 = this.a;
        if (skuViewModel12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel12 = null;
        }
        if (jIl1 != skuViewModel12.il1()) {
            SkuViewModel skuViewModel13 = this.a;
            if (skuViewModel13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel13 = null;
            }
            skuViewModel13.w4 = true;
            SkuViewModel skuViewModel14 = this.a;
            if (skuViewModel14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                skuViewModel2 = skuViewModel14;
            }
            skuViewModel2.q.setValue(Long.valueOf(jIl1));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC348500Def(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJJL(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC348500Def.class.getName());
            LLJJL(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.a = (SkuViewModel) getQContext().vmOfFragment(SkuViewModel.class);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id.njx).view(), this);
        View view = getQuery().find(R.id.njx).view();
        if (view != null) {
            AccessibilityDelegateCompatImpl accessibilityDelegateCompatImpl = new AccessibilityDelegateCompatImpl(view, null, null, 6, null);
            accessibilityDelegateCompatImpl.setDescription(PluginResourcesKt.pluginResources(getQContext().context()).getString(R.string.__res_0x7f112894));
            ViewCompat.setAccessibilityDelegate(view, accessibilityDelegateCompatImpl);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id.njw).view(), this);
        View view2 = getQuery().find(R.id.njw).view();
        if (view2 != null) {
            AccessibilityDelegateCompatImpl accessibilityDelegateCompatImpl2 = new AccessibilityDelegateCompatImpl(view2, null, null, 6, null);
            accessibilityDelegateCompatImpl2.setDescription(PluginResourcesKt.pluginResources(getQContext().context()).getString(R.string.__res_0x7f11287c));
            ViewCompat.setAccessibilityDelegate(view2, accessibilityDelegateCompatImpl2);
        }
        SkuViewModel skuViewModel = this.a;
        SkuViewModel skuViewModel2 = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        skuViewModel.q.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 75));
        SkuViewModel skuViewModel3 = this.a;
        if (skuViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel3 = null;
        }
        skuViewModel3.r.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 78));
        SkuViewModel skuViewModel4 = this.a;
        if (skuViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel4 = null;
        }
        skuViewModel4.s.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 9));
        SkuViewModel skuViewModel5 = this.a;
        if (skuViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel5 = null;
        }
        skuViewModel5.f5294t.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 11));
        SkuViewModel skuViewModel6 = this.a;
        if (skuViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            skuViewModel2 = skuViewModel6;
        }
        skuViewModel2.u.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 13));
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LLJJL(X.ViewOnClickListenerC348500Def r25, android.view.View r26) {
        /*
            Method dump skipped, instructions count: 776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC348500Def.LLJJL(X.0Def, android.view.View):void");
    }
}
