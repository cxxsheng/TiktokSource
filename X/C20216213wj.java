package X;

import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.13wj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20216213wj implements ECLogService.ECLogger {
    public final C20216113wi LIZ = new C20216113wi();

    @Override // com.bytedance.android.ec.sdk.log.ILogger
    public final void d(String str) {
        try {
            this.LIZ.d(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.sd.log.ECLogService$ecLogger$1", "d", "java/lang/Exception", ProfileManager.VERSION);
            C618060O5x.LIZIZ(e);
        }
    }

    @Override // com.bytedance.android.ec.sdk.log.ILogger
    public final void i(String str) {
        try {
            this.LIZ.i(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.sd.log.ECLogService$ecLogger$1", "i", "java/lang/Exception", ProfileManager.VERSION);
            C618060O5x.LIZIZ(e);
        }
    }

    @Override // com.bytedance.android.ec.sdk.log.ILogger
    public final void v(String str) {
        try {
            this.LIZ.v(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.sd.log.ECLogService$ecLogger$1", "v", "java/lang/Exception", ProfileManager.VERSION);
            C618060O5x.LIZIZ(e);
        }
    }

    @Override // com.bytedance.android.ec.sdk.log.ILogger
    public final void e(String str, Throwable th) {
        try {
            this.LIZ.e(str, th);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.sd.log.ECLogService$ecLogger$1", "e", "java/lang/Exception", ProfileManager.VERSION);
            C618060O5x.LIZIZ(e);
        }
    }

    @Override // com.bytedance.android.ec.sdk.log.ILogger
    public final void w(String str, Throwable th) {
        try {
            this.LIZ.w(str, th);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.sd.log.ECLogService$ecLogger$1", "w", "java/lang/Exception", ProfileManager.VERSION);
            C618060O5x.LIZIZ(e);
        }
    }
}
