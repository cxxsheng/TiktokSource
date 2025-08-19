package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.model.ActivityLifecycleState;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1271, reason: invalid class name */
/* loaded from: classes35.dex */
public /* synthetic */ class AnonymousClass1271 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ActivityLifecycleState.values().length];
        try {
            iArr[ActivityLifecycleState.ON_RESUME.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.pro6.CGContainerStateProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActivityLifecycleState.ON_STOP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.g.cl.pro6.CGContainerStateProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
