package X;

import Y.AConsumerS135S0100000_48;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.SystemClock;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.AppMonitorProcessHelper;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_impl.icon_modify.PadIconModifyBackgroundMonitor;
import com.ss.android.ugc.aweme.pad_impl.icon_modify.PadIconModifyDelayTask;
import com.ss.android.ugc.aweme.pad_impl.icon_modify.PadIconModifyExperiment;
import com.ss.android.ugc.aweme.pad_impl.icon_modify.PadIconModifyLocalCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DEH, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DEH implements ActivityStack.OnAppBackGroundListener {
    public static Boolean b;
    public static Boolean c;
    public static final C1DEH a = new C1DEH();
    public static long d = -2;

    public static long LIZ() {
        if (d == -2) {
            d = ((Keva) PadIconModifyLocalCache.LIZ.getValue()).getLong("last_modify_icon_timestamp", -1L);
        }
        return d;
    }

    public static boolean LIZJ() {
        C1DEO c1deo = C1DEO.LIZIZ;
        C1DEZ c1dezLIZJ = c1deo.LIZJ();
        String strLJFF = null;
        if (c1dezLIZJ != null) {
            strLJFF = c1dezLIZJ.LJFF();
        }
        if (Intrinsics.areEqual(strLJFF, "homepage_mediumvideo")) {
            return true;
        }
        for (Object obj : c1deo.LIZLLL()) {
            if (Intrinsics.areEqual(((C1DEZ) obj).LJFF(), "homepage_mediumvideo")) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public static boolean LIZLLL() {
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        try {
            boolean z = true;
            if (applicationContext.getPackageManager().getComponentEnabledSetting(new ComponentName(applicationContext, "com.ss.android.ugc.aweme.splash.PadIconSplashActivity")) != 1) {
                z = false;
            }
            b = Boolean.valueOf(z);
            return z;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pad.icon_modify.PadIconModifyHelper", "isPadNewIcon", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static void LJFF() {
        String str;
        int i = ((Keva) PadIconModifyLocalCache.LIZ.getValue()).getInt("pad_modify_stage", 0);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    str = "unknown";
                } else {
                    str = "modify_start";
                }
            } else {
                str = "enter_background";
            }
            C603902Ha.LIZ(str, LIZLLL());
            PadIconModifyLocalCache.LIZ(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        int iLIZIZ = C1DEF.LIZIZ(false);
        if (PadIconModifyExperiment.LIZ() && iLIZIZ != 0) {
            LJI(2);
            if (iLIZIZ == 1) {
                PadIconModifyLocalCache.LIZ(1);
            }
            Lazy lazy = PadIconModifyDelayTask.LIZ;
            C1DEI callback = C1DEI.a;
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((C1DEN) PadIconModifyDelayTask.LIZ.getValue()).startTask();
            return;
        }
        LJI(1);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        if (System.currentTimeMillis() < LIZ()) {
            d = -1L;
            Lazy lazy = PadIconModifyLocalCache.LIZ;
            ((Keva) PadIconModifyLocalCache.LIZ.getValue()).storeLong("last_modify_icon_timestamp", LIZ());
        }
        if (!((C1DEN) PadIconModifyDelayTask.LIZ.getValue()).LIZ()) {
            LJFF();
        }
    }

    public final void LIZIZ() {
        if (LIZLLL()) {
            LJFF();
        }
        if (!PadIconModifyExperiment.LIZ()) {
            return;
        }
        PadIconModifyBackgroundMonitor.LIZ.getClass();
        Intrinsics.checkNotNullParameter(this, "listener");
        AppMonitorProcessHelper processHelper = AppMonitor.INSTANCE.getProcessHelper();
        if (((Number) PadIconModifyBackgroundMonitor.LIZIZ.getValue()).intValue() == 1 && processHelper != null) {
            Intrinsics.checkNotNull(processHelper.LJ().subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS930S0100000_46(this, 695), 63)));
        } else {
            ActivityStack.addAppBackGroundListener(this);
            new Disposable(this) { // from class: X.1DEM
                public final ActivityStack.OnAppBackGroundListener a;
                public boolean b;

                @Override // io.reactivex.disposables.Disposable
                public final boolean isDisposed() {
                    return this.b;
                }

                @Override // io.reactivex.disposables.Disposable
                public final void dispose() {
                    this.b = true;
                    ActivityStack.removeAppBackGroundListener(this.a);
                }

                {
                    Intrinsics.checkNotNullParameter(this, "listener");
                    this.a = this;
                }
            };
        }
    }

    public static void LJI(int i) {
        String strRelease;
        if (((Keva) PadIconModifyLocalCache.LIZ.getValue()).getBoolean("show_icon_toast", false)) {
            PadIconModifyBackgroundMonitor.LIZ.getClass();
            if (!PadIconModifyBackgroundMonitor.LIZ()) {
                strRelease = "应用在前台不执行替换";
            } else if (C1683230tnK.LIZIZ.LJIIL()) {
                strRelease = "小窗场景下，不执行替换操作";
            } else {
                String str = "命中landing";
                String strRelease2 = "命中实验V1";
                String strRelease3 = "未命中实验";
                switch (i) {
                    case 1:
                    case 6:
                        if (!PadIconModifyExperiment.LIZ()) {
                            if (!PadIconModifyExperiment.LJ()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("设备不支持替换icon：品牌");
                                sb.append(Build.BRAND);
                                sb.append(",型号");
                                sb.append(Build.MODEL);
                                strRelease3 = StringBuilderCache.release(sb);
                            }
                        } else if (LIZLLL()) {
                            strRelease3 = "icon已经替换完成";
                        } else if (!PadIconModifyExperiment.LIZIZ() && !PadIconModifyExperiment.LIZJ()) {
                            strRelease3 = "未命中实验无需替换icon";
                        } else if (PadIconModifyExperiment.LIZJ() && !LIZJ()) {
                            strRelease3 = "未命中landing策略";
                        } else if (!C1DEF.LIZJ()) {
                            strRelease3 = "当前场景不支持替换icon";
                        } else if (C1DEF.LIZ > 0 && SystemClock.uptimeMillis() - C1DEF.LIZ < PadIconModifyExperiment.LIZLLL().LJIIJ() + CameraPositionSearchWaitTime.DEFAULT) {
                            strRelease3 = "跳转其他app导致的退后台行为";
                        } else {
                            strRelease3 = "命中频控";
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("不执行替换icon操作！");
                        sb2.append(strRelease3);
                        strRelease = StringBuilderCache.release(sb2);
                        break;
                    case 2:
                        if (!PadIconModifyExperiment.LIZIZ()) {
                            if (!PadIconModifyExperiment.LIZJ()) {
                                strRelease2 = "未命中实验";
                            } else {
                                if (!LIZJ()) {
                                    str = "未命中landing";
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("命中实验V2，");
                                sb3.append(str);
                                strRelease2 = StringBuilderCache.release(sb3);
                            }
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("延迟");
                        sb4.append(PadIconModifyExperiment.LIZLLL().LIZLLL());
                        sb4.append("s后，执行替换icon操作~ ");
                        sb4.append(strRelease2);
                        strRelease = StringBuilderCache.release(sb4);
                        break;
                    case 3:
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("不执行替换icon操作！延迟");
                        sb5.append(PadIconModifyExperiment.LIZLLL().LIZLLL());
                        sb5.append("s页面不在后台了");
                        strRelease = StringBuilderCache.release(sb5);
                        break;
                    case 4:
                    case 5:
                        if (!PadIconModifyExperiment.LIZIZ()) {
                            if (!PadIconModifyExperiment.LIZJ()) {
                                strRelease2 = "未命中实验";
                            } else {
                                if (!LIZJ()) {
                                    str = "未命中landing";
                                }
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("命中实验V2，");
                                sb6.append(str);
                                strRelease2 = StringBuilderCache.release(sb6);
                            }
                        }
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("执行替换icon操作~ ");
                        sb7.append(strRelease2);
                        strRelease = StringBuilderCache.release(sb7);
                        break;
                    default:
                        strRelease = "unknown";
                        break;
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), strRelease, 1));
        }
    }

    public static boolean LJ(Context context, boolean z) {
        boolean zBooleanValue;
        String str;
        boolean zLIZLLL = LIZLLL();
        Boolean bool = c;
        String str2 = "com.ss.android.ugc.aweme.splash.SplashActivity";
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            try {
                if (applicationContext.getPackageManager().getComponentEnabledSetting(new ComponentName(applicationContext, "com.ss.android.ugc.aweme.splash.SplashActivity")) == 1) {
                    zBooleanValue = true;
                } else {
                    zBooleanValue = false;
                }
                c = Boolean.valueOf(zBooleanValue);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pad.icon_modify.PadIconModifyHelper", "isDefaultIcon", "java/lang/Throwable", ProfileManager.VERSION);
                zBooleanValue = true;
            }
        }
        if (z ? !(zLIZLLL || !zBooleanValue) : !(!zLIZLLL || zBooleanValue)) {
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        if (z) {
            str = "com.ss.android.ugc.aweme.splash.SplashActivity";
        } else {
            str = "com.ss.android.ugc.aweme.splash.PadIconSplashActivity";
        }
        packageManager.setComponentEnabledSetting(new ComponentName(context, str), 1, 1);
        if (z) {
            str2 = "com.ss.android.ugc.aweme.splash.PadIconSplashActivity";
        }
        packageManager.setComponentEnabledSetting(new ComponentName(context, str2), 2, 1);
        b = null;
        c = null;
        return true;
    }
}
