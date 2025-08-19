package X;

import android.view.View;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03uI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1033903uI {
    public static void LIZ(InterfaceC1033303uC fromOwner, CoinPendantView pendantView) {
        View view;
        Intrinsics.checkNotNullParameter(fromOwner, "fromOwner");
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        if (C1034203uL.LIZ(pendantView.LJIL())) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fromOwner View.VISIBLE ");
            sb.append(pendantView);
            campaignLogger.i("visiblePendantView", StringBuilderCache.release(sb));
            C1033803uH.LIZ = false;
            UIUtils.setViewVisibility(pendantView.getExpandContainer(), 0);
        }
        ImageView expandCloseBtn = pendantView.getExpandCloseBtn();
        if (expandCloseBtn != null) {
            expandCloseBtn.clearAnimation();
        }
        UIUtils.setViewVisibility(pendantView.getExpandCloseBtn(), 0);
        UIUtils.setViewVisibility(pendantView.getExpandLottieView(), 0);
        Object expandProgressView = pendantView.getExpandProgressView();
        View view2 = null;
        if (expandProgressView instanceof View) {
            view = (View) expandProgressView;
        } else {
            view = null;
        }
        UIUtils.setViewVisibility(view, 0);
        pendantView.setBusinessClose(false);
        Object expandProgressView2 = pendantView.getExpandProgressView();
        if (expandProgressView2 instanceof View) {
            view2 = (View) expandProgressView2;
        }
        UIUtils.setViewVisibility(view2, 0);
        UIUtils.setViewVisibility(pendantView.getExpandLottieView(), 0);
        UIUtils.setViewVisibility(pendantView.getExpandCloseBtn(), 0);
        C04CE.LIZIZ.extendAnimationHelper().LJII(pendantView, false);
    }

    public static void LIZIZ(CoinPendantView pendantView, boolean z, boolean z2) {
        View view;
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        pendantView.setInterceptShowBonus(false);
        if (C1034203uL.LIZ(pendantView.LJIL())) {
            LottieAnimationView expandLottieView = pendantView.getExpandLottieView();
            if (expandLottieView != null) {
                expandLottieView.setAlpha(1.0f);
            }
            LottieAnimationView expandLottieView2 = pendantView.getExpandLottieView();
            if (expandLottieView2 != null) {
                expandLottieView2.setScaleX(1.0f);
            }
            LottieAnimationView expandLottieView3 = pendantView.getExpandLottieView();
            if (expandLottieView3 != null) {
                expandLottieView3.setScaleY(1.0f);
            }
            if (z2) {
                C1033803uH.LIZ = false;
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resetPendant View.VISIBLE ");
                sb.append(pendantView);
                campaignLogger.i("visiblePendantView", StringBuilderCache.release(sb));
                UIUtils.setViewVisibility(pendantView.getExpandContainer(), 0);
                UIUtils.setViewVisibility(pendantView.getExpandCloseBtn(), 0);
                UIUtils.setViewVisibility(pendantView.getExpandLottieView(), 0);
                Object expandProgressView = pendantView.getExpandProgressView();
                if (expandProgressView instanceof View) {
                    view = (View) expandProgressView;
                } else {
                    view = null;
                }
                UIUtils.setViewVisibility(view, 0);
            }
            C04CE.LIZIZ.extendAnimationHelper().LJII(pendantView, z);
        }
    }

    public final void LIZJ(InterfaceC1033303uC toOwner, CoinPendantView pendantView, C1030803tn reason) {
        Intrinsics.checkNotNullParameter(toOwner, "toOwner");
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        Intrinsics.checkNotNullParameter(reason, "reason");
        C1034103uK c1034103uKLJIL = pendantView.LJIL();
        if (c1034103uKLJIL.LIZIZ == 0 && c1034103uKLJIL.LIZJ == 0) {
            int iPriority = toOwner.priority();
            if (iPriority != 500000) {
                if (iPriority == 750000 && (reason.LIZJ() || reason.LJ())) {
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("toBusinessSuit:");
                    sb.append(toOwner);
                    sb.append(" pendantState not true reason,state is ");
                    sb.append(c1034103uKLJIL);
                    campaignLogger.i("OriginPendantUIHelper", StringBuilderCache.release(sb));
                    LIZIZ(pendantView, false, true);
                    return;
                }
            } else if (reason.LIZJ() || reason.LJ()) {
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("toBusinessSuit:");
                sb2.append(toOwner);
                sb2.append(" pendantState not true reason,state is ");
                sb2.append(c1034103uKLJIL);
                campaignLogger2.i("OriginPendantUIHelper", StringBuilderCache.release(sb2));
                LIZIZ(pendantView, false, true);
                return;
            }
            if (toOwner.LIZLLL().LIZLLL()) {
                CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("toBusinessSuit View.INVISIBLE ");
                sb3.append(pendantView);
                campaignLogger3.i("visiblePendantView", StringBuilderCache.release(sb3));
                C1033803uH.LIZ = true;
                UIUtils.setViewVisibility(pendantView.getExpandContainer(), 4);
            } else {
                if (!toOwner.LIZLLL().showCloseBtn()) {
                    ImageView expandCloseBtn = pendantView.getExpandCloseBtn();
                    if (expandCloseBtn != null) {
                        expandCloseBtn.clearAnimation();
                    }
                    UIUtils.setViewVisibility(pendantView.getExpandCloseBtn(), 8);
                } else {
                    UIUtils.setViewVisibility(pendantView.getExpandCloseBtn(), 0);
                }
                if (C1034203uL.LIZ(pendantView.LJIL())) {
                    CampaignLogger campaignLogger4 = CampaignLogger.INSTANCE;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("fromOwner View.VISIBLE ");
                    sb4.append(pendantView);
                    campaignLogger4.i("visiblePendantView", StringBuilderCache.release(sb4));
                    C1033803uH.LIZ = false;
                    UIUtils.setViewVisibility(pendantView.getExpandContainer(), 0);
                }
            }
            if (!toOwner.LIZLLL().LIZJ()) {
                C04CE.LIZIZ.extendAnimationHelper().LJII(pendantView, false);
                return;
            }
            return;
        }
        CampaignLogger campaignLogger5 = CampaignLogger.INSTANCE;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("toBusinessSuit not need animation currentViewState:");
        sb5.append(c1034103uKLJIL.LIZIZ);
        sb5.append(" toViewState:");
        sb5.append(c1034103uKLJIL.LIZJ);
        campaignLogger5.i("OriginPendantUIHelper", StringBuilderCache.release(sb5));
    }
}
