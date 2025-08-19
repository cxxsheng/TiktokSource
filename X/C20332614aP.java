package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.interfaze.ILogger;
import com.ss.android.agilelogger.ALog;

/* renamed from: X.14aP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20332614aP {
    public static ILogger LIZ = new ILogger() { // from class: X.0HzD
        @Override // com.bytedance.sync.interfaze.ILogger
        public final void d(String str) {
            try {
                ALog.i("SyncSDKLog", str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sy.log3.ALogger", "d", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }

        @Override // com.bytedance.sync.interfaze.ILogger
        public final void e(String str) {
            try {
                ALog.e("SyncSDKLog", str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sy.log3.ALogger", "e", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }

        @Override // com.bytedance.sync.interfaze.ILogger
        public final void i(String str) {
            try {
                ALog.i("SyncSDKLog", str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sy.log3.ALogger", "i", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }

        @Override // com.bytedance.sync.interfaze.ILogger
        public final void v(String str) {
            try {
                ALog.v("SyncSDKLog", str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sy.log3.ALogger", "v", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    };

    public static void LIZ(String str) {
        ILogger iLogger = LIZ;
        if (iLogger != null) {
            iLogger.d(str);
        }
    }

    public static void LIZIZ(String str) {
        ILogger iLogger = LIZ;
        if (iLogger != null) {
            iLogger.e(str);
        }
    }

    public static void LIZJ(String str) {
        ILogger iLogger = LIZ;
        if (iLogger != null) {
            iLogger.i(str);
        }
    }

    public static void LIZLLL(String str) {
        ILogger iLogger = LIZ;
        if (iLogger != null) {
            iLogger.v(str);
        }
    }
}
