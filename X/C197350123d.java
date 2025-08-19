package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxFallBackType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.123d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public /* synthetic */ class C197350123d {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CGLynxFallBackType.values().length];
        try {
            iArr[CGLynxFallBackType.CLOSE_PAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.hy.CGLynxDialog$attachLynxViewListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CGLynxFallBackType.SHOW_RETRY_PAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.g.cl.hy.CGLynxDialog$attachLynxViewListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
