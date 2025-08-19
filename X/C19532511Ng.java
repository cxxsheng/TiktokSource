package X;

import com.bytedance.android.gamecp.business.orderdownload.api.entity.GameOrderDownloadLaunchType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11Ng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public /* synthetic */ class C19532511Ng {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GameOrderDownloadLaunchType.values().length];
        try {
            iArr[GameOrderDownloadLaunchType.COLD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.lau1.GameOrderDownloadLauncherImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameOrderDownloadLaunchType.WARM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.orderdownload.lau1.GameOrderDownloadLauncherImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameOrderDownloadLaunchType.TIMER.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.g.bu.orderdownload.lau1.GameOrderDownloadLauncherImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameOrderDownloadLaunchType.WEB_SOCKET.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.g.bu.orderdownload.lau1.GameOrderDownloadLauncherImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
