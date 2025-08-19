package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0CKe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final /* synthetic */ class C316010CKe {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[LiveTracingMonitorKt.EventModule.values().length];
        try {
            iArr[LiveTracingMonitorKt.EventModule.PK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.LiveTracingMonitorKtKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveTracingMonitorKt.EventModule.MULTI_LINKER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.co.mon.LiveTracingMonitorKtKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveTracingMonitorKt.EventModule.MEDIA_MULTI_LINKER.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.co.mon.LiveTracingMonitorKtKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveTracingMonitorKt.EventModule.SCREEN_LINKER.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.l.co.mon.LiveTracingMonitorKtKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[LiveTracingMonitorKt.EventType.values().length];
        try {
            iArr2[LiveTracingMonitorKt.EventType.BUSSINESS_API_CALL.ordinal()] = 1;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.l.co.mon.LiveTracingMonitorKtKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[LiveTracingMonitorKt.EventType.SERVER_API_CALL.ordinal()] = 2;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.l.co.mon.LiveTracingMonitorKtKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[LiveTracingMonitorKt.EventType.MESSAGE_RECEIVED.ordinal()] = 3;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.a.l.co.mon.LiveTracingMonitorKtKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[LiveTracingMonitorKt.EventType.SDK_INTERFACE_CALL.ordinal()] = 4;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.a.l.co.mon.LiveTracingMonitorKtKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[LiveTracingMonitorKt.EventType.SDK_CALLBACK.ordinal()] = 5;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.a.l.co.mon.LiveTracingMonitorKtKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
