package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.homework.constant.SubmitStatus;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xf0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1831830xf0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SubmitStatus.FailReason.values().length];
        try {
            iArr[SubmitStatus.FailReason.CONTENT_EMPTY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.hom52.fra.PaperEditFragment$initData$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SubmitStatus.FailReason.MEDIA_UPLOADING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.cla.hom52.fra.PaperEditFragment$initData$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SubmitStatus.FailReason.MEDIA_UPLOAD_FAILED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.cla.hom52.fra.PaperEditFragment$initData$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SubmitStatus.FailReason.OVERED_CHAR_LIMIT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ie.u.aw.cla.hom52.fra.PaperEditFragment$initData$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SubmitStatus.FailReason.REQUEST_FAILED.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.ie.u.aw.cla.hom52.fra.PaperEditFragment$initData$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
