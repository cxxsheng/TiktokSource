package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.19Tb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public /* synthetic */ class C21586019Tb {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IVideoConvertPhotoService.JumpTargetType.values().length];
        try {
            iArr[IVideoConvertPhotoService.JumpTargetType.PHOTO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.men1.beh.tra5.biz.VideoConvertPhotoTransform$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IVideoConvertPhotoService.JumpTargetType.VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.men1.beh.tra5.biz.VideoConvertPhotoTransform$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IVideoConvertPhotoService.JumpTargetType.NOTE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.men1.beh.tra5.biz.VideoConvertPhotoTransform$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
