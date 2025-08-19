package X;

import com.bytedance.bdturing.EventReport;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0WJJ, reason: invalid class name */
/* loaded from: classes14.dex */
public /* synthetic */ class C0WJJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EventReport.CloseType.values().length];
        LIZ = iArr;
        try {
            iArr[EventReport.CloseType.CLOSE_REASON_PAGE_LOAD_FAILED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.BdTuringQaSmsVerifyActivity$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[EventReport.CloseType.CLOSE_REASON_BACK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bdt.BdTuringQaSmsVerifyActivity$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[EventReport.CloseType.CLOSE_REASON_APP.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bdt.BdTuringQaSmsVerifyActivity$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
