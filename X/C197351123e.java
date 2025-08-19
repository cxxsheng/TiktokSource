package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxFallBackType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.123e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public /* synthetic */ class C197351123e {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CGLynxFallBackType.values().length];
        try {
            iArr[CGLynxFallBackType.SHOW_RETRY_PAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.hy.CGLynxViewManager$createAttachLynxViewListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
