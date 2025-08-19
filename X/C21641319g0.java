package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.anchor.framework.util.animation.StrategyTypeEnum;

/* renamed from: X.19g0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public /* synthetic */ class C21641319g0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[StrategyTypeEnum.values().length];
        try {
            iArr[StrategyTypeEnum.ShowAfterMilliSeconds.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.uti.ani1.AbsAnchorAnimation$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[StrategyTypeEnum.ShowAfterWatchFullVideo.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.an.fra1.uti.ani1.AbsAnchorAnimation$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[StrategyTypeEnum.ManualControl.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.an.fra1.uti.ani1.AbsAnchorAnimation$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
