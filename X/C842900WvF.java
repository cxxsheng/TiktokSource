package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0WvF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C842900WvF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FullScreenPlayerUserGuidePresenter.GuideType.values().length];
        try {
            iArr[FullScreenPlayerUserGuidePresenter.GuideType.BRIGHTNESS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.cou6.vi.ges.gu.FullScreenPlayerUserGuidePresenter$GuideType$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FullScreenPlayerUserGuidePresenter.GuideType.VOLUME.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.cla.cou6.vi.ges.gu.FullScreenPlayerUserGuidePresenter$GuideType$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FullScreenPlayerUserGuidePresenter.GuideType.LONG_PRESS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.cla.cou6.vi.ges.gu.FullScreenPlayerUserGuidePresenter$GuideType$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FullScreenPlayerUserGuidePresenter.GuideType.DOUBLE_TAP.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ie.u.aw.cla.cou6.vi.ges.gu.FullScreenPlayerUserGuidePresenter$GuideType$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
