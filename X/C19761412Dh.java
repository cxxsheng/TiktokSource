package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.core.ISCXGameProxy;

/* renamed from: X.12Dh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public /* synthetic */ class C19761412Dh {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ISCXGameProxy.State.values().length];
        try {
            iArr[ISCXGameProxy.State.INITIALIZED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.world.SCEngineLoader$preloadSCEnv$1$onSuccess$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ISCXGameProxy.State.RELEASED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ham.im.world.SCEngineLoader$preloadSCEnv$1$onSuccess$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ISCXGameProxy.State.ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ham.im.world.SCEngineLoader$preloadSCEnv$1$onSuccess$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ISCXGameProxy.State.PRELOADED.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ham.im.world.SCEngineLoader$preloadSCEnv$1$onSuccess$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
