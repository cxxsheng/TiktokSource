package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgLynxToastEventType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.128u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public /* synthetic */ class C197497128u {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CgLynxToastEventType.values().length];
        try {
            iArr[CgLynxToastEventType.SHOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.js.CgLynxToastEventMethod$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CgLynxToastEventType.HIDE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.g.cl.js.CgLynxToastEventMethod$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
