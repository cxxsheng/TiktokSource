package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.dtrait.model.DTraitLogLevel;

/* renamed from: X.0IAk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public /* synthetic */ class C466350IAk {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DTraitLogLevel.values().length];
        LIZ = iArr;
        try {
            iArr[DTraitLogLevel.DEBUG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.ut.DTraitTraceUtil$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[DTraitLogLevel.WARN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.dev4.dtrait.ut.DTraitTraceUtil$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[DTraitLogLevel.ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.dev4.dtrait.ut.DTraitTraceUtil$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
