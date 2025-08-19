package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kite_device.constants.WorkerStatusEnum;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0I5n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public /* synthetic */ class C465080I5n {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[WorkerStatusEnum.values().length];
        LIZ = iArr;
        try {
            iArr[WorkerStatusEnum.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.co.DispatcherService$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[WorkerStatusEnum.SUCCESS_NOT_BEEN_REACHED_POLLING_TIME.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.kite_device.co.DispatcherService$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[WorkerStatusEnum.ERROR_NET_NOT_READY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.kite_device.co.DispatcherService$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[WorkerStatusEnum.ERROR_RETRY.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.kite_device.co.DispatcherService$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[WorkerStatusEnum.ERROR_RETRY_COUNT_UPPER_LIMIT.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.kite_device.co.DispatcherService$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[WorkerStatusEnum.ERROR_WORKER_EXECUTE_EXCEPTION.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.kite_device.co.DispatcherService$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[WorkerStatusEnum.NO_RETRY.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.kite_device.co.DispatcherService$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[WorkerStatusEnum.ERROR_MONITOR_NETWORK_STATUS.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.kite_device.co.DispatcherService$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
