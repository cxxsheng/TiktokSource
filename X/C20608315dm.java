package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.openplatform.ui.AuthPageDialog;

/* renamed from: X.15dm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public /* synthetic */ class C20608315dm {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AuthPageDialog.AuthPageShowType.values().length];
        try {
            iArr[AuthPageDialog.AuthPageShowType.LYNX_AUTH_PAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ui.AuthPageDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AuthPageDialog.AuthPageShowType.HIGH_RISK_PAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.ui.AuthPageDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AuthPageDialog.AuthPageShowType.NATIVE_AUTH_PAGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.o.ui.AuthPageDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
