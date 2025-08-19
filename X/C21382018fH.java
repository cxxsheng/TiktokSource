package X;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.EnableSplashMaskHideOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdBlockMaskDurationExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.RealSplashEventDispatcher;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.18fH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21382018fH {
    public final Activity LIZ;
    public long LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;

    public final void LIZ() {
        final ViewGroup viewGroup;
        SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
        splashAdLogger.i("SplashAdLogoMaskController", "remove splash load mask");
        if (!this.LIZJ) {
            splashAdLogger.i("SplashAdLogoMaskController", "mask already removed");
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LIZ.getWindow());
        if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
            this.LIZLLL = 0L;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ys7));
            if (!SplashAdBlockMaskDurationExperiment.LIZ()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewGroup.getViewTreeObserver(), new ViewTreeObserver.OnDrawListener() { // from class: X.0lAs
                    @Override // android.view.ViewTreeObserver.OnDrawListener
                    public final void onDraw() {
                        if (this.a.LIZIZ > 0) {
                            if (!EnableSplashMaskHideOpt.LIZ()) {
                                C18UY.LJIIIIZZ(System.currentTimeMillis() - this.a.LIZIZ);
                                this.a.LIZIZ = -1L;
                            }
                            final ViewGroup viewGroup2 = viewGroup;
                            TimonTransmit.android_view_View_post(viewGroup2, new Runnable() { // from class: X.0lAp
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewGroup2.getViewTreeObserver(), this);
                                }
                            });
                        }
                    }
                });
            }
            RealSplashEventDispatcher.LIZ.onStatusChange(-4);
            this.LIZJ = false;
            if (!EnableSplashMaskHideOpt.LIZ()) {
                C997103oM.LIZ.LJI("cold_boot_splash_mask_duration", false);
                C18NE.LIZ(new C19893412ll("mask_cost"));
                return;
            }
            return;
        }
        splashAdLogger.i("SplashAdLogoMaskController", "decorView is null");
    }

    public C21382018fH(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = -1L;
    }
}
