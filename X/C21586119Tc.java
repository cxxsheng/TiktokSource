package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.19Tc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public /* synthetic */ class C21586119Tc {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IVideoConvertPhotoService.JumpTargetType.values().length];
        try {
            iArr[IVideoConvertPhotoService.JumpTargetType.VIDEO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.se.VideoConvertPhotoServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IVideoConvertPhotoService.JumpTargetType.PHOTO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.ph.se.VideoConvertPhotoServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IVideoConvertPhotoService.JumpTargetType.NOTE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.ph.se.VideoConvertPhotoServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
