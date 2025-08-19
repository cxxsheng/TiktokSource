package X;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsetsController;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.SoftInputMode;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.FlymeOSStatusBarFontUtils;
import com.gyf.barlibrary.OSUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0px9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1535560px9 {
    public final Activity LIZ;
    public final IContainer LIZIZ;
    public final ViewGroup LIZJ;
    public View LIZLLL;
    public View LJ;

    public final void LIZ() {
        HybridLogger.INSTANCE.i("StatusBarAndNavImp", "hide navigation bar", null, null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZJ, R.id.azi);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZJ, R.id.azr);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
    }

    public final void LJIIJJI() {
        HybridLogger.INSTANCE.i("StatusBarAndNavImp", "show navigation bar", null, null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZJ, R.id.azi);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZJ, R.id.azr);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        }
    }

    public final void LJIIIZ(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        HybridLogger.INSTANCE.i("StatusBarAndNavImp", "set title", null, null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZJ, R.id.azs);
        if (textView != null) {
            textView.setText(title);
        }
    }

    public final void LJ(String navBarColor) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(navBarColor, "navBarColor");
        HybridLogger.INSTANCE.i("StatusBarAndNavImp", "set navigation bar color", null, null);
        try {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZJ, R.id.azi);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(navBarColor));
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann1.con.ui.ann7", "senav1barcol", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setNavBarColor :");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            hybridLogger.e("StatusBarAndNavImp", StringBuilderCache.release(sb), null, null);
        }
    }

    public final void LJI(String statusBarColor) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(statusBarColor, "statusBarColor");
        HybridLogger.INSTANCE.i("StatusBarAndNavImp", "===set status bar color===", null, null);
        try {
            C853500XTl.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(statusBarColor), this.LIZ);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann1.con.ui.ann7", "sestabarcol", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setStatusBarColor :");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            hybridLogger.e("StatusBarAndNavImp", StringBuilderCache.release(sb), null, null);
        }
    }

    public final void LJIIIIZZ(String statusFontMode) {
        Object objCreateFailure;
        boolean z;
        Intrinsics.checkNotNullParameter(statusFontMode, "statusFontMode");
        HybridLogger.INSTANCE.i("StatusBarAndNavImp", "===set status font mode===", null, null);
        try {
            if (Intrinsics.areEqual(statusFontMode, "dark")) {
                z = true;
            } else {
                Intrinsics.areEqual(statusFontMode, "light");
                z = false;
            }
            Activity activity = this.LIZ;
            LJII(activity, activity.getWindow(), z);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann1.con.ui.ann7", "sestafonmod1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setStatusFontMode :");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            hybridLogger.e("StatusBarAndNavImp", StringBuilderCache.release(sb), null, null);
        }
    }

    public final void LJIIJ(String titleColor) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(titleColor, "titleColor");
        HybridLogger.INSTANCE.i("StatusBarAndNavImp", "set title color", null, null);
        try {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZJ, R.id.azs);
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(titleColor));
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann1.con.ui.ann7", "setitcol", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setTitleColor :");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            hybridLogger.e("StatusBarAndNavImp", StringBuilderCache.release(sb), null, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C1535570pxA r13) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1535560px9.LIZLLL(X.0pxA):void");
    }

    public final void LIZJ(Window window, C1535570pxA uiModel) {
        Intrinsics.checkNotNullParameter(uiModel, "uiModel");
        BooleanParam booleanParam = uiModel.LIZ;
        C1538270q1W c1538270q1W = null;
        if (booleanParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disableInputScroll");
            booleanParam = null;
        }
        Boolean value = booleanParam.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            HybridLogger.INSTANCE.i("StatusBarAndNavImp", "disable input scroll", null, null);
            if (window != null) {
                window.setSoftInputMode(48);
            }
        } else {
            HybridLogger.INSTANCE.i("StatusBarAndNavImp", "use soft input mode", null, null);
            C1538270q1W c1538270q1W2 = uiModel.LJII;
            if (c1538270q1W2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("softInputMode");
                c1538270q1W2 = null;
            }
            SoftInputMode value2 = c1538270q1W2.getValue();
            if (value2 != null && window != null) {
                window.setSoftInputMode(value2.getSystemValue());
            }
        }
        if ((this.LIZIZ instanceof InterfaceC1535690pxM) && IConditionCallKt.enableAnnieXPageSoftInputModeDefault()) {
            BooleanParam booleanParam2 = uiModel.LIZ;
            if (booleanParam2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disableInputScroll");
                booleanParam2 = null;
            }
            if (!Intrinsics.areEqual(booleanParam2.getValue(), bool)) {
                C1538270q1W c1538270q1W3 = uiModel.LJII;
                if (c1538270q1W3 != null) {
                    c1538270q1W = c1538270q1W3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("softInputMode");
                }
                if (c1538270q1W.getValue() == null && window != null) {
                    window.setSoftInputMode(16);
                }
            }
        }
    }

    public final void LJFF(C1535570pxA c1535570pxA, int i) {
        String value;
        if (c1535570pxA != null) {
            StringParam stringParam = c1535570pxA.LIZIZ;
            if (stringParam != null) {
                value = stringParam.getValue();
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("type");
                value = null;
            }
        } else {
            value = null;
        }
        if (Intrinsics.areEqual(value, "popup")) {
            BooleanParam booleanParam = c1535570pxA.LJIILL;
            if (booleanParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showBack");
                booleanParam = null;
            }
            int i2 = 0;
            if (!Intrinsics.areEqual(booleanParam.getValue(), Boolean.FALSE)) {
                BooleanParam booleanParam2 = c1535570pxA.LJIJ;
                if (booleanParam2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("closePositionRight");
                    booleanParam2 = null;
                }
                Boolean value2 = booleanParam2.getValue();
                Boolean bool = Boolean.TRUE;
                if ((!Intrinsics.areEqual(value2, bool) || !Intrinsics.areEqual(c1535570pxA.LIZ().getValue(), bool)) && i == 0) {
                    i2 = 8;
                }
            }
            Boolean value3 = c1535570pxA.LIZ().getValue();
            if (value3 != null && value3.booleanValue()) {
                value3.booleanValue();
                View view = this.LJ;
                if (view != null) {
                    view.setVisibility(i2);
                }
            }
            BooleanParam booleanParam3 = c1535570pxA.LJIILL;
            if (booleanParam3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showBack");
                booleanParam3 = null;
            }
            Boolean value4 = booleanParam3.getValue();
            if (value4 != null && value4.booleanValue()) {
                value4.booleanValue();
                View view2 = this.LIZLLL;
                if (view2 != null) {
                    view2.setVisibility(i);
                }
                View view3 = this.LIZLLL;
                if (view3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 46));
                }
            }
        }
    }

    public final void LIZIZ(C1535570pxA uiModel, String bid) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ImageView imageView;
        Intrinsics.checkNotNullParameter(uiModel, "uiModel");
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZJ, R.id.ayw);
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZJ, R.id.ayz);
        BooleanParam booleanParam = uiModel.LJIJ;
        if (booleanParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closePositionRight");
            booleanParam = null;
        }
        if (Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZJ, R.id.ayx);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZJ, R.id.ayy);
        }
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        StringParam stringParam = uiModel.LIZIZ;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("type");
            stringParam = null;
        }
        if (Intrinsics.areEqual(stringParam.getValue(), "fullscreen")) {
            BooleanParam booleanParam2 = uiModel.LJIILL;
            if (booleanParam2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showBack");
                booleanParam2 = null;
            }
            Boolean value = booleanParam2.getValue();
            if (value != null && value.booleanValue()) {
                value.booleanValue();
                View view = this.LIZLLL;
                if (view != null) {
                    view.setVisibility(0);
                }
                View view2 = this.LIZLLL;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 44));
                }
            }
        }
        IntegerParam integerParam = uiModel.LJIIZILJ;
        if (integerParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconTheme");
            integerParam = null;
        }
        Integer value2 = integerParam.getValue();
        if (value2 != null && value2.intValue() == 1) {
            View view3 = this.LJ;
            if ((view3 instanceof ImageView) && (imageView = (ImageView) view3) != null) {
                imageView.setImageResource(R.drawable.__res_0x7f08047d);
            }
        }
        Boolean value3 = uiModel.LIZ().getValue();
        if (value3 != null && value3.booleanValue() && Intrinsics.areEqual(bid, "webcast")) {
            value3.booleanValue();
            View view4 = this.LJ;
            if (view4 != null) {
                view4.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS40S0100000_2(this, 45));
            }
        }
        BooleanParam booleanParam3 = uiModel.LJIILLIIL;
        if (booleanParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enableShare");
            booleanParam3 = null;
        }
        Boolean value4 = booleanParam3.getValue();
        if (value4 != null && value4.booleanValue()) {
            value4.booleanValue();
            imageView2.setVisibility(0);
        }
    }

    public C1535560px9(Activity activity, IContainer container, ViewGroup rootView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = activity;
        this.LIZIZ = container;
        this.LIZJ = rootView;
    }

    public static void LJII(Activity activity, Window window, boolean z) {
        Object objCreateFailure;
        WindowInsetsController insetsController;
        if (activity != null && window != null) {
            try {
                if (Build.VERSION.SDK_INT >= 30 && (insetsController = window.getInsetsController()) != null) {
                    if (!z) {
                        insetsController.setSystemBarsAppearance(0, 8);
                    } else {
                        insetsController.setSystemBarsAppearance(8, 8);
                    }
                }
                if (OSUtils.isMIUI6Later()) {
                    C853500XTl.LIZIZ(z, window);
                }
                if (OSUtils.isFlymeOS4Later()) {
                    FlymeOSStatusBarFontUtils.setStatusBarDarkIcon(activity, z);
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann1.con.ui.ann7", "sestabarmod1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setStatusBarMode:");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                hybridLogger.e("StatusBarAndNavImp", StringBuilderCache.release(sb), null, null);
            }
        }
    }
}
