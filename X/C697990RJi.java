package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.service.TakePhotoService;

/* renamed from: X.0RJi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public /* synthetic */ class C697990RJi {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TakePhotoService.TakePhotoConfig.TakePhotoStrategy.values().length];
        try {
            iArr[TakePhotoService.TakePhotoConfig.TakePhotoStrategy.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.flowcontrol.se.TakePhotoService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TakePhotoService.TakePhotoConfig.TakePhotoStrategy.GL_CACHE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.flowcontrol.se.TakePhotoService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TakePhotoService.TakePhotoConfig.TakePhotoStrategy.TWO_FRAMES.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.flowcontrol.se.TakePhotoService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TakePhotoService.TakePhotoConfig.TakePhotoStrategy.ORIGIN_FRAME.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sho.flowcontrol.se.TakePhotoService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
