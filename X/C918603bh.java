package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule;

/* renamed from: X.03bh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public /* synthetic */ class C918603bh {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IFeedPauseModeBizModule.PositionType.values().length];
        try {
            iArr[IFeedPauseModeBizModule.PositionType.INTRO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pause_mode.fra1.f.FeedPauseModeModulesManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IFeedPauseModeBizModule.PositionType.BOTTOM_BAR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pause_mode.fra1.f.FeedPauseModeModulesManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IFeedPauseModeBizModule.PositionType.BOTTOM_TAB.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.pause_mode.fra1.f.FeedPauseModeModulesManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
