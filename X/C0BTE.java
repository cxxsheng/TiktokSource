package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.tab.HotTabColorType;

/* renamed from: X.0BTE, reason: invalid class name */
/* loaded from: classes52.dex */
public /* synthetic */ class C0BTE {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[HotTabColorType.values().length];
        try {
            iArr[HotTabColorType.LIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.tab.HotTabLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[HotTabColorType.LIGHT_WITH_PIC.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.hot.hot1.tab.HotTabLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[HotTabColorType.DARK.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.hot.hot1.tab.HotTabLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
