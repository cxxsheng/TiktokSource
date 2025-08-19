package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.model.VEFrame;

/* renamed from: X.0vqy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1762370vqy {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VEFrame.ETEPixelFormat.values().length];
        LIZ = iArr;
        try {
            iArr[VEFrame.ETEPixelFormat.TEPIXEL_FORMAT_YUV420.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.mo.VEFrame$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[VEFrame.ETEPixelFormat.TEPixFmt_YUV420P.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ttve.mo.VEFrame$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[VEFrame.ETEPixelFormat.TEPixFmt_NV12.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.ttve.mo.VEFrame$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[VEFrame.ETEPixelFormat.TEPixFmt_NV21.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.ttve.mo.VEFrame$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[VEFrame.ETEPixelFormat.TEPIXEL_FORMAT_JPEG.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.ttve.mo.VEFrame$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
