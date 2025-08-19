package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.media.MediaService;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0JPP, reason: invalid class name */
/* loaded from: classes4.dex */
public /* synthetic */ class C0JPP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MediaService.ScreenOrientation.values().length];
        try {
            iArr[MediaService.ScreenOrientation.LANDSCAPE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.liv16.LivePlayer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MediaService.ScreenOrientation.REVERSE_LANDSCAPE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.com3.na.liv16.LivePlayer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MediaService.ScreenOrientation.SENSOR_LANDSCAPE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.mi.me.m.com3.na.liv16.LivePlayer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
