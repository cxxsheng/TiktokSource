package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.homework.model.UploadStatus;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1831650xei {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[UploadStatus.FailReason.values().length];
        try {
            iArr[UploadStatus.FailReason.UPLOAD_FAIL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.hom52.fra.PaperEditFragment$initData$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UploadStatus.FailReason.FILE_NOT_EXISTS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.cla.hom52.fra.PaperEditFragment$initData$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UploadStatus.FailReason.OVER_VIDEO_SIZE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.cla.hom52.fra.PaperEditFragment$initData$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UploadStatus.FailReason.OVER_AUDIO_SIZE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ie.u.aw.cla.hom52.fra.PaperEditFragment$initData$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UploadStatus.FailReason.OVER_IMAGE_SIZE.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.ie.u.aw.cla.hom52.fra.PaperEditFragment$initData$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
