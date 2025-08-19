package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;

/* renamed from: X.0T8C, reason: invalid class name */
/* loaded from: classes11.dex */
public /* synthetic */ class C0T8C {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InfiniNextApi.LeaveEditEvent.values().length];
        try {
            iArr[InfiniNextApi.LeaveEditEvent.TO_PUBLISH_PAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.xbi.CreationXBizEditComponent$watchNewEvents$5$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniNextApi.LeaveEditEvent.TO_QUICK_PUBLISH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.xbi.CreationXBizEditComponent$watchNewEvents$5$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniNextApi.LeaveEditEvent.TO_NORMAL_PUBLISH.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.xbi.CreationXBizEditComponent$watchNewEvents$5$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniNextApi.LeaveEditEvent.TO_SAVE_EDIT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.inf.xbi.CreationXBizEditComponent$watchNewEvents$5$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
