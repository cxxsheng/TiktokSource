package X;

import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xVX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1825960xVX {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[IXrtcHostFeedShareComponent.TargetUserType.values().length];
        try {
            iArr[IXrtcHostFeedShareComponent.TargetUserType.Anchor.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.xrt.hos.XrFeedShareServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IXrtcHostFeedShareComponent.TargetUserType.Audience.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.xrt.hos.XrFeedShareServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IXrtcHostFeedShareComponent.TargetUserType.Author.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.xrt.hos.XrFeedShareServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[IXrtcHostFeedShareComponent.ShareFeedStatus.values().length];
        try {
            iArr2[IXrtcHostFeedShareComponent.ShareFeedStatus.WATCHING.ordinal()] = 1;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.xrt.hos.XrFeedShareServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[IXrtcHostFeedShareComponent.ShareFeedStatus.SHARING_RECOMMEND.ordinal()] = 2;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.xrt.hos.XrFeedShareServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[IXrtcHostFeedShareComponent.ShareFeedStatus.SHARING_PUBLISH.ordinal()] = 3;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.xrt.hos.XrFeedShareServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[IXrtcHostFeedShareComponent.ShareFeedStatus.SHARING_FAVORITE.ordinal()] = 4;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.a.xrt.hos.XrFeedShareServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[IXrtcHostFeedShareComponent.ShareFeedStatus.SHARING_CHALLENGE_LIST.ordinal()] = 5;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.a.xrt.hos.XrFeedShareServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[IXrtcHostFeedShareComponent.ShareFeedStatus.SHARING_MEDIA_LIST.ordinal()] = 6;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.a.xrt.hos.XrFeedShareServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[IXrtcHostFeedShareComponent.ShareFeedStatus.GAME.ordinal()] = 7;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.a.xrt.hos.XrFeedShareServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
