package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pia.core.tracing.EventName;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1GCG, reason: invalid class name */
/* loaded from: classes47.dex */
public /* synthetic */ class C1GCG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EventName.values().length];
        LIZ = iArr;
        try {
            iArr[EventName.NavigateStart.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.pi.co.TracingAdapter$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[EventName.WorkerEnvironmentInitializeStart.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.pi.co.TracingAdapter$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[EventName.WorkerEnvironmentInitializeEnd.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.pi.co.TracingAdapter$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[EventName.WorkerScriptRequestStart.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.pi.co.TracingAdapter$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[EventName.WorkerScriptRequestEnd.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.pi.co.TracingAdapter$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[EventName.WorkerExecuteStart.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.pi.co.TracingAdapter$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
