package X;

import com.bytedance.android.latch.internal.perf.LatchPerfMetricCollector;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0pzo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1537210pzo {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LatchPerfMetricCollector.PerfPoints.values().length];
        try {
            iArr[LatchPerfMetricCollector.PerfPoints.HANDLE_SCHEME_INIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.lat.in.per1.LatchPerfMetricCollector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LatchPerfMetricCollector.PerfPoints.LATCH_START.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.lat.in.per1.LatchPerfMetricCollector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LatchPerfMetricCollector.PerfPoints.WORKER_READY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.lat.in.per1.LatchPerfMetricCollector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LatchPerfMetricCollector.PerfPoints.FILES_LOADED.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.lat.in.per1.LatchPerfMetricCollector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LatchPerfMetricCollector.PerfPoints.EVALUATE_LATCH_INIT_START.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.lat.in.per1.LatchPerfMetricCollector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LatchPerfMetricCollector.PerfPoints.EVALUATE_PREFETCH_START.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.lat.in.per1.LatchPerfMetricCollector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LatchPerfMetricCollector.PerfPoints.EVALUATE_PREFETCH_END.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.a.lat.in.per1.LatchPerfMetricCollector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LatchPerfMetricCollector.PerfPoints.ATTACH_START.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.a.lat.in.per1.LatchPerfMetricCollector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LatchPerfMetricCollector.PerfPoints.ATTACH_CALLBACK_START.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.a.lat.in.per1.LatchPerfMetricCollector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LatchPerfMetricCollector.PerfPoints.ATTACH_CALLBACK_END.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.a.lat.in.per1.LatchPerfMetricCollector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LatchPerfMetricCollector.PerfPoints.ATTACH_CALLBACK_END_TIME.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.b.a.lat.in.per1.LatchPerfMetricCollector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LatchPerfMetricCollector.PerfPoints.JSB_INIT.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.b.a.lat.in.per1.LatchPerfMetricCollector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LatchPerfMetricCollector.PerfPoints.JSB_END.ordinal()] = 13;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.b.a.lat.in.per1.LatchPerfMetricCollector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LatchPerfMetricCollector.PerfPoints.SEND_JS_EVENT.ordinal()] = 14;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.b.a.lat.in.per1.LatchPerfMetricCollector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LatchPerfMetricCollector.PerfPoints.RECEIVE_JS_EVENT.ordinal()] = 15;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.b.a.lat.in.per1.LatchPerfMetricCollector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
