package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0CKX, reason: invalid class name */
/* loaded from: classes52.dex */
public /* synthetic */ class C0CKX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveTracingMonitor.EventType.values().length];
        try {
            iArr[LiveTracingMonitor.EventType.SERVER_API_CALL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.api.ful8.CommonFullLinkMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveTracingMonitor.EventType.MESSAGE_RECEIVED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.api.ful8.CommonFullLinkMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveTracingMonitor.EventType.SDK_INTERFACE_CALL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.liv1.api.ful8.CommonFullLinkMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveTracingMonitor.EventType.SDK_CALLBACK.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.l.liv1.api.ful8.CommonFullLinkMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveTracingMonitor.EventType.BUSSINESS_API_CALL.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.l.liv1.api.ful8.CommonFullLinkMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
