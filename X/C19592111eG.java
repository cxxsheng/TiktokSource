package X;

import com.aweme.im.platform.host.business.download.wrapper.DownloadSceneStub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11eG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final /* synthetic */ class C19592111eG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DownloadSceneStub.values().length];
        try {
            iArr[DownloadSceneStub.IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.aw.i.pla.hos.bu.do.wr.WrapperKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DownloadSceneStub.VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.aw.i.pla.hos.bu.do.wr.WrapperKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DownloadSceneStub.ZIP.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.aw.i.pla.hos.bu.do.wr.WrapperKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DownloadSceneStub.PDF.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.aw.i.pla.hos.bu.do.wr.WrapperKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DownloadSceneStub.APK.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.aw.i.pla.hos.bu.do.wr.WrapperKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DownloadSceneStub.DEFAULT.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.aw.i.pla.hos.bu.do.wr.WrapperKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
