package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.debug.AntiAddictionDebugActivity;

/* renamed from: X.0kJA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1318570kJA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AntiAddictionDebugActivity.Type.values().length];
        try {
            iArr[AntiAddictionDebugActivity.Type.TeenMode.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.AntiAddictionDebugActivity$onCreate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AntiAddictionDebugActivity.Type.AntiAddiction.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com6.pro1.ant.ui.deb.AntiAddictionDebugActivity$onCreate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AntiAddictionDebugActivity.Type.Old.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com6.pro1.ant.ui.deb.AntiAddictionDebugActivity$onCreate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
