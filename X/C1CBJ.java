package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.component.nativeview.video.Events$OnVideoLogicEvent;

/* renamed from: X.1CBJ, reason: invalid class name */
/* loaded from: classes43.dex */
public /* synthetic */ class C1CBJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Events$OnVideoLogicEvent.Action.values().length];
        try {
            iArr[Events$OnVideoLogicEvent.Action.PAUSE_BY_UI_CONTROLS_OR_GESTURE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.START_BY_UI_CONTROLS_OR_GESTURE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.SET_MUTE_BY_UI_CONTROLS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.SEEK_BY_UI_CONTROL_OR_GESTURE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.SET_SPEED_BY_UI_CONTROLS.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.ENTER_FULLSCREEN_BY_UI_CONTROLS.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.EXIT_FULLSCREEN_BY_UI_CONTROLS.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.PAUSE_BY_POSTER_RENDERED.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.PAUSE_BY_AD_POST.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.PAUSE_BY_AD_PRE.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.PAUSE_BY_BECOMING_NOISY.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.PAUSE_BY_LOSS_AUDIO_FOCUS.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.PAUSE_BY_OPERATE_CONTEXT.ordinal()] = 13;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.PAUSE_BY_PAGE.ordinal()] = 14;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.PAUSE_BY_SEEK_COMPLETE.ordinal()] = 15;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.PAUSE_BY_VISIBILITY_HIDE.ordinal()] = 16;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.PAUSE_BY_RENDER_START_CALLBACK.ordinal()] = 17;
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.START_BY_SEEK_COMPLETE.ordinal()] = 18;
        } catch (NoSuchFieldError e18) {
            CatcherTrace.reportThrowable(e18, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.START_BY_SETUP.ordinal()] = 19;
        } catch (NoSuchFieldError e19) {
            CatcherTrace.reportThrowable(e19, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.START_BY_AD_POST.ordinal()] = 20;
        } catch (NoSuchFieldError e20) {
            CatcherTrace.reportThrowable(e20, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.START_BY_AD_PRE.ordinal()] = 21;
        } catch (NoSuchFieldError e21) {
            CatcherTrace.reportThrowable(e21, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.START_BY_OPERATE_CONTEXT.ordinal()] = 22;
        } catch (NoSuchFieldError e22) {
            CatcherTrace.reportThrowable(e22, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.SEEK_BY_OPERATE_CONTEXT.ordinal()] = 23;
        } catch (NoSuchFieldError e23) {
            CatcherTrace.reportThrowable(e23, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.SEEK_BY_STOP.ordinal()] = 24;
        } catch (NoSuchFieldError e24) {
            CatcherTrace.reportThrowable(e24, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.STOP_BY_OPERATE_CONTEXT.ordinal()] = 25;
        } catch (NoSuchFieldError e25) {
            CatcherTrace.reportThrowable(e25, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.SET_MUTE_BY_SETUP.ordinal()] = 26;
        } catch (NoSuchFieldError e26) {
            CatcherTrace.reportThrowable(e26, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Events$OnVideoLogicEvent.Action.SET_MUTE_BY_RECOVER_AFTER_PREPARE_COVER.ordinal()] = 27;
        } catch (NoSuchFieldError e27) {
            CatcherTrace.reportThrowable(e27, "c.mi.me.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
