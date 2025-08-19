package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.ec.host.api.info.IECHostAppInfo;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.service.ECMallBootService;
import com.ss.android.ugc.aweme.commerce.service.mall.IECMallBootService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DUh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2260841DUh implements InterfaceC589760Mxv {
    public static final C2260841DUh LIZ = new C2260841DUh();
    public static final IECHostAppInfo LIZIZ;
    public static volatile boolean LIZJ;
    public static volatile boolean LIZLLL;

    @Override // X.InterfaceC589760Mxv
    public final Activity LIZJ() {
        return LIZIZ.getActivityByLevel(0);
    }

    @Override // X.InterfaceC589760Mxv
    public final String getAppId() {
        return LIZIZ.getAppId();
    }

    @Override // X.InterfaceC589760Mxv
    public final String getAppName() {
        return LIZIZ.getAppName();
    }

    @Override // X.InterfaceC589760Mxv
    public final String getAppVersion() {
        return LIZIZ.getAppVersion();
    }

    @Override // X.InterfaceC589760Mxv
    public final String getAppVersionName() {
        return LIZIZ.getAppVersionName();
    }

    @Override // X.InterfaceC589760Mxv
    public final Context getApplicationContext() {
        return LIZIZ.getApplicationContext();
    }

    @Override // X.InterfaceC589760Mxv
    public final String getChannel() {
        return LIZIZ.getChannel();
    }

    @Override // X.InterfaceC589760Mxv
    public final Float getCurrentFontScale() {
        return LIZIZ.getCurrentFontScale();
    }

    @Override // X.InterfaceC589760Mxv
    public final String getServerDeviceId() {
        return LIZIZ.getServerDeviceId();
    }

    @Override // X.InterfaceC589760Mxv
    public final String getUpdateVersionCode() {
        return LIZIZ.getUpdateVersionCode();
    }

    @Override // X.InterfaceC589760Mxv
    public final boolean isDebug() {
        return LIZIZ.isDebug();
    }

    @Override // X.InterfaceC589760Mxv
    public final boolean isLocalTest() {
        return LIZIZ.isLocalTest();
    }

    @Override // X.InterfaceC589760Mxv
    public final boolean isNightMode() {
        return LIZIZ.isNightMode();
    }

    @Override // X.InterfaceC589760Mxv
    public final boolean LIZLLL() {
        C2260831DUg.LIZ.getClass();
        C2260831DUg.LIZ();
        return false;
    }

    @Override // X.InterfaceC589760Mxv
    public final Long LJ() {
        return Long.valueOf(C616680O0p.LIZLLL());
    }

    @Override // X.InterfaceC589760Mxv
    public final Long LJFF() {
        RouteMonitorManager.LJIIJJI.getClass();
        return Long.valueOf(RouteMonitorManager.LJ);
    }

    static {
        Object service = ECSdk.INSTANCE.getService(IECHostService.class);
        Intrinsics.checkNotNull(service);
        LIZIZ = ((IECHostService) service).getIECHostAppInfo();
    }

    @Override // X.InterfaceC589760Mxv
    public final boolean isPPE() {
        LocalTestApi localTestApi = (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class);
        if (localTestApi != null) {
            return localTestApi.enablePpe();
        }
        return false;
    }

    @Override // X.InterfaceC589760Mxv
    public final boolean LIZ() {
        Object objCreateFailure;
        boolean z;
        if (LIZJ) {
            return true;
        }
        try {
            IECMallBootService iECMallBootServiceLJI = ECMallBootService.LJI();
            if (iECMallBootServiceLJI != null && !iECMallBootServiceLJI.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            LIZJ = !z;
            objCreateFailure = Boolean.valueOf(LIZJ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.hos1.inf7.hyb16", "islogsta1pre8", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool == null) {
            return true;
        }
        return bool.booleanValue();
    }

    @Override // X.InterfaceC589760Mxv
    public final boolean LIZIZ() {
        Object objCreateFailure;
        boolean z;
        if (LIZLLL) {
            return true;
        }
        try {
            IECMallBootService iECMallBootServiceLJI = ECMallBootService.LJI();
            if (iECMallBootServiceLJI != null && !iECMallBootServiceLJI.LIZIZ()) {
                z = true;
            } else {
                z = false;
            }
            LIZLLL = !z;
            objCreateFailure = Boolean.valueOf(LIZLLL);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.hos1.inf7.hyb16", "isnetppre8", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool == null) {
            return true;
        }
        return bool.booleanValue();
    }
}
