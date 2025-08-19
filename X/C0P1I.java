package X;

import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0P1I, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0P1I {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;

    static {
        int[] iArr = new int[Client.FrameType.values().length];
        try {
            iArr[Client.FrameType.DEFAULT_OCCUPY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Client.FrameType.METADATA.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Client.FrameType.SEI.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Client.FrameType.METADATA_SEI.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[Config.MixStreamType.values().length];
        try {
            iArr2[Config.MixStreamType.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Config.MixStreamType.SERVER_MIX.ordinal()] = 2;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Config.MixStreamType.CLIENT_MIX.ordinal()] = 3;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Config.MixStreamType.RTC_CLIENT_MIX.ordinal()] = 4;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
        int[] iArr3 = new int[Config.InteractMode.values().length];
        try {
            iArr3[Config.InteractMode.FM.ordinal()] = 1;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[Config.InteractMode.PK.ordinal()] = 2;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[Config.InteractMode.PK_CROSS.ordinal()] = 3;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[Config.InteractMode.KTV.ordinal()] = 4;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[Config.InteractMode.MVP.ordinal()] = 5;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[Config.InteractMode.EQUAL_TALK_ROOM.ordinal()] = 6;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[Config.InteractMode.KTV_PRI.ordinal()] = 7;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[Config.InteractMode.KTV_CAMERA.ordinal()] = 8;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[Config.InteractMode.GAME_AUDIO.ordinal()] = 9;
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[Config.InteractMode.NORMAL.ordinal()] = 10;
        } catch (NoSuchFieldError e18) {
            CatcherTrace.reportThrowable(e18, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[Config.InteractMode.VIDEO_TALK_CAMERA.ordinal()] = 11;
        } catch (NoSuchFieldError e19) {
            CatcherTrace.reportThrowable(e19, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[Config.InteractMode.VIDEO_TALK.ordinal()] = 12;
        } catch (NoSuchFieldError e20) {
            CatcherTrace.reportThrowable(e20, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[Config.InteractMode.MULTI_ANCHOR.ordinal()] = 13;
        } catch (NoSuchFieldError e21) {
            CatcherTrace.reportThrowable(e21, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[Config.InteractMode.SHARE_VIDEO.ordinal()] = 14;
        } catch (NoSuchFieldError e22) {
            CatcherTrace.reportThrowable(e22, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[Config.InteractMode.SHARE_VIDEO_PRI.ordinal()] = 15;
        } catch (NoSuchFieldError e23) {
            CatcherTrace.reportThrowable(e23, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZJ = iArr3;
        Client.PerformanceProfile.values();
        try {
            Client.PerformanceProfile.PERFORMANCE_PROFILE_HIGH.ordinal();
        } catch (NoSuchFieldError e24) {
            CatcherTrace.reportThrowable(e24, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            Client.PerformanceProfile.PERFORMANCE_PROFILE_MID.ordinal();
        } catch (NoSuchFieldError e25) {
            CatcherTrace.reportThrowable(e25, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            Client.PerformanceProfile.PERFORMANCE_PROFILE_LOW.ordinal();
        } catch (NoSuchFieldError e26) {
            CatcherTrace.reportThrowable(e26, "c.b.l.liv92.km.im.co.ins3.AndroidClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
