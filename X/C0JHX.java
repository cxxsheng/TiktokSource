package X;

import com.bytedance.bdp.appbase.service.protocol.media.MediaService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0JHX, reason: invalid class name */
/* loaded from: classes4.dex */
public /* synthetic */ class C0JHX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MediaService.ScreenOrientation.values().length];
        LIZ = iArr;
        try {
            iArr[MediaService.ScreenOrientation.REVERSE_PORTRAIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.se.pro12.med.MediaService$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MediaService.ScreenOrientation.LANDSCAPE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.app.se.pro12.med.MediaService$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MediaService.ScreenOrientation.REVERSE_LANDSCAPE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.app.se.pro12.med.MediaService$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MediaService.ScreenOrientation.SENSOR_PORTRAIT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.bd.app.se.pro12.med.MediaService$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MediaService.ScreenOrientation.SENSOR_LANDSCAPE.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.bd.app.se.pro12.med.MediaService$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
