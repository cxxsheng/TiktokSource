package X;

import Y.ACListenerS20S0200000_7;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.shopping.buynow.components.SkeletonMode;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import com.bytedance.android.shopping.buynow.widgets.BuyNowErrorView;
import com.bytedance.android.shopping.buynow.widgets.BuyNowLoadingView;
import com.bytedance.android.shopping.buynow.widgets.BuyNowTouchMaskView;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dkx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352400Dkx {
    public final BuyNowViewModel LIZ;
    public final View LIZIZ;
    public final BuyNowLoadingView LIZJ;
    public final View LIZLLL;
    public final BuyNowErrorView LJ;
    public final View LJFF;
    public final BuyNowTouchMaskView LJI;

    public final void LIZJ() {
        this.LIZ.o = false;
        this.LIZIZ.setVisibility(8);
        View view = this.LIZLLL;
        if (view != null) {
            view.setVisibility(8);
        }
        this.LJI.setVisibility(8);
        this.LIZJ.E1();
        this.LJFF.setVisibility(8);
        this.LJ.setVisibility(8);
    }

    public final void LIZIZ(C352520Dl9 config) {
        boolean z;
        boolean z2;
        boolean z3;
        SkeletonMode skeletonMode;
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ.o = true;
        C0DU9.LJII(this.LIZIZ, config.LIZJ);
        View view = this.LIZLLL;
        if (view != null) {
            if (config.LIZ && (skeletonMode = config.LIZIZ) != SkeletonMode.ONLY_PAY && skeletonMode != SkeletonMode.CONTINUE_PAY) {
                z3 = true;
            } else {
                z3 = false;
            }
            C0DU9.LJII(view, z3);
        }
        C358600Dux c358600Dux = config.LJFF;
        if (c358600Dux == null) {
            z = config.LIZLLL;
        } else if (config.LIZLLL && this.LIZ.d.LJIIZILJ(c358600Dux)) {
            z = true;
        } else {
            z = false;
        }
        C0DU9.LJII(this.LJI, z);
        C358600Dux c358600Dux2 = config.LJFF;
        if (c358600Dux2 == null) {
            z2 = config.LJ;
        } else if (config.LJ && this.LIZ.d.LJIIZILJ(c358600Dux2)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (config.LIZ) {
            this.LIZJ.D1(true, z2, config.LIZIZ);
        } else if (z2) {
            this.LIZJ.D1(false, true, config.LIZIZ);
        } else {
            this.LIZJ.E1();
        }
        if (this.LIZ.a.LIZ() && config.LIZ) {
            this.LJFF.setVisibility(0);
        } else {
            this.LJFF.setVisibility(8);
        }
        this.LJ.setVisibility(8);
    }

    public final void LIZ(C352500Dl7 errorForm, C352520Dl9 config) {
        Intrinsics.checkNotNullParameter(errorForm, "errorForm");
        Intrinsics.checkNotNullParameter(config, "config");
        C0DU9.LJII(this.LIZIZ, config.LIZJ);
        View view = this.LIZLLL;
        if (view != null) {
            view.setVisibility(8);
        }
        this.LJI.setVisibility(8);
        this.LIZJ.E1();
        if (this.LIZ.a.LIZIZ() || this.LIZ.a.LIZ()) {
            this.LJFF.setVisibility(0);
        }
        BuyNowErrorView buyNowErrorView = this.LJ;
        buyNowErrorView.getClass();
        ImageHelper.LJ((GenericDraweeView) buyNowErrorView.LIZ(R.id.f3a), errorForm.LJ(), new C1886380z4z("ec_buy_now", "buy_now_error_icon"), -1, -1, 96);
        String strLJFF = errorForm.LJFF();
        if (strLJFF != null && strLJFF.length() != 0) {
            ((TextView) buyNowErrorView.LIZ(R.id.hv5)).setText(errorForm.LJFF());
            C0DU9.LJII(buyNowErrorView.LIZ(R.id.hv5), true);
        }
        String strLIZLLL = errorForm.LIZLLL();
        if (strLIZLLL != null && strLIZLLL.length() != 0) {
            ((TextView) buyNowErrorView.LIZ(R.id.hv2)).setText(errorForm.LIZLLL());
            C0DU9.LJII(buyNowErrorView.LIZ(R.id.hv2), true);
        }
        ((TextView) buyNowErrorView.LIZ(R.id.hve)).setText(errorForm.LIZIZ());
        View viewLIZ = buyNowErrorView.LIZ(R.id.hve);
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS20S0200000_7(errorForm, buyNowErrorView, 13));
        }
        buyNowErrorView.setVisibility(0);
        C353740Dn7 c353740Dn7 = this.LIZ.c;
        if (c353740Dn7 != null) {
            c353740Dn7.LIZ("buynow_error_monitor", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "error_page_show")));
        }
    }

    public C352400Dkx(BuyNowViewModel viewModel, View navigationBar, BuyNowLoadingView loadingView, SimpleDraweeView simpleDraweeView, BuyNowErrorView errorView, View errorCloseIcon, BuyNowTouchMaskView maskView) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(navigationBar, "navigationBar");
        Intrinsics.checkNotNullParameter(loadingView, "loadingView");
        Intrinsics.checkNotNullParameter(errorView, "errorView");
        Intrinsics.checkNotNullParameter(errorCloseIcon, "errorCloseIcon");
        Intrinsics.checkNotNullParameter(maskView, "maskView");
        this.LIZ = viewModel;
        this.LIZIZ = navigationBar;
        this.LIZJ = loadingView;
        this.LIZLLL = simpleDraweeView;
        this.LJ = errorView;
        this.LJFF = errorCloseIcon;
        this.LJI = maskView;
        maskView.setMaskOnClick(viewModel);
    }
}
