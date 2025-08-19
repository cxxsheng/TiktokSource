package Y;

import X.C1231970i3U;
import X.C1232540i4P;
import X.C1277910jFa;
import X.C1277940jFd;
import X.C1277950jFe;
import X.C20234513zg;
import X.C236400ox;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.DecorViewRemoveOpt;
import com.bytedance.sysoptimizer.ValidateSuperClassDescriptorsOpt;
import com.bytedance.sysoptimizer.javahook.AHook;
import com.lynx.tasm.LynxView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.legoImp.task.SysOptimizerTask;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes21.dex */
public class AObjectS506S0100000_27 implements Function0 {
    public final int $t;
    public Object l0;

    public static final Object invoke$5(AObjectS506S0100000_27 aObjectS506S0100000_27) {
        return (Bundle) aObjectS506S0100000_27.l0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS506S0100000_27 aObjectS506S0100000_27) {
        return ((C1231970i3U) aObjectS506S0100000_27.l0).getCurrentAweme();
    }

    public static final Object invoke$11(AObjectS506S0100000_27 aObjectS506S0100000_27) {
        ((C1232540i4P) aObjectS506S0100000_27.l0).LIZJ();
        return null;
    }

    public static final Object invoke$2(AObjectS506S0100000_27 aObjectS506S0100000_27) {
        ((C1231970i3U) aObjectS506S0100000_27.l0).LLLLZIL();
        return 0;
    }

    public static final Object invoke$6(AObjectS506S0100000_27 aObjectS506S0100000_27) {
        ((C20234513zg) aObjectS506S0100000_27.l0).nf(false);
        return Boolean.FALSE;
    }

