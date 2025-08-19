package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.widget.genericbtn.school.FeedSchoolBottomBtnType;

/* renamed from: X.0e7X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public /* synthetic */ class C1080720e7X {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeedSchoolBottomBtnType.values().length];
        try {
            iArr[FeedSchoolBottomBtnType.JOIN_SCHOOL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.gen10.sch.FeedBottomSchoolButtonActionPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedSchoolBottomBtnType.SHOOT_SCHOOL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.w.gen10.sch.FeedBottomSchoolButtonActionPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
