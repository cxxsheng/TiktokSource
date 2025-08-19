package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.hybrid.LynxLoadStatus;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.126x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public /* synthetic */ class C197448126x {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LynxLoadStatus.values().length];
        try {
            iArr[LynxLoadStatus.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.pro6.lau.CGEnjoyPlayProvider$panelShowObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LynxLoadStatus.FAILED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.g.cl.pro6.lau.CGEnjoyPlayProvider$panelShowObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
