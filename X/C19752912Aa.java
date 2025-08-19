package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.jsb.FloatViewEventType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.12Aa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public /* synthetic */ class C19752912Aa {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FloatViewEventType.values().length];
        try {
            iArr[FloatViewEventType.INIT_CONTAINER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatViewEventType.CHANGE_CONTAINER_SIZE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatViewEventType.CHANGE_DRAG_STATE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatViewEventType.SHOW_CONTAINER.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatViewEventType.HIDE_CONTAINER.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatViewEventType.SHOW_FUNCTION_PANEL.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatViewEventType.CLOSE_FUNCTION_PANEL.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatViewEventType.EXPAND_CONTAINER.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatViewEventType.EXIT_CLOUD_GAME.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatViewEventType.IS_SHOW_ANNOUNCEMENT_DIALOG.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatViewEventType.FOLD_CONTAINER.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatViewEventType.RESET_CONTAINER.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
