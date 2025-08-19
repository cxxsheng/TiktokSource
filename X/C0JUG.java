package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ipc.IPCLiveOptAB;
import com.ss.android.ugc.aweme.ipc.IPCOpt;
import com.ss.android.ugc.aweme.ipc.LiveIPCMonitor;

/* renamed from: X.0JUG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JUG {
    public static boolean LIZ(Context context) {
        boolean zLIZIZ = false;
        if (!IPCLiveOptAB.INSTANCE.optGetRunningProcesses()) {
            if (context == null) {
                return false;
            }
            try {
                zLIZIZ = LIZIZ(context, context.getPackageName());
                return zLIZIZ;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ut.app93", "com_bytedance_android_livesdk_utils_AppUtils__isAppForeground$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                return zLIZIZ;
            }
        }
        boolean zIsAppForeground = LiveIPCMonitor.isAppForeground();
        if (IPCOpt.needCheck()) {
            if (context != null) {
                try {
                    zLIZIZ = LIZIZ(context, context.getPackageName());
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.li.ut.app93", "com_bytedance_android_livesdk_utils_AppUtils__isAppForeground$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            IPCOpt.compareOpt("process", String.valueOf(zLIZIZ), String.valueOf(zIsAppForeground));
        }
        return zIsAppForeground;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(android.content.Context r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0JUG.LIZIZ(android.content.Context, java.lang.String):boolean");
    }
}
