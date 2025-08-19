package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.school.SchoolCircleBtnType;

/* renamed from: X.0ULX, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0ULX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SchoolCircleBtnType.values().length];
        try {
            iArr[SchoolCircleBtnType.EDIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.SchoolPublishService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SchoolCircleBtnType.PUBLISH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sch.SchoolPublishService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
