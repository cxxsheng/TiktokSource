package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.payment.util.AdChargeMonitor;

/* renamed from: X.1AA8, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1AA8 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AdChargeMonitor.SuccessType.values().length];
        try {
            iArr[AdChargeMonitor.SuccessType.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.mon.PlayletADMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AdChargeMonitor.SuccessType.SUCCESS_SHOW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pay.mon.PlayletADMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AdChargeMonitor.SuccessType.SUCCESS_COMPLETE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pay.mon.PlayletADMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AdChargeMonitor.SuccessType.SUCCESS_CLOSE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.pay.mon.PlayletADMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
