package X;

import com.bytedance.crash.monitor.MonitorManager;

/* renamed from: X.0iu8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264610iu8 {
    public static long LIZ = 8000;
    public static long LIZIZ = 500;
    public static boolean LIZJ;
    public static InterfaceC1264810iuS LIZLLL = new InterfaceC1264810iuS() { // from class: X.0iuK
    };
    public static boolean LJ = true;
    public static boolean LJFF = true;

    public static boolean LIZ() {
        if (LIZJ && LIZIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        String channel;
        C1265600ivj appMonitor = MonitorManager.getAppMonitor();
        if (appMonitor == null || (channel = appMonitor.getChannel()) == null || !channel.contains("test_crash")) {
            return false;
        }
        return true;
    }
}
