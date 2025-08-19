package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ScrollTarget;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Wyt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C845160Wyt {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ScrollTarget.values().length];
        try {
            iArr[ScrollTarget.CENTER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.les.pre68.lis.LessonListScrollPresenter$observerScrollTo$1$5$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ScrollTarget.TOP_NEXT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.cla.les.pre68.lis.LessonListScrollPresenter$observerScrollTo$1$5$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ScrollTarget.TOP_SELF.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.cla.les.pre68.lis.LessonListScrollPresenter$observerScrollTo$1$5$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
