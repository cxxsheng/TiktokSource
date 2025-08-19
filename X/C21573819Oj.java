package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.ui.TimerController;

/* renamed from: X.19Oj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public /* synthetic */ class C21573819Oj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TimerController.STRATEGY.values().length];
        try {
            iArr[TimerController.STRATEGY.FORCE_PAUSE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.det2.ui.BasePendantPresenter$timerController$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TimerController.STRATEGY.FORCE_PROGRESS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ad.f.det2.ui.BasePendantPresenter$timerController$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TimerController.STRATEGY.DEFAULT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ad.f.det2.ui.BasePendantPresenter$timerController$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
