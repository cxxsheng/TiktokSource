package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService;

/* renamed from: X.0mXe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1404430mXe {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IMomentPageShareAnimService.TransitionScene.values().length];
        try {
            iArr[IMomentPageShareAnimService.TransitionScene.FAMILIAR_SKYLINE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.ani2.MomentPageShareAnimServiceImp$MomentPageEventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMomentPageShareAnimService.TransitionScene.IM_SKYLINE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.clo.mom.ani2.MomentPageShareAnimServiceImp$MomentPageEventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMomentPageShareAnimService.TransitionScene.NOTIFICATION.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.clo.mom.ani2.MomentPageShareAnimServiceImp$MomentPageEventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMomentPageShareAnimService.TransitionScene.IM_SESSION_AND_CHAT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.clo.mom.ani2.MomentPageShareAnimServiceImp$MomentPageEventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