    public static final Object invoke$1(AObjectS506S0100000_27 aObjectS506S0100000_27) {
        boolean z;
        C1231970i3U c1231970i3U = (C1231970i3U) aObjectS506S0100000_27.l0;
        c1231970i3U.getClass();
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if ((c1231970i3U.getActivity() instanceof IMainActivity) && iGoldBoosterServiceLIZ != null && iGoldBoosterServiceLIZ.isTaskTabPageVisible()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$12(AObjectS506S0100000_27 aObjectS506S0100000_27) {
        LynxView lynxView;
        Lazy lazy = (Lazy) aObjectS506S0100000_27.l0;
        Object value = lazy.getValue();
        View view = (View) lazy.getValue();
        String templateUrl = null;
        if (view != null && (view instanceof LynxView) && (lynxView = (LynxView) view) != null) {
            templateUrl = lynxView.getTemplateUrl();
        }
        return TuplesKt.to(value, templateUrl);
    }

    public static final Object invoke$3(AObjectS506S0100000_27 aObjectS506S0100000_27) {
        C1231970i3U c1231970i3U = (C1231970i3U) aObjectS506S0100000_27.l0;
        c1231970i3U.stopLiveStatusTimer();
        c1231970i3U.h = Observable.interval(0L, 300L, TimeUnit.SECONDS, AndroidSchedulers.mainThread()).subscribe(new AConsumerS114S0100000_27(c1231970i3U, 44), new AConsumerS185S0000000_27(4));
        c1231970i3U.LLLZLL();
        return 0;
    }

    public static final Object invoke$4(AObjectS506S0100000_27 aObjectS506S0100000_27) {
        C1231970i3U c1231970i3U = (C1231970i3U) aObjectS506S0100000_27.l0;
        c1231970i3U.stopLiveStatusTimer();
        c1231970i3U.h = Observable.interval(0L, 300L, TimeUnit.SECONDS, AndroidSchedulers.mainThread()).subscribe(new AConsumerS114S0100000_27(c1231970i3U, 46), new AConsumerS185S0000000_27(4));
        c1231970i3U.LLLZLL();
        return null;
    }

    public static final Object invoke$8(AObjectS506S0100000_27 aObjectS506S0100000_27) {
        try {
            DecorViewRemoveOpt.start(ApplicationHolder.getApplication(), ((C1277950jFe) aObjectS506S0100000_27.l0).LIZLLL, false, new DecorViewRemoveOpt.ICallback() { // from class: X.0jFw
                @Override // com.bytedance.sysoptimizer.DecorViewRemoveOpt.ICallback
                public final int d(String str, String str2) {
                    ALog.d(str, str2);
                    return 0;
                }

                @Override // com.bytedance.sysoptimizer.DecorViewRemoveOpt.ICallback
                public final int e(String str, String str2) {
                    ALog.e(str, str2);
                    return 0;
                }

                @Override // com.bytedance.sysoptimizer.DecorViewRemoveOpt.ICallback
                public final int e(String str, String str2, Throwable th) {
                    ALog.e(str, str2, th);
                    return 0;
                }
            });
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "lambda$tryDecorViewRemove$32", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("SysOptimizerTask", th);
            return null;
        }
    }

    public static final Object invoke$9(AObjectS506S0100000_27 aObjectS506S0100000_27) {
        try {
            SysOptimizerTask.LIZ((C1277940jFd) aObjectS506S0100000_27.l0);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "lambda$tryFieldSetOpt$28", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("SysOptimizerTask", th);
            System.out.println(Log.getStackTraceString(th));
            return null;
        }
    }

    public static final Object invoke$10(AObjectS506S0100000_27 aObjectS506S0100000_27) {
        C1232540i4P c1232540i4P = (C1232540i4P) aObjectS506S0100000_27.l0;
        c1232540i4P.getClass();
        long j = C236400ox.LIZ;
        if (j > 0 && c1232540i4P.LIZ() != null && c1232540i4P.LIZ != null && HomepageCommonService.LJII().isHomeDialogTriggerEnable(c1232540i4P.LIZ())) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "DialogManagerHelper_startEnterHomeTriggerBackup_handler");
            final TransmitHandler transmitHandler2 = transmitHandler;
            final ARunnableS363S0100000_27 aRunnableS363S0100000_27 = new ARunnableS363S0100000_27(c1232540i4P, 89);
            transmitHandler2.postDelayed(aRunnableS363S0100000_27, TimeUnit.SECONDS.toMillis(j));
            final Lifecycle lifecycle = c1232540i4P.LIZ.getLifecycle();
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.03V5
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public void onDestroy() {
                    QmiHandler.removeCallbacks2(transmitHandler2, aRunnableS363S0100000_27);
                    lifecycle.removeObserver(this);
                }
            });
            return null;
        }
        return null;
    }

    public static final Object invoke$7(AObjectS506S0100000_27 aObjectS506S0100000_27) {
        C1277910jFa c1277910jFa = (C1277910jFa) aObjectS506S0100000_27.l0;
        try {
            ValidateSuperClassDescriptorsOpt.start(c1277910jFa.LJFF, c1277910jFa.LJI, new ValidateSuperClassDescriptorsOpt.ICallback() { // from class: X.0jFv
                @Override // com.bytedance.sysoptimizer.ValidateSuperClassDescriptorsOpt.ICallback
                public final int d(String str, String str2) {
                    ALog.d(str, str2);
                    return 0;
                }

                @Override // com.bytedance.sysoptimizer.ValidateSuperClassDescriptorsOpt.ICallback
                public final int e(String str, String str2) {
                    ALog.e(str, str2);
                    return 0;
                }

                @Override // com.bytedance.sysoptimizer.ValidateSuperClassDescriptorsOpt.ICallback
                public final int e(String str, String str2, Throwable th) {
                    ALog.e(str, str2, th);
                    return 0;
                }
            });
            AHook.init(c1277910jFa.LJFF, c1277910jFa.LJI, true, true, true, new AHook.ICallback() { // from class: X.0jFK
                @Override // com.bytedance.sysoptimizer.javahook.AHook.ICallback
                public final int d(String str, String str2) {
                    ALog.d(str, str2);
                    return 0;
                }

                @Override // com.bytedance.sysoptimizer.javahook.AHook.ICallback
                public final int e(String str, String str2) {
                    ALog.e(str, str2);
                    return 0;
                }

                @Override // com.bytedance.sysoptimizer.javahook.AHook.ICallback
                public final int e(String str, String str2, Throwable th) {
                    ALog.e(str, str2, th);
                    return 0;
                }
            });
            if (c1277910jFa.LJIIIIZZ) {
                SysOptimizerTask.LJIIL();
            }
            if (c1277910jFa.LJIIIZ) {
                SysOptimizerTask.LJIIIZ();
            }
            if (c1277910jFa.LJIIJ) {
                SysOptimizerTask.LJIILL();
            }
            if (c1277910jFa.LJIIJJI) {
                SysOptimizerTask.LJIIJ();
            }
            if (c1277910jFa.LJIIL) {
                try {
                    SysOptimizerTask.LJIIZILJ();
                    SysOptimizerTask.LJIJ();
                    SysOptimizerTask.LJIJI();
                    SysOptimizerTask.LJIJJ();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "trhovrooimp", "java/lang/Throwable", ProfileManager.VERSION);
                    AHook.getCallback().e("SysOptimizerTask", "tryHookViewRootImpl", th);
                }
            }
            if (c1277910jFa.LJIILIIL) {
                SysOptimizerTask.LJIIIIZZ();
            }
            if (c1277910jFa.LJII) {
                SysOptimizerTask.LJIIJJI();
            }
            if (c1277910jFa.LJIILJJIL) {
                SysOptimizerTask.LJIILJJIL();
            }
            if (c1277910jFa.LJIILL) {
                SysOptimizerTask.LJIILIIL();
            }
            if (c1277910jFa.LJIILLIIL) {
                SysOptimizerTask.LJIILLIIL();
                return null;
            }
            return null;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.sys", "lambda$tryAHook$29", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("SysOptimizerTask", th2);
            return null;
        }
    }

    public AObjectS506S0100000_27(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
