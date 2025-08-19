package X;

import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationExitInfo;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iTF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247940iTF implements InterfaceC1248070iTS {
    public static final C1247940iTF LIZ = new C1247940iTF();

    @Override // X.InterfaceC1248070iTS
    public final void onNewSettings(C1248410iU0 c1248410iU0) {
        C1247330iSG c1247330iSG;
        Object systemService;
        String str;
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
                Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
                Application application = heliosEnvImpl.LJIIJ;
                Intrinsics.checkExpressionValueIsNotNull(application, "HeliosEnvImpl.get().application");
                if (C713302jg.LIZ(application) && (c1247330iSG = C1247690iSq.LIZIZ) != null && c1247330iSG.LJ) {
                    HeliosEnvImpl heliosEnvImpl2 = HeliosEnvImpl.get();
                    Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl2, "HeliosEnvImpl.get()");
                    Application application2 = heliosEnvImpl2.LJIIJ;
                    if (application2 != null && (systemService = application2.getSystemService("activity")) != null) {
                        List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) systemService).getHistoricalProcessExitReasons(application2.getPackageName(), 0, 1);
                        Intrinsics.checkExpressionValueIsNotNull(historicalProcessExitReasons, "(it as ActivityManager).…                        )");
                        ApplicationExitInfo applicationExitInfo = (ApplicationExitInfo) CollectionsKt___CollectionsKt.firstOrNull((List) historicalProcessExitReasons);
                        if (applicationExitInfo != null) {
                            switch (applicationExitInfo.getReason()) {
                                case 1:
                                    str = "EXIT_SELF";
                                    break;
                                case 2:
                                    str = "SIGNALED";
                                    break;
                                case 3:
                                    str = "LOW_MEMORY";
                                    break;
                                case 4:
                                    str = "APP CRASH(EXCEPTION)";
                                    break;
                                case 5:
                                    str = "APP CRASH(NATIVE)";
                                    break;
                                case 6:
                                    str = "ANR";
                                    break;
                                case 7:
                                    str = "INITIALIZATION FAILURE";
                                    break;
                                case 8:
                                    str = "PERMISSION CHANGE";
                                    break;
                                case 9:
                                    str = "EXCESSIVE RESOURCE USAGE";
                                    break;
                                case 10:
                                    str = "USER REQUESTED";
                                    break;
                                case 11:
                                    str = "USER STOPPED";
                                    break;
                                case 12:
                                    str = "DEPENDENCY DIED";
                                    break;
                                case 13:
                                    str = "OTHER KILLS BY SYSTEM";
                                    break;
                                default:
                                    str = "UNKNOWN";
                                    break;
                            }
                            C1247720iSt c1247720iStLIZLLL = C1247720iSt.LIZLLL("helios_app_exit_reason");
                            c1247720iStLIZLLL.LIZ(str, MiPushCommandMessage.KEY_REASON);
                            C1247580iSf.LIZIZ(c1247720iStLIZLLL);
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.sd.appexit.AppExitReasonManager", "onNewSettings", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
