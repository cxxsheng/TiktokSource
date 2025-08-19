package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.simreporterdt.service.ISimConvergeService;

/* renamed from: X.13af, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public /* synthetic */ class C20079413af {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ISimConvergeService.EventName.values().length];
        LIZ = iArr;
        try {
            iArr[ISimConvergeService.EventName.VIDEO_REQUEST.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.se.SimConvergeServiceImpl$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ISimConvergeService.EventName.VIDEO_PLAY_QUALITY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sim3.se.SimConvergeServiceImpl$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ISimConvergeService.EventName.VIDEO_REQUEST_RESPONSE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sim3.se.SimConvergeServiceImpl$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
