package com.bytedance.android.live.profit.fansclub.widget.entrance.mviview;

import X.AbstractC21084817Wh;
import X.AbstractC21106817bz;
import X.C1621630sBy;
import X.C1687206cN;
import X.C17ZC;
import X.C17ZI;
import X.C21108817cJ;
import X.C21108917cK;
import X.C917580ZsP;
import Y.ACListenerS43S0100000_6;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.commonui.LIVE_ENABLE_PERFORM_ACCESSIBILITY_LOG;
import com.bytedance.android.live.commonui.LIVE_LANDSCAPE_OPT_CONFIG_V2;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profit.fansclub.widget.entrance.data.EntranceDataSource;
import com.bytedance.android.live.revenue.common.FitTextView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class FollowMVIView extends AbstractC21106817bz<C17ZI, C17ZC, AbstractC21084817Wh> {
    public final Context LJII;
    public final ViewGroup LJIIIIZZ;
    public final boolean LJIIIZ;
    public final CompositeDisposable LJIIJ;
    public ObjectAnimator LJIIJJI;
    public final View LJIIL;
    public final RelativeLayout LJIILIIL;
    public final FitTextView LJIILJJIL;
    public final ProgressBar LJIILL;
    public final HSImageView LJIILLIIL;
    public final int LJIIZILJ;
    public final String LJIJ;

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        this.LJIIJ.clear();
        LJIILL();
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        View view;
        View view2 = this.LJIIL;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS43S0100000_6(this, 215));
        }
        if (LIVE_ENABLE_PERFORM_ACCESSIBILITY_LOG.INSTANCE.getValue().booleanValue() && (view = this.LJIIL) != null) {
            ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.17Wx
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final boolean performAccessibilityAction(View host, int i, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    if (!LiveAccessibilityHelper.LJIIIZ(this.a.LJII)) {
                        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
                        if (entranceDataSourceLIZ == null) {
                            return super.performAccessibilityAction(host, i, bundle);
                        }
                        String strLIZIZ = entranceDataSourceLIZ.LIZIZ();
                        String strValueOf = String.valueOf(entranceDataSourceLIZ.LJIIIIZZ());
                        String currentUserId = entranceDataSourceLIZ.LJIIIZ().getCurrentUserId();
                        C929660aBt c929660aBtLIZ = C929670aBu.LIZ("followView", this.a.LJIJ);
                        c929660aBtLIZ.LJ = "webcast_client_community";
                        c929660aBtLIZ.LJIIIZ = 0;
                        c929660aBtLIZ.LJIIJ = "followView";
                        c929660aBtLIZ.LJI = strValueOf;
                        c929660aBtLIZ.LJIIIIZZ = currentUserId;
                        c929660aBtLIZ.LJII = strLIZIZ;
                        C914880Zo3.LIZIZ(c929660aBtLIZ.LIZ(), null);
                    }
                    return super.performAccessibilityAction(host, i, bundle);
                }
            });
        }
    }

    public final void LJIILL() {
        ObjectAnimator objectAnimator;
        HSImageView hSImageView = this.LJIILLIIL;
        if (hSImageView != null) {
            C917580ZsP.LIZ(hSImageView);
        }
        ObjectAnimator objectAnimator2 = this.LJIIJJI;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = this.LJIIJJI) != null) {
            objectAnimator.cancel();
        }
        RelativeLayout relativeLayout = this.LJIILIIL;
        if (relativeLayout != null) {
            relativeLayout.setAlpha(1.0f);
        }
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<C17ZI> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(2);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    public static void LJIILLIIL(int i, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (int) C1621630sBy.LIZIZ(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0220  */
    @Override // com.bytedance.android.anya.BaseMVIView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C21111217ch r11, com.bytedance.android.anya.MVIState r12) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profit.fansclub.widget.entrance.mviview.FollowMVIView.LIZIZ(X.17ch, com.bytedance.android.anya.MVIState):void");
    }

    public FollowMVIView(Context context, ViewGroup containerView, boolean z) {
        int i;
        RelativeLayout relativeLayout;
        FitTextView fitTextView;
        ProgressBar progressBar;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LJII = context;
        this.LJIIIIZZ = containerView;
        this.LJIIIZ = z;
        this.LJIIJ = new CompositeDisposable();
        this.LJIIZILJ = C1687206cN.LIZ.getValue().LIZ();
        this.LJIJ = "live_perform_accessibility_action";
        if (LIVE_LANDSCAPE_OPT_CONFIG_V2.INSTANCE.getValue().LIZJ() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.jck) != null) {
            this.LJIIL = containerView;
        } else {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            if (z) {
                i = R.layout.__res_0x7f0d41cf;
            } else {
                i = R.layout.__res_0x7f0d41ce;
            }
            this.LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, containerView, true);
        }
        View view = this.LJIIL;
        if (view != null) {
            relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jck);
        } else {
            relativeLayout = null;
        }
        this.LJIILIIL = relativeLayout;
        View view2 = this.LJIIL;
        if (view2 != null) {
            fitTextView = (FitTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jel);
        } else {
            fitTextView = null;
        }
        this.LJIILJJIL = fitTextView;
        View view3 = this.LJIIL;
        if (view3 != null) {
            progressBar = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.jc__res_0x7f0a4052);
        } else {
            progressBar = null;
        }
        this.LJIILL = progressBar;
        View view4 = this.LJIIL;
        this.LJIILLIIL = view4 != null ? (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.jbo) : null;
    }
}
