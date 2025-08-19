package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0iu7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264600iu7 {
    public static volatile boolean LIZ = true;

    public static void LIZ(File file, CrashType crashType) {
        List<C1264760iuN> list;
        C1265600ivj appMonitor = MonitorManager.getAppMonitor();
        if (appMonitor != null && LIZ) {
            try {
                C1264590iu6 userDataCenter = appMonitor.getUserDataCenter();
                synchronized (userDataCenter.LJFF) {
                    list = userDataCenter.LJFF.getList(crashType);
                }
                Iterator<C1264760iuN> it = list.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(crashType);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.dumper.CustomFile", "dum", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
