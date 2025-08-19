package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxContainerLevel;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxUILevel;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CgLynxLayoutGravity;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.126E, reason: invalid class name */
/* loaded from: classes35.dex */
public /* synthetic */ class C126E {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;

    static {
        int[] iArr = new int[CGLynxUILevel.values().length];
        try {
            iArr[CGLynxUILevel.DIALOG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.hy.CGLynxViewManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CGLynxUILevel.VIEW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.g.cl.hy.CGLynxViewManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CGLynxUILevel.FULLSCREEN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.g.cl.hy.CGLynxViewManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[CGLynxContainerLevel.values().length];
        try {
            iArr2[CGLynxContainerLevel.OVERLAY_VIEW_LAYER.ordinal()] = 1;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.g.cl.hy.CGLynxViewManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[CGLynxContainerLevel.GAME_PLAY_LAYER.ordinal()] = 2;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.g.cl.hy.CGLynxViewManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[CGLynxContainerLevel.CLOUD_CONTAINER_TOP_LAYER.ordinal()] = 3;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.g.cl.hy.CGLynxViewManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[CGLynxContainerLevel.INIT_CONTAINER_TOP_LAYER.ordinal()] = 4;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.g.cl.hy.CGLynxViewManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
        int[] iArr3 = new int[CgLynxLayoutGravity.values().length];
        try {
            iArr3[CgLynxLayoutGravity.START.ordinal()] = 1;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.g.cl.hy.CGLynxViewManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[CgLynxLayoutGravity.CENTER.ordinal()] = 2;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.g.cl.hy.CGLynxViewManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[CgLynxLayoutGravity.END.ordinal()] = 3;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.g.cl.hy.CGLynxViewManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZJ = iArr3;
    }
}
