package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.feed.summercharge.card.AdSummerChargeCard;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.SummerCharge;
import com.ss.android.ugc.aweme.feed.model.effect.CouponInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.concurrent.ExecutionException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.18hE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21394118hE implements InterfaceC21406518jE {
    public static final /* synthetic */ int LIZJ = 0;
    public final View LIZ;
    public final Aweme LIZIZ;

    @Override // X.InterfaceC21406518jE
    public final void LJ() {
        Context context;
        View view = this.LIZ;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        C21394018hD.LIZ(context, this.LIZIZ, 0);
    }

    @Override // X.InterfaceC21406518jE
    public final void LIZ() throws ExecutionException, InterruptedException {
        CouponInfo couponInfo;
        AwemeRawAd awemeRawAdLIZIZ;
        SummerCharge summerCharge;
        AdALogHelper.LIZIZ("AdSummerChargeCardDepend", "fetchCouponAndMarkUrl");
        View view = this.LIZ;
        Aweme aweme = this.LIZIZ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (summerCharge = awemeRawAdLIZIZ.getSummerCharge()) != null) {
            couponInfo = summerCharge.getCouponInfo();
        } else {
            couponInfo = null;
        }
        C0G0W.LIZ(view, aweme, couponInfo, new C0G0X() { // from class: X.0G36
            @Override // X.C0G0X
            public final void LIZ() {
                C21317118Nq.LIZ(this.LIZ.LIZIZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 0)));
            }

            @Override // X.C0G0X
            public final void LIZIZ(Object errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                C21317118Nq.LIZ(this.LIZ.LIZIZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 1), TuplesKt.to("error", errorMsg)));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036 A[PHI: r2
      0x0036: PHI (r2v1 com.ss.android.ugc.aweme.base.model.UrlModel) = (r2v0 com.ss.android.ugc.aweme.base.model.UrlModel), (r2v4 com.ss.android.ugc.aweme.base.model.UrlModel) binds: [B:16:0x0033, B:8:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC21406518jE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r6.LIZIZ
            X.0aD4 r0 = com.ss.android.ugc.aweme.commercialize.service.ISendTrackService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.commercialize.service.ISendTrackService r4 = X.C930390aD4.LIZ()
            r3 = 0
            if (r5 == 0) goto L32
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r5)
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.base.model.UrlModel r2 = r0.getClickTrackUrlList()
        L18:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r5)
            if (r0 == 0) goto L36
            java.lang.Long r1 = r0.getCreativeId()
        L22:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r5)
            if (r0 == 0) goto L2c
            java.lang.String r3 = r0.getLogExtra()
        L2c:
            java.lang.String r0 = "click"
            r4.LIZ(r0, r2, r1, r3)
            return
        L32:
            r2 = r3
            if (r5 == 0) goto L36
            goto L18
        L36:
            r1 = r3
            if (r5 == 0) goto L2c
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21394118hE.LIZJ():void");
    }

    @Override // X.InterfaceC21406518jE
    public final Animator LJFF() {
        View view = this.LIZ;
        if (view == null) {
            return null;
        }
        final View viewLIZJ = C1323170kQa.LIZJ(view, this.LIZIZ);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bh4);
        AnimatorSet animatorSet = new AnimatorSet();
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClickable(true);
        C1323170kQa.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, animatorSet);
        if (viewLIZJ != null) {
            C1323170kQa.LIZIZ(viewLIZJ, animatorSet);
        }
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.04X9
            public DelegateAnimatorListener _d_p;
            public final /* synthetic */ View a = null;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view2 = this.a;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                View view3 = viewLIZJ;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
        });
        return animatorSet;
    }

    @Override // X.InterfaceC21406518jE
    public final void LJI() {
        View view = this.LIZ;
        if (view == null) {
            return;
        }
        View viewLIZJ = C1323170kQa.LIZJ(view, this.LIZIZ);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bh4);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClickable(false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        if (viewLIZJ != null) {
            viewLIZJ.setVisibility(8);
        }
    }

    @Override // X.InterfaceC21406518jE
    public final Animator LIZIZ(final AdSummerChargeCard adSummerChargeCard) {
        View view = this.LIZ;
        if (view == null) {
            return null;
        }
        final View viewLIZJ = C1323170kQa.LIZJ(view, this.LIZIZ);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bh4);
        AnimatorSet animatorSet = new AnimatorSet();
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClickable(false);
        C1323170kQa.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, animatorSet);
        if (viewLIZJ != null) {
            C1323170kQa.LIZ(viewLIZJ, animatorSet);
        }
        C1323170kQa.LIZ(adSummerChargeCard, animatorSet);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0wKv
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view2 = adSummerChargeCard;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                View view3 = viewLIZJ;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        });
        return animatorSet;
    }

    @Override // X.InterfaceC21406518jE
    public final void LIZLLL(AdSummerChargeCard adSummerChargeCard) {
        View view = this.LIZ;
        if (view == null) {
            return;
        }
        View viewLIZJ = C1323170kQa.LIZJ(view, this.LIZIZ);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bh4);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClickable(true);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationY(0.0f);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationX(0.0f);
        if (viewLIZJ != null) {
            viewLIZJ.setVisibility(0);
            viewLIZJ.setTranslationY(0.0f);
            viewLIZJ.setTranslationX(0.0f);
        }
        if (adSummerChargeCard != null) {
            adSummerChargeCard.setVisibility(0);
            adSummerChargeCard.setTranslationX(0.0f);
            adSummerChargeCard.setTranslationY(0.0f);
        }
    }

    public C21394118hE(View view, Aweme aweme) {
        this.LIZ = view;
        this.LIZIZ = aweme;
    }
}
