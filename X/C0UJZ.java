package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.event.HideNoticeType;

/* renamed from: X.0UJZ, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UJZ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[HideNoticeType.values().length];
        try {
            iArr[HideNoticeType.COMMENT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.vh.hol1.ProfileAwemeHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[HideNoticeType.DIGG.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.tab2.vh.hol1.ProfileAwemeHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[HideNoticeType.ALL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pr.tab2.vh.hol1.ProfileAwemeHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
