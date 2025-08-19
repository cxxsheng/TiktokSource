package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.TECameraFrame;

/* renamed from: X.0vui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1764690vui {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TECameraFrame.ETEPixelFormat.values().length];
        LIZ = iArr;
        try {
            iArr[TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_YUV420.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECameraFrame$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_YUV420P.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ttv2.TECameraFrame$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_NV21.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.ttv2.TECameraFrame$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_YUV422P.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.ttv2.TECameraFrame$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_YUYV422.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.ttv2.TECameraFrame$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_UYVY422.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.ttv2.TECameraFrame$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_RGB8.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.ttv2.TECameraFrame$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_RGBA8.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.ttv2.TECameraFrame$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_JPEG.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.ttv2.TECameraFrame$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_GRAY8.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.ttv2.TECameraFrame$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_BGR8.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.ttv2.TECameraFrame$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_NV12.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.s.a.ttv2.TECameraFrame$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_OpenGL_GRAY.ordinal()] = 13;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.s.a.ttv2.TECameraFrame$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_OpenGL_RGB8.ordinal()] = 14;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.s.a.ttv2.TECameraFrame$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_OpenGL_RGBA8.ordinal()] = 15;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.s.a.ttv2.TECameraFrame$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_OpenGL_OES.ordinal()] = 16;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.s.a.ttv2.TECameraFrame$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_Count.ordinal()] = 17;
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.s.a.ttv2.TECameraFrame$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
