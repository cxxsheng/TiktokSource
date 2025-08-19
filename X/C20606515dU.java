package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.openplatform.auth.ui.AuthViewMode;

/* renamed from: X.15dU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public /* synthetic */ class C20606515dU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AuthViewMode.values().length];
        try {
            iArr[AuthViewMode.MODE_ORIGIN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.aut.ui.AuthFollowItemView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AuthViewMode.MODE_ORIGIN_HALF.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.aut.ui.AuthFollowItemView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AuthViewMode.MODE_NEW_A.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.o.aut.ui.AuthFollowItemView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AuthViewMode.MODE_NEW_A_HALF.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.o.aut.ui.AuthFollowItemView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AuthViewMode.MODE_NEW_B.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.o.aut.ui.AuthFollowItemView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AuthViewMode.MODE_NEW_B_HALF.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.o.aut.ui.AuthFollowItemView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
