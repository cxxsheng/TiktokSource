package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.simreporterdt.service.ISimAntiLostService;

/* renamed from: X.0jYu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public /* synthetic */ class C1289890jYu {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ISimAntiLostService.Status.values().length];
        LIZ = iArr;
        try {
            iArr[ISimAntiLostService.Status.VALID_STATUS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.se.SimAntiLostServiceImpl$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ISimAntiLostService.Status.USING_STATUS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sim3.se.SimAntiLostServiceImpl$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
