package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.providerv2.monitor.CGQueueMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.126l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public /* synthetic */ class C197436126l {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CGQueueMonitor.QueueAction.values().length];
        try {
            iArr[CGQueueMonitor.QueueAction.START_QUEUE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.pro6.mon.CGQueueMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CGQueueMonitor.QueueAction.BACKEND_QUEUE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.g.cl.pro6.mon.CGQueueMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CGQueueMonitor.QueueAction.SUCCESS_QUEUE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.g.cl.pro6.mon.CGQueueMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CGQueueMonitor.QueueAction.CANCEL_QUEUE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.g.cl.pro6.mon.CGQueueMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CGQueueMonitor.QueueAction.MISS_QUEUE_PUSH.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.g.cl.pro6.mon.CGQueueMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
