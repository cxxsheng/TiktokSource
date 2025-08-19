package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0WvG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C842910WvG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FullScreenPlayerUserGuidePresenter.Alignment.values().length];
        try {
            iArr[FullScreenPlayerUserGuidePresenter.Alignment.CENTER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.cou6.vi.ges.gu.FullScreenPlayerUserGuidePresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FullScreenPlayerUserGuidePresenter.Alignment.START.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.cla.cou6.vi.ges.gu.FullScreenPlayerUserGuidePresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FullScreenPlayerUserGuidePresenter.Alignment.END.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.cla.cou6.vi.ges.gu.FullScreenPlayerUserGuidePresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
