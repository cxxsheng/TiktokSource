package com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view;

import X.C1478810oTc;
import X.C2359291HGy;
import X.C301680BlL;
import X.InterfaceC301470Bl0;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class StateScan implements IMirrorState {
    public final InterfaceC301470Bl0 LIZ;
    public final View LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public boolean LJFF;
    public HybridCard LJI;

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final int getType() {
        return 0;
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final void LIZ() {
        HybridCard hybridCard = this.LJI;
        if (hybridCard != null) {
            hybridCard.release();
        }
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final void hide() {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((View) value).setVisibility(8);
        Object value2 = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((View) value2).setVisibility(0);
        Object value3 = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        ((View) value3).setVisibility(0);
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final void show() {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((View) value).setVisibility(0);
        Object value2 = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((View) value2).setVisibility(8);
        Object value3 = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        ((View) value3).setVisibility(8);
        if (!this.LJFF) {
            if (!NetworkUtils.isNetworkAvailable(this.LIZ.getContext())) {
                C1478810oTc.LIZ(this.LIZ.getContext(), R.string.__res_0x7f11947e);
            } else {
                this.LJFF = true;
                Activity activity = this.LIZ.getActivity();
                if (activity != null) {
                    final LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ, R.id.loading_view);
                    final FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ, R.id.z4__res_0x7f0aaa03);
                    liveDoubleColorBallAnimationView.setVisibility(0);
                    liveDoubleColorBallAnimationView.startAnimate();
                    HybridCard hybridCard = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).getHybridCard(activity, AnnieHelper.createH5SchemeByUrl(C301680BlL.LIZ.getValue().LIZIZ()), new CommonLifecycle() { // from class: X.06kx
                        @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                        public final void onLoadSuccess(View view) {
                            super.onLoadSuccess(view);
                            liveDoubleColorBallAnimationView.stopAnimate();
                            liveDoubleColorBallAnimationView.setVisibility(8);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                            frameLayout.addView(view);
                        }
                    });
                    if (hybridCard != null) {
                        View hybridView = hybridCard.getHybridView();
                        if (hybridView instanceof WebView) {
                            WebView webView = (WebView) hybridView;
                            webView.setLayerType(1, null);
                            webView.setBackgroundColor(0);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(webView, new ViewGroup.LayoutParams(-1, -1));
                        }
                    } else {
                        hybridCard = null;
                    }
                    this.LJI = hybridCard;
                }
            }
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_wireless_cast_screen_scan_code_show");
    }

    public StateScan(InterfaceC301470Bl0 mirrorHost, View containerView) {
        Intrinsics.checkNotNullParameter(mirrorHost, "mirrorHost");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LIZ = mirrorHost;
        this.LIZIZ = containerView;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 47));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 48));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 49));
    }
}
