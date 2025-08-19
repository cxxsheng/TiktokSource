package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.alog.middleware.ALogService;

/* renamed from: X.0IDv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C467240IDv implements InterfaceC21656119iO {
    @Override // X.InterfaceC21656119iO
    public final void d(String str) {
        try {
            ALogService.dSafely("AppLog", str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.uti.TLog$ALogServiceImpl", "d", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC21656119iO
    public final void i(String str) {
        try {
            ALogService.LIZLLL("AppLog", str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.uti.TLog$ALogServiceImpl", "i", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC21656119iO
    public final void v(String str) {
        try {
            ALogService.LJFF("AppLog", str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.uti.TLog$ALogServiceImpl", "v", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC21656119iO
    public final void e(String str, Throwable th) {
        try {
            ALogService.LIZIZ("AppLog", str, th);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.com.uti.TLog$ALogServiceImpl", "e", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC21656119iO
    public final void w(String str, Throwable th) {
        try {
            ALogService.LJII("AppLog", str, th);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.com.uti.TLog$ALogServiceImpl", "w", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
