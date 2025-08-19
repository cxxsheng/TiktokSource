package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.school.campus2023.popview.CampusFuncCardDialogTask;

/* renamed from: X.11FZ, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class C11FZ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CampusFuncCardDialogTask.Scene.values().length];
        try {
            iArr[CampusFuncCardDialogTask.Scene.CAMPUS_CERTIFICATION.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.cam21.pop1.CampusFuncCardDialogTask$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CampusFuncCardDialogTask.Scene.PUBLICATION_COMPLETED_LANDING_FAMILIAR_OR_FOLLOW_TAB.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sch.cam21.pop1.CampusFuncCardDialogTask$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CampusFuncCardDialogTask.Scene.ENTER_CAMPUS_DETAIL_PAGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sch.cam21.pop1.CampusFuncCardDialogTask$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
