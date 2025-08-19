package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.krouter.config.PageTransitionType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0FYD, reason: invalid class name */
/* loaded from: classes54.dex */
public /* synthetic */ class C0FYD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PageTransitionType.values().length];
        try {
            iArr[PageTransitionType.BottomSlide.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.KMPHostActivity$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PageTransitionType.NONE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.KMPHostActivity$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
