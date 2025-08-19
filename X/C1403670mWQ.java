package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel;

/* renamed from: X.0mWQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1403670mWQ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IMomentPageFloorViewModel.FLOOR.values().length];
        try {
            iArr[IMomentPageFloorViewModel.FLOOR.PAGE_FIRST_FLOOR.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom1.pag.com3.MomentPullWidgetComponent$listenerFloorContentChange$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMomentPageFloorViewModel.FLOOR.PAGE_SEC_FLOOR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.clo.mom1.pag.com3.MomentPullWidgetComponent$listenerFloorContentChange$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
