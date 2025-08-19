package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.legoImp.service.BootMessageScheduler;

/* renamed from: X.0j14, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public /* synthetic */ class C1268910j14 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BootMessageScheduler.WatchState.values().length];
        LIZ = iArr;
        try {
            iArr[BootMessageScheduler.WatchState.WATCH_ACTIVITY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.se.MainLooperOptService$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[BootMessageScheduler.WatchState.WATCH_ON_MEASURE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.le.se.MainLooperOptService$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[BootMessageScheduler.WatchState.WATCH_WINDOW_FOCUS_CHANGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.le.se.MainLooperOptService$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[BootMessageScheduler.WatchState.WATCH_ON_DRAW.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.le.se.MainLooperOptService$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[BootMessageScheduler.WatchState.WATCH_DEEPLINK_ACTIVITY.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.le.se.MainLooperOptService$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[BootMessageScheduler.WatchState.WATCH_TRY_PLAY.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.le.se.MainLooperOptService$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
