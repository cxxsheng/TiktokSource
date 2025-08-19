package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ecg_engine.api.trace.StatusCode;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1AAM, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1AAM {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[StatusCode.values().length];
        LIZ = iArr;
        try {
            iArr[StatusCode.UNSET.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ecg_engine.sd.tra2.dat.ImmutableStatusData$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[StatusCode.OK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ecg_engine.sd.tra2.dat.ImmutableStatusData$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[StatusCode.ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ecg_engine.sd.tra2.dat.ImmutableStatusData$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
