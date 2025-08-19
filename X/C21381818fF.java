package X;

import Y.AObjectS333S0100000_44;
import Y.ARunnableS380S0100000_44;
import android.app.Activity;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.EnableSplashMaskHideOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.RealSplashEventDispatcher;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;

/* renamed from: X.18fF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21381818fF {
    public ViewGroup LIZ;
    public View LIZIZ;
    public final Activity LIZJ;
    public long LIZLLL = -1;
    public final ViewTreeObserverOnDrawListenerC21382118fI LJ = new ViewTreeObserverOnDrawListenerC21382118fI(this);
    public final ARunnableS380S0100000_44 LJFF = new ARunnableS380S0100000_44(this, 2);
    public final ViewOnAttachStateChangeListenerC21382518fM LJI = new View.OnAttachStateChangeListener() { // from class: X.18fM
        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            int iLJIILIIL;
            DisplayCutout displayCutout;
            this.a.LIZ.removeOnAttachStateChangeListener(this);
            C21381818fF c21381818fF = this.a;
            c21381818fF.getClass();
            if (!((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS333S0100000_44(c21381818fF, 3))).booleanValue()) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                if (C1546660qF3.LIZJ(c21381818fF.LIZJ) && !C215288197b.LIZIZ.LIZIZ(c21381818fF.LIZJ)) {
                    if (C1546660qF3.LIZIZ(c21381818fF.LIZJ) && Build.VERSION.SDK_INT >= 28) {
                        WindowInsets rootWindowInsets = c21381818fF.LIZ.getRootWindowInsets();
                        if (rootWindowInsets != null && (displayCutout = rootWindowInsets.getDisplayCutout()) != null) {
                            iLJIILIIL = displayCutout.getSafeInsetTop();
                            SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("notch height = ");
                            sb.append(iLJIILIIL);
                            splashAdLogger.d("getNotchHeightForAndroidP", StringBuilderCache.release(sb));
                        } else {
                            iLJIILIIL = 0;
                        }
                    } else {
                        iLJIILIIL = C14HE.LJIILIIL(AppContextManager.INSTANCE.getApplicationContext());
                    }
                    View view2 = c21381818fF.LIZIZ;
                    if (view2 != null) {
                        view2.setPadding(0, iLJIILIIL, 0, 0);
                    }
                    SplashAdLogger splashAdLogger2 = SplashAdLogger.COMMON;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("topMargin = ");
                    sb2.append(iLJIILIIL);
                    splashAdLogger2.d(StringBuilderCache.release(sb2));
                }
                SplashAdLogger.COMMON.d("splash load mask helper real add black bg");
                View view3 = c21381818fF.LIZIZ;
                if (view3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                }
            }
        }
    };
    public final ViewTreeObserverOnDrawListenerC21381918fG LJII = new ViewTreeObserverOnDrawListenerC21381918fG(this);

    public final void LIZ() {
        View view;
        boolean z;
        if (this.LIZ != null && (view = this.LIZIZ) != null) {
            if (view.getParent() != null) {
                z = true;
            } else {
                z = false;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, this.LIZIZ);
            AwemePaasTargetUtilsKt.call(new AObjectS333S0100000_44(this, 2));
            if (z) {
                RealSplashEventDispatcher.LIZ.onStatusChange(-4);
            }
            ThreadUtils.LIZ(this.LJFF);
            if (!EnableSplashMaskHideOpt.LIZ()) {
                C997103oM.LIZ.LJI("cold_boot_splash_mask_duration", false);
                C18NE.LIZ(new C19893412ll("mask_cost"));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.18fM] */
    public C21381818fF(Activity activity) {
        this.LIZJ = activity;
    }
}
